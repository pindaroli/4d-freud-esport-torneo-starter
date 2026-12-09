package it.freud4e.esport.app;

import it.freud4e.esport.premi.CalcolatorePremio;
import it.freud4e.esport.torneo.Giocatore;
import it.freud4e.esport.torneo.Partita;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== TORNEO ESPORT FREUD ===");

        it.freud4e.esport.iscrizioni.Giocatore iscritto1 =
                new it.freud4e.esport.iscrizioni.Giocatore("Marco Rossi", "marco.rossi@freud.it", "ES-001");
        it.freud4e.esport.iscrizioni.Giocatore iscritto2 =
                new it.freud4e.esport.iscrizioni.Giocatore("Elena Bianchi", "elena.bianchi@freud.it", "ES-002");
        iscritto1.registraPagamento();
        iscritto2.registraPagamento();

        System.out.println("\n-- Iscrizioni --");
        System.out.println(iscritto1.getSchedaIscrizione());
        System.out.println(iscritto2.getSchedaIscrizione());

        Giocatore player1 = new Giocatore("ShadowFox");
        Giocatore player2 = new Giocatore("NovaStrike");

        Partita match1 = new Partita("M01", player1, player2);
        match1.registraEsito(player1);
        Partita match2 = new Partita("M02", player1, player2);
        match2.registraEsito(player1);

        System.out.println("\n-- Risultati Partite --");
        System.out.println(match1.getDescrizioneEsito());
        System.out.println(match2.getDescrizioneEsito());

        System.out.println("\n-- Classifica Parziale --");
        System.out.println(player1.getRiepilogo());
        System.out.println(player2.getRiepilogo());

        CalcolatorePremio calcolatore = new CalcolatorePremio();
        System.out.println("\n-- Premiazione --");
        System.out.println(calcolatore.generaRicevutaPremio(player1));
        System.out.println(calcolatore.generaRicevutaPremio(player2));
    }
}
