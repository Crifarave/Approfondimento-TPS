public class Alchimista extends Thread{

    Laboratorio laboratorio;

    public Alchimista(String name, Laboratorio laboratorio) {
        super(name);
        this.laboratorio=laboratorio;
    }

    @Override
    public void run() {
        try {
            this.sleep((int) ((Math.random()*2000)+1001));
            laboratorio.acquisisciStrumenti(this);
            this.sleep((int) ((Math.random()*3000)+3001));
            System.out.println("Sta lavorando alla pozione");
            laboratorio.restituisceStrumenti(this);
        } catch (InterruptedException e) {
            System.out.println(getName()+ " interrompe lavoro");
            interrupt();
        }

    }
}
