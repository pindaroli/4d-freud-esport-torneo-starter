// ATTENZIONE: file disordinato senza package e con convenzioni di naming errate!

public class GiocatoreIscritto {
    public static final double quota_base = 15.0;

    private String Nome_completo;
    private String email;
    private String numero_tessera;
    private boolean Pagato;

    public GiocatoreIscritto(String Nome_completo, String email, String numero_tessera) {
        this.Nome_completo = Nome_completo;
        this.email = email;
        this.numero_tessera = numero_tessera;
        this.Pagato = false;
    }

    public String GetNome() {
        return Nome_completo;
    }

    public String GetEmail() {
        return email;
    }

    public String GetTessera() {
        return numero_tessera;
    }

    public boolean IsPagato() {
        return Pagato;
    }

    public void Registra_pagamento() {
        this.Pagato = true;
    }

    public String SchedaIscrizione() {
        String stato = Pagato ? "PAGATA" : "IN ATTESA";
        return Nome_completo + " [" + numero_tessera + "] (" + email + ") - Quota "
                + quota_base + " EUR: " + stato;
    }
}
