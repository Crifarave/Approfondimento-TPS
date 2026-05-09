import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Stazione st = new Stazione("Bologna centrale", 5);

        int[] codici={67,104,69,208,6767,268};
        ArrayList<Treno> treni = new ArrayList<>();

        for (int i: codici){
            treni.add(new Treno(i,st));
        }

        for (Treno treno : treni){
            treno.start();
        }
    }
}