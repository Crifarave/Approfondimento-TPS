public class BarrieraSIncronizzata {
    private int contatore;
    private int max;

    public BarrieraSIncronizzata(int max) {
        this.contatore = 0;
        this.max = max;
    }

    public synchronized void stop(BarrierThread b)throws InterruptedException{
        contatore++;
        if(contatore<=max){
            System.out.println(b.getName()+" in attesa davanti alla barriera");
            wait();
        }else {
            System.out.println("tutti i thread si sono svegliati!!!!");
            notifyAll();
            contatore=0;
        }
    }
}
