package it.freud4e.esport.torneo;

public class Partita {
    public static final int PUNTI_VITTORIA = 3;
    public static final int PUNTI_SCONFITTA = 1;

    private String codiceMatch;
    private Giocatore giocatore1;
    private Giocatore giocatore2;
    private Giocatore vincitore;

    public Partita(String codiceMatch, Giocatore giocatore1, Giocatore giocatore2) {
        this.codiceMatch = codiceMatch;
        this.giocatore1 = giocatore1;
        this.giocatore2 = giocatore2;
    }

    public void registraEsito(Giocatore chiVince) {
        if (chiVince == giocatore1) {
            vincitore = giocatore1;
            giocatore1.registraVittoria(PUNTI_VITTORIA);
            giocatore2.registraSconfitta(PUNTI_SCONFITTA);
        } else if (chiVince == giocatore2) {
            vincitore = giocatore2;
            giocatore2.registraVittoria(PUNTI_VITTORIA);
            giocatore1.registraSconfitta(PUNTI_SCONFITTA);
        }
    }

    public String getDescrizioneEsito() {
        if (vincitore == null) {
            return "Match " + codiceMatch + ": non ancora disputato";
        }
        return "Match " + codiceMatch + " (" + giocatore1.getNickname() + " vs " + giocatore2.getNickname()
                + ") -> Vincitore: " + vincitore.getNickname();
    }
}
