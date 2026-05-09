public class BarrierThread extends Thread{

    private BarrieraSIncronizzata barriera;

    public BarrierThread(String name, BarrieraSIncronizzata barriera) {
        super(name);
        this.barriera=barriera;
    }

    @Override
    public void run() {
        try {
            sleep((int)((Math.random()*3000)+2000));
            barriera.stop(this);
            System.out.println(this.getName()+" riprende a lavorare");
        } catch (InterruptedException e) {
            System.out.println("Thread morto");
            interrupt();
        }
    }
}
