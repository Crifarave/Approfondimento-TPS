import java.util.ArrayList;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Laboratorio l1 = new Laboratorio(2,2,2);
        String[] names = {"Gandalf", "Saruman", "Ermete", "Morgana", "Merlino", "Luca", "NOME7", "NOME8"};
        ArrayList<Alchimista> alchimisti = new ArrayList<>();

        for (String name : names) alchimisti.add(new Alchimista(name, l1));
        for (Alchimista alchimista : alchimisti) alchimista.start();
        for (Alchimista alchimista : alchimisti) alchimista.join();
        System.out.println("Il laboratorio chiude");

    }
}