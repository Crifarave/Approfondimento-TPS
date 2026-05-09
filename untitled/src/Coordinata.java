public class Coordinata {
    private double latitudine;
    private double longitudine;


    public Coordinata(double latitudine, double longitudine) {
        if(latitudine<-180 || latitudine>180) throw new IllegalArgumentException("Latitudine non valida");
        if(longitudine<-90 || longitudine>90) throw new IllegalArgumentException("Longitudine non valida");
        this.latitudine = latitudine;
        this.longitudine=longitudine;
    }

}
