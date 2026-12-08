// ATTENZIONE: nome file e classe non in PascalCase, nessun package, costanti errate!

public class partita_torneo {
    public static final int punti_vittoria = 3;
    public static final int punti_sconfitta = 1;

    private String codice_match;
    private GiocatoreGara g1;
    private GiocatoreGara g2;
    private GiocatoreGara vincitore;

    public partita_torneo(String codice_match, GiocatoreGara g1, GiocatoreGara g2) {
        this.codice_match = codice_match;
        this.g1 = g1;
        this.g2 = g2;
    }

    public void Gioca(GiocatoreGara chiVince) {
        if (chiVince == g1) {
            vincitore = g1;
            g1.RegistraVittoria(punti_vittoria);
            g2.RegistraSconfitta(punti_sconfitta);
        } else if (chiVince == g2) {
            vincitore = g2;
            g2.RegistraVittoria(punti_vittoria);
            g1.RegistraSconfitta(punti_sconfitta);
        }
    }

    public String Esito() {
        if (vincitore == null) {
            return "Match " + codice_match + ": non ancora disputato";
        }
        return "Match " + codice_match + " (" + g1.GetNickname() + " vs " + g2.GetNickname()
                + ") -> Vincitore: " + vincitore.GetNickname();
    }
}
