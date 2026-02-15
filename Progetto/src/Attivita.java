public class Attivita {

    private String descrizione;
    private boolean completata;

    public Attivita(String descrizione) {
        if (descrizione == null || descrizione.isBlank()) {
            throw new IllegalArgumentException("Descrizione non valida");
        }
        this.descrizione = descrizione;
        this.completata = false;
    }

    public void completa() {
        completata = true;
    }

    public boolean isCompletata() {
        return completata;
    }

    public String getDescrizione() {
        return descrizione;
    }
}
