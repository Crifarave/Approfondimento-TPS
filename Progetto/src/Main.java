public class Main {

    public static void main(String[] args) {

        ListaAttivita lista = new ListaAttivita();

        Attivita a1 = new Attivita("Studiare Java");
        Attivita a2 = new Attivita("Fare esercizi");

        lista.aggiungi(a1);
        lista.aggiungi(a2);

        a1.completa();

        System.out.println("Totale attività: " + lista.numeroAttivita());
        System.out.println("Attività completate: " + lista.numeroCompletate());
    }
}
