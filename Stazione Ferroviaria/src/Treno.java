public class Treno extends Thread{

    private Stazione st;
    private int codice;

    public Treno(int codice, Stazione st){
        this.codice=codice;
        this.st=st;
    }
    private int binario = -1;

    public int getBinario() { return binario; }
    public void setBinario(int b) { this.binario = b; }

    public void run(){
        try {
            System.out.println(this.getCodice()+" è partito per arrivare alla stazione");
            this.sleep((int) ((Math.random()*3000)+2000));
            System.out.println(this.getCodice()+" arrivato alla stazione");
            st.ottieniBinario(this);
            this.sleep((int) ((Math.random()*3000)+2000));
            st.liberaBinario(this);
        } catch (InterruptedException e) {
            System.out.println(this.getCodice()+" non partito");
            interrupt();
        }
    }

    public int getCodice() {
        return codice;
    }
}
