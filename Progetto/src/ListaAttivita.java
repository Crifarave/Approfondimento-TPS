import java.util.ArrayList;
import java.util.List;

public class ListaAttivita {

    private List<Attivita> lista = new ArrayList<>();

    public void aggiungi(Attivita a) {
        if (a == null) {
            throw new IllegalArgumentException("Attivita nulla");
        }
        lista.add(a);
    }

    public int numeroAttivita() {
        return lista.size();
    }

    public int numeroCompletate() {
        int count = 0;
        for (Attivita a : lista) {
            if (a.isCompletata()) {
                count++;
            }
        }
        return count;
    }
}
