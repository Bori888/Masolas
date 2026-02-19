package hu.szamalk.pont;

public class Program {
    public static void main(String[] args) {
        Pont p1 =new Pont(1,1,"P1");
        Pont p2 =p1;
        p2.setNev("P2");
        p2.setX(2);
        p2.setY(2);
        System.out.println(" p1 == p2 "+( p1==p2));
        System.out.println(" p1 "+p1);
    }
}
