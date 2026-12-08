#!/usr/bin/env bash
set -euo pipefail

# Script di verifica per es14_torneo_esport_package
# Uso:
#   ./verifica.sh                 -> verifica ./soluzione
#   ./verifica.sh /path/progetto  -> verifica un progetto studente

DIR="$(cd "$(dirname "$0")" && pwd)"
TARGET="${1:-$DIR}"

if [ ! -d "$TARGET" ]; then
    echo "ERRORE: cartella target non trovata: $TARGET"
    exit 1
fi

cd "$TARGET"

# Supporta sia PATH standard sia OpenJDK installato via Homebrew su macOS
if ! javac -version >/dev/null 2>&1 && [ -x /opt/homebrew/opt/openjdk/bin/javac ]; then
    export PATH="/opt/homebrew/opt/openjdk/bin:$PATH"
fi

echo "=== Verifica progetto: $TARGET ==="

# 1) Verifica struttura Source Root e file attesi
EXPECTED_FILES=(
    "src/it/freud/esport/iscrizioni/Giocatore.java"
    "src/it/freud/esport/torneo/Giocatore.java"
    "src/it/freud/esport/torneo/Partita.java"
    "src/it/freud/esport/premi/CalcolatorePremio.java"
    "src/it/freud/esport/app/Main.java"
)

echo "1) Controllo struttura src/ e package reverse-domain..."
for f in "${EXPECTED_FILES[@]}"; do
    if [ ! -f "$f" ]; then
        echo "   ERRORE: file mancante -> $f"
        exit 1
    fi
done
echo "   OK: tutti i 5 file sorgente sono nei package corretti."

# 2) Verifica assenza di .class dentro src/
echo "2) Controllo assenza file .class mescolati in src/..."
CLASS_IN_SRC=$(find src -name '*.class' | wc -l | tr -d ' ')
if [ "$CLASS_IN_SRC" -ne 0 ]; then
    echo "   ERRORE: trovati $CLASS_IN_SRC file .class dentro src/!"
    find src -name '*.class'
    exit 1
fi
echo "   OK: nessun file .class dentro src/."

# 3) Verifica assenza di wildcard import (import ...*;)
echo "3) Controllo import espliciti (nessun wildcard import ...*;)..."
if grep -rnE '^\s*import\s+.*\*\s*;' src/ >/dev/null 2>&1; then
    echo "   ERRORE: trovato import con wildcard (*):"
    grep -rnE '^\s*import\s+.*\*\s*;' src/
    exit 1
fi
echo "   OK: solo import espliciti."

# 4) Verifica presenza e contenuti minimi di .gitignore
echo "4) Controllo .gitignore..."
if [ ! -f ".gitignore" ]; then
    echo "   ERRORE: file .gitignore mancante nella radice del progetto!"
    exit 1
fi
for pattern in '*.class' 'bin/' 'out/' '.idea/' '*.iml'; do
    if ! grep -Fq "$pattern" .gitignore; then
        echo "   ERRORE: pattern mancante in .gitignore -> $pattern"
        exit 1
    fi
done
echo "   OK: .gitignore presente e completo."

# 5) Compilazione pulita in bin_verifica/ (per non lasciare residui)
echo "5) Compilazione con javac -d bin_verifica..."
rm -rf bin_verifica
javac -d bin_verifica "${EXPECTED_FILES[@]}"
echo "   OK: compilazione completata senza errori."

# 6) Esecuzione con java -cp bin_verifica it.freud.esport.app.Main
echo "6) Esecuzione: java -cp bin_verifica it.freud.esport.app.Main"
echo ""
echo "--- Output prodotto ---"
java -cp bin_verifica it.freud.esport.app.Main
echo "-----------------------"

# Pulizia cartella temporanea di verifica
rm -rf bin_verifica

echo ""
echo "TUTTE LE VERIFICHE SUPERATE CON SUCCESSO!"
