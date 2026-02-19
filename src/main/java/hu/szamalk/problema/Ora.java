package hu.szamalk.problema;
public class Ora {

    // --- Adattagok ---
    private String nev;
    private String helyszin;
    private int kezdesOra;
    private int idotartam; // percben

    // --- Konstruktor ---
    public Ora(String nev, String helyszin, int kezdesOra, int idotartam) {
        this.nev = nev;
        this.helyszin = helyszin;
        this.kezdesOra = kezdesOra;
        this.idotartam = idotartam;
    }

    // --- Getterek és Setterek ---
    public String getNev() {
        return nev;
    }

    public void setNev(String nev) {
        this.nev = nev;
    }

    public String getHelyszin() {
        return helyszin;
    }

    public void setHelyszin(String helyszin) {
        this.helyszin = helyszin;
    }

    public int getKezdesOra() {
        return kezdesOra;
    }

    public void setKezdesOra(int kezdesOra) {
        this.kezdesOra = kezdesOra;
    }

    public int getIdotartam() {
        return idotartam;
    }

    public void setIdotartam(int idotartam) {
        this.idotartam = idotartam;
    }

    // --- toString ---
    @Override
    public String toString() {
        return "Óra neve: " + nev +
                ", helyszín: " + helyszin +
                ", kezdés: " + kezdesOra + ":00" +
                ", időtartam: " + idotartam + " perc";
    }
}