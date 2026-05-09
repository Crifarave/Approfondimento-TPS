public class PostazioneRDA {
    private double posizione;
    private double difesa;
    private double optanium;


    public PostazioneRDA(double posizione, double difesa, double optanium) {
        this.posizione = posizione;
        this.difesa = difesa;
        this.optanium = optanium;
        if (optanium==0){
            throw new UnobtaniumEsauritoException("Optanium insufficiente!!");
        }
    }

    public void difesa(double attacco) throws DifesaInsufficenteException {
        if (attacco>difesa){
            throw new DifesaInsufficenteException("sei proprio un gay!!");
        }
    }
}
