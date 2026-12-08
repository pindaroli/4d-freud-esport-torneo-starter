# Torneo eSport — Esercitazione Java su Package Reverse-Domain e Setup Ordinato

> **Durata stimata:** 60 minuti · **Ambiente:** JDK Standard (senza Maven/Gradle)

## Contesto

Questo repository contiene la bozza iniziale di un gestionale per il **Torneo eSport**. Il codice compila e gira, ma è **completamente disordinato**:

- tutti i file `.java` sono nella radice senza Source Root `src/` e senza dichiarazione `package` (*default package*);
- i nomi di file, classi, metodi, attributi e costanti violano le naming convention Java (`partita_torneo`, `avvia`, `GetNome()`, `quota_base`, `Punti_classifica`, ...);
- compilando direttamente qui si mescolano `.java` e `.class`;
- manca un file `.gitignore`;
- manca ancora il modulo per calcolare i **premi**.

## Come iniziare

```bash
git clone https://github.com/pindaroli/4d-freud-esport-torneo-starter.git
cd 4d-freud-esport-torneo-starter
```

## Struttura target da costruire

```text
4d-freud-esport-torneo-starter/
├── src/
│   └── it/freud4e/esport/
│       ├── iscrizioni/
│       │   └── Giocatore.java          (da GiocatoreIscritto.java)
│       ├── torneo/
│       │   ├── Giocatore.java          (da GiocatoreGara.java — OMONIMO!)
│       │   └── Partita.java            (da partita_torneo.java)
│       ├── premi/
│       │   └── CalcolatorePremio.java  (NUOVO modulo di estensione)
│       └── app/
│           └── Main.java               (da avvia.java)
├── bin/                                (generata da javac -d bin, NON versionata)
├── .gitignore
├── README.md
└── verifica.sh
```

## Consegna passo-passo

### Fase 1 — Struttura e Package Reverse-Domain (15 min)
1. Crea la Source Root `src/` e le 4 sottocartelle sotto `src/it/freud4e/esport/`: `iscrizioni`, `torneo`, `premi`, `app`.
2. Sposta e rinomina i 4 file `.java` della radice nelle rispettive cartelle, inserendo la dichiarazione `package ...;` corretta in prima riga (eliminando i vecchi file dalla radice).
3. Nota la **collisione di nomi intenzionale**: sia `iscrizioni` sia `torneo` contengono una classe `Giocatore`.

### Fase 2 — Bonifica Naming Convention (10 min)
Correggi tutte le violazioni secondo le convenzioni Java:
- **Classi e file `.java`:** `PascalCase` (`Partita.java`, `Main.java`, `Giocatore.java`).
- **Metodi e attributi:** `camelCase` (`nomeCompleto`, `puntiClassifica`, `getNomeCompleto()`, `registraPagamento()`, `registraEsito(...)`).
- **Costanti `static final`:** `UPPER_SNAKE_CASE` (`QUOTA_ISCRIZIONE`, `PUNTI_VITTORIA`, `PUNTI_SCONFITTA`).

### Fase 3 — Estensione: package `it.freud4e.esport.premi` (15 min)
Crea `src/it/freud4e/esport/premi/CalcolatorePremio.java` con:
- import esplicito di `it.freud4e.esport.torneo.Giocatore` (vietato `import ...*;`);
- costanti `public static final`:
  - `PREMIO_PER_VITTORIA = 25.0`
  - `SOGLIA_PODIO = 6`
  - `BONUS_PODIO = 50.0`
- metodi:
  - `calcolaImporto(Giocatore giocatore)`: `vittorie * PREMIO_PER_VITTORIA`, più `BONUS_PODIO` se `punti >= SOGLIA_PODIO`;
  - `determinaFascia(Giocatore giocatore)`: `"Oro"` se `punti >= SOGLIA_PODIO`, `"Argento"` se `punti >= 3`, altrimenti `"Partecipazione"`;
  - `generaRicevutaPremio(Giocatore giocatore)`: restituisce una stringa leggibile con nickname, fascia e importo in EUR.

### Fase 4 — Gestione Collisione Omonimi in `Main.java` (10 min)
In `it.freud4e.esport.app.Main`:
- importa in modo **esplicito** `it.freud4e.esport.torneo.Giocatore`, `it.freud4e.esport.torneo.Partita` e `it.freud4e.esport.premi.CalcolatorePremio` (nessun `import ...*;`);
- usa `it.freud4e.esport.iscrizioni.Giocatore` tramite **nome pienamente qualificato** per evitare il conflitto con `torneo.Giocatore`;
- aggiungi al termine della simulazione la stampa della sezione `-- Premiazione --` usando `CalcolatorePremio`.

### Fase 5 — Compilazione JDK da Terminale e `.gitignore` (10 min)
1. Crea `.gitignore` escludendo `*.class`, `bin/`, `out/`, `.idea/`, `*.iml`, `.vscode/`, `.DS_Store`, `Thumbs.db`.
2. Compila dalla radice del progetto:
   ```bash
   javac -d bin \
     src/it/freud4e/esport/iscrizioni/Giocatore.java \
     src/it/freud4e/esport/torneo/Giocatore.java \
     src/it/freud4e/esport/torneo/Partita.java \
     src/it/freud4e/esport/premi/CalcolatorePremio.java \
     src/it/freud4e/esport/app/Main.java
   ```
3. Esegui passando il nome qualificato della classe principale:
   ```bash
   java -cp bin it.freud4e.esport.app.Main
   ```
4. Verifica che dentro `src/` non ci sia alcun file `.class`.

## Auto-verifica automatica

Quando hai terminato, esegui dalla radice del progetto:

- **Windows (Git Bash) / Linux / Codespaces:**
  ```bash
  ./verifica.sh
  ```
- **macOS (Terminale):**
  ```bash
  ./verifica-mac.sh
  ```
