public class Laboratorio {
    int fornaci;
    int tavoliDist;
    int cappeAsp;

    public Laboratorio(int fornaci, int tavoliDist, int cappeAsp){
        this.fornaci=fornaci;
        this.cappeAsp=cappeAsp;
        this.tavoliDist=tavoliDist;
    }

    public synchronized void acquisisciStrumenti(Alchimista alchimista) throws InterruptedException {
        while(fornaci==0 || tavoliDist==0 || cappeAsp==0){
            System.out.println("Non ci sono ancora tutti!!");
            wait();
        }

        fornaci--;
        tavoliDist--;
        cappeAsp--;

        System.out.println(alchimista.getName()+" Sta lavorando con gli strumenti!");

    }

    public synchronized void restituisceStrumenti(Alchimista alchimista){
        fornaci++;
        tavoliDist++;
        cappeAsp++;
        System.out.println(alchimista.getName()+" Finito di lavorare");
        notifyAll();
    }

}
