import java.util.ArrayList;

public class Main {
    private static final int NUM_THREADS = 4;
    public static void main(String[] args) {
        BarrieraSIncronizzata barriera = new BarrieraSIncronizzata(NUM_THREADS);

        ArrayList<BarrierThread> threads = new ArrayList<>();

        String[] nomi = {"gianni", "beppe", "joram", "adriano", "itsNikk"};

        for (String str : nomi){
            threads.add(new BarrierThread(str, barriera));
        }

        for (BarrierThread b : threads){
            b.start();
        }


    }
}