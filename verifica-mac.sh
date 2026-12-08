#!/usr/bin/env bash
set -euo pipefail

# Script di verifica dedicato a macOS
# Uso:
#   ./verifica-mac.sh                 -> verifica la cartella corrente del repository
#   ./verifica-mac.sh /path/progetto  -> verifica una cartella specifica

DIR="$(cd "$(dirname "$0")" && pwd)"
TARGET="${1:-$DIR}"

if [ ! -d "$TARGET" ]; then
    echo "ERRORE: cartella target non trovata: $TARGET"
    exit 1
fi

cd "$TARGET"

# Rilevamento nativo JDK su macOS (gestisce lo stub /usr/bin/javac quando manca il JDK)
if ! javac -version >/dev/null 2>&1; then
    if [ -n "${JAVA_HOME:-}" ] && [ -x "$JAVA_HOME/bin/javac" ]; then
        export PATH="$JAVA_HOME/bin:$PATH"
    elif JAVA_HOME_MAC="$(/usr/libexec/java_home 2>/dev/null || true)" && [ -n "$JAVA_HOME_MAC" ] && [ -x "$JAVA_HOME_MAC/bin/javac" ]; then
        export JAVA_HOME="$JAVA_HOME_MAC"
        export PATH="$JAVA_HOME/bin:$PATH"
    elif [ -x "/opt/homebrew/opt/openjdk/bin/javac" ]; then
        export PATH="/opt/homebrew/opt/openjdk/bin:$PATH"
    elif [ -x "/usr/local/opt/openjdk/bin/javac" ]; then
        export PATH="/usr/local/opt/openjdk/bin:$PATH"
    fi
fi

if ! javac -version >/dev/null 2>&1 || ! java -version >/dev/null 2>&1; then
    echo "ERRORE: JDK non trovato su macOS."
    echo "Installa OpenJDK (es. 'brew install openjdk') oppure verifica JAVA_HOME."
    exit 1
fi

echo "=== Verifica progetto (macOS): $TARGET ==="

# 1) Verifica che i vecchi file disordinati siano stati rimossi dalla radice
OLD_FILES=(
    "GiocatoreIscritto.java"
    "GiocatoreGara.java"
    "partita_torneo.java"
    "avvia.java"
)
echo "1) Controllo pulizia della radice (nessun vecchio file .java rimasto)..."
for old in "${OLD_FILES[@]}"; do
    if [ -f "$old" ]; then
        echo "   ERRORE: vecchio file ancora presente nella radice -> $old"
        echo "   Spostalo/rinominalo sotto src/it/freud4e/esport/... ed elimina l'originale."
        exit 1
    fi
done
echo "   OK: radice pulita."

# 2) Verifica struttura Source Root e file attesi
EXPECTED_FILES=(
    "src/it/freud4e/esport/iscrizioni/Giocatore.java"
    "src/it/freud4e/esport/torneo/Giocatore.java"
    "src/it/freud4e/esport/torneo/Partita.java"
    "src/it/freud4e/esport/premi/CalcolatorePremio.java"
    "src/it/freud4e/esport/app/Main.java"
)

echo "2) Controllo struttura src/ e package reverse-domain..."
for f in "${EXPECTED_FILES[@]}"; do
    if [ ! -f "$f" ]; then
        echo "   ERRORE: file mancante -> $f"
        exit 1
    fi
done
echo "   OK: tutti i 5 file sorgente sono nei package corretti."

# 3) Verifica assenza di .class dentro src/
echo "3) Controllo assenza file .class mescolati in src/..."
CLASS_IN_SRC=$(/usr/bin/find src -name '*.class' | wc -l | tr -d '[:space:]')
if [ "$CLASS_IN_SRC" -ne 0 ]; then
    echo "   ERRORE: trovati $CLASS_IN_SRC file .class dentro src/!"
    /usr/bin/find src -name '*.class'
    exit 1
fi
echo "   OK: nessun file .class dentro src/."

# 4) Verifica assenza di wildcard import (import ...*;)
echo "4) Controllo import espliciti (nessun wildcard import ...*;)..."
if grep -rnE '^[[:space:]]*import[[:space:]]+.*\*[[:space:]]*;' src/ >/dev/null 2>&1; then
    echo "   ERRORE: trovato import con wildcard (*):"
    grep -rnE '^[[:space:]]*import[[:space:]]+.*\*[[:space:]]*;' src/
    exit 1
fi
echo "   OK: solo import espliciti."

# 5) Verifica presenza e contenuti minimi di .gitignore
echo "5) Controllo .gitignore..."
if [ ! -f ".gitignore" ]; then
    echo "   ERRORE: file .gitignore mancante nella radice del progetto!"
    exit 1
fi
for pattern in '*.class' 'bin/' 'out/' '.idea/' '*.iml'; do
    if ! tr -d '\r' < .gitignore | grep -Fq "$pattern"; then
        echo "   ERRORE: pattern mancante in .gitignore -> $pattern"
        exit 1
    fi
done
echo "   OK: .gitignore presente e completo."

# 6) Compilazione pulita in bin_verifica/ (per non lasciare residui)
echo "6) Compilazione con javac -d bin_verifica..."
rm -rf bin_verifica
javac -d bin_verifica "${EXPECTED_FILES[@]}"
echo "   OK: compilazione completata senza errori."

# 7) Esecuzione con java -cp bin_verifica it.freud4e.esport.app.Main
echo "7) Esecuzione: java -cp bin_verifica it.freud4e.esport.app.Main"
echo ""
echo "--- Output prodotto ---"
java -cp bin_verifica it.freud4e.esport.app.Main
echo "-----------------------"

# Pulizia cartella temporanea di verifica
rm -rf bin_verifica

echo ""
echo "TUTTE LE VERIFICHE SUPERATE CON SUCCESSO!"
