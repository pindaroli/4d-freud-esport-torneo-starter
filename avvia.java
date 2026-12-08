// ATTENZIONE: classe di avvio in default package e con nome minuscolo!

public class avvia {
    public static void main(String[] args) {
        System.out.println("=== TORNEO ESPORT FREUD ===");

        // 1) Iscrizioni amministrative
        GiocatoreIscritto iscritto1 = new GiocatoreIscritto("Marco Rossi", "marco.rossi@freud.it", "ES-001");
        GiocatoreIscritto iscritto2 = new GiocatoreIscritto("Elena Bianchi", "elena.bianchi@freud.it", "ES-002");

        iscritto1.Registra_pagamento();
        iscritto2.Registra_pagamento();

        System.out.println("\n-- Iscrizioni --");
        System.out.println(iscritto1.SchedaIscrizione());
        System.out.println(iscritto2.SchedaIscrizione());

        // 2) Profili competitivi in torneo
        GiocatoreGara player1 = new GiocatoreGara("ShadowFox");
        GiocatoreGara player2 = new GiocatoreGara("NovaStrike");

        // 3) Partite
        partita_torneo m1 = new partita_torneo("M01", player1, player2);
        m1.Gioca(player1);

        partita_torneo m2 = new partita_torneo("M02", player1, player2);
        m2.Gioca(player1);

        System.out.println("\n-- Risultati Partite --");
        System.out.println(m1.Esito());
        System.out.println(m2.Esito());

        System.out.println("\n-- Classifica Parziale --");
        System.out.println(player1.Riepilogo());
        System.out.println(player2.Riepilogo());
    }
}
