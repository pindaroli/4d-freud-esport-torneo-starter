// ATTENZIONE: file disordinato senza package e con convenzioni di naming errate!

public class GiocatoreGara {
    private String Nickname;
    private int Punti_classifica;
    private int num_vittorie;
    private int num_sconfitte;

    public GiocatoreGara(String Nickname) {
        this.Nickname = Nickname;
        this.Punti_classifica = 0;
        this.num_vittorie = 0;
        this.num_sconfitte = 0;
    }

    public String GetNickname() {
        return Nickname;
    }

    public int GetPunti() {
        return Punti_classifica;
    }

    public int GetVittorie() {
        return num_vittorie;
    }

    public int GetSconfitte() {
        return num_sconfitte;
    }

    public void RegistraVittoria(int punti) {
        this.num_vittorie++;
        this.Punti_classifica += punti;
    }

    public void RegistraSconfitta(int punti) {
        this.num_sconfitte++;
        this.Punti_classifica += punti;
    }

    public String Riepilogo() {
        return Nickname + " -> " + Punti_classifica + " pt (" + num_vittorie + "V / " + num_sconfitte + "S)";
    }
}
