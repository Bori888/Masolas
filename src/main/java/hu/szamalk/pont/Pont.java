package hu.szamalk.pont;

public class Pont
{
    private int x,y;
    private String nev;

    public Pont(int x, int y, String nev) {
        this.x = x;
        this.y = y;
        this.nev = nev;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }

    public void setNev(String nev) {
        this.nev = nev;
    }

    @Override
    public String toString() {
        return "Pont{" +
                "x=" + x +
                ", y=" + y +
                ", nev='" + nev + '\'' +
                '}';
    }
}
