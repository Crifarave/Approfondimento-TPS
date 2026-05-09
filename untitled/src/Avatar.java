public class Avatar {
    private String nome;
    private String arma;
    private double forzaAttacco;


    public Avatar(String nome, String arma, double forzaAttacco) {
        this.nome = nome;
        this.arma = arma;
        this.forzaAttacco = forzaAttacco;
    }

    public void attacca() throws AttaccoFallitoException {
        if (forzaAttacco==0){
            throw new AttaccoFallitoException("forza attacco pari a 0!!!");
        }
    }

    public double getForzaAttacco() {
        return forzaAttacco;
    }
}
