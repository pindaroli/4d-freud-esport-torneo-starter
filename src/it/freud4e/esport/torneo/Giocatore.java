package it.freud4e.esport.torneo;

public class Giocatore {
    private String nickname;
    private int puntiClassifica;
    private int numeroVittorie;
    private int numeroSconfitte;

    public Giocatore(String nickname) {
        this.nickname = nickname;
    }

    public String getNickname() { return nickname; }
    public int getPuntiClassifica() { return puntiClassifica; }
    public int getNumeroVittorie() { return numeroVittorie; }
    public int getNumeroSconfitte() { return numeroSconfitte; }

    public void registraVittoria(int punti) {
        this.numeroVittorie++;
        this.puntiClassifica += punti;
    }

    public void registraSconfitta(int punti) {
        this.numeroSconfitte++;
        this.puntiClassifica += punti;
    }

    public String getRiepilogo() {
        return nickname + " -> " + puntiClassifica + " pt (" + numeroVittorie + "V / " + numeroSconfitte + "S)";
    }
}
