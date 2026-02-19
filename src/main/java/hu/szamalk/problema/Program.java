package hu.szamalk.problema;

public class Program {
    public static void main(String[] args) {

        // Példányosítás
        Ora matematika = new Ora("Matematika", "B202", 8, 45);
        Ora informatika = new Ora("Informatika", "C103", 10, 90);

        // Kiíratás
        System.out.println(matematika);
        System.out.println(informatika);

        // Setter használata
        informatika.setHelyszin("Számítógépes labor");
        System.out.println("Módosított helyszín: " + informatika.getHelyszin());
    }
}