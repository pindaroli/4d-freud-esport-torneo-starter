package it.freud4e.esport.premi;

import it.freud4e.esport.torneo.Giocatore;

public class CalcolatorePremio {
    public static final double PREMIO_PER_VITTORIA = 25.0;
    public static final int SOGLIA_PODIO = 6;
    public static final double BONUS_PODIO = 50.0;

    public double calcolaImporto(Giocatore giocatore) {
        double importo = giocatore.getNumeroVittorie() * PREMIO_PER_VITTORIA;
        if (giocatore.getPuntiClassifica() >= SOGLIA_PODIO) {
            importo += BONUS_PODIO;
        }
        return importo;
    }

    public String determinaFascia(Giocatore giocatore) {
        int punti = giocatore.getPuntiClassifica();
        if (punti >= SOGLIA_PODIO) {
            return "Oro";
        } else if (punti >= 3) {
            return "Argento";
        }
        return "Partecipazione";
    }

    public String generaRicevutaPremio(Giocatore giocatore) {
        return giocatore.getNickname() + " | Fascia: " + determinaFascia(giocatore)
                + " | Premio: " + calcolaImporto(giocatore) + " EUR";
    }
}
