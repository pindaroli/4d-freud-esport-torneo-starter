package it.freud4e.esport.iscrizioni;

public class Giocatore {
    public static final double QUOTA_ISCRIZIONE = 15.0;

    private String nomeCompleto;
    private String email;
    private String numeroTessera;
    private boolean quotaPagata;

    public Giocatore(String nomeCompleto, String email, String numeroTessera) {
        this.nomeCompleto = nomeCompleto;
        this.email = email;
        this.numeroTessera = numeroTessera;
    }

    public String getNomeCompleto() { return nomeCompleto; }
    public String getEmail() { return email; }
    public String getNumeroTessera() { return numeroTessera; }
    public boolean isQuotaPagata() { return quotaPagata; }
    public void registraPagamento() { this.quotaPagata = true; }

    public String getSchedaIscrizione() {
        String stato = quotaPagata ? "PAGATA" : "IN ATTESA";
        return nomeCompleto + " [" + numeroTessera + "] (" + email + ") - Quota "
                + QUOTA_ISCRIZIONE + " EUR: " + stato;
    }
}
