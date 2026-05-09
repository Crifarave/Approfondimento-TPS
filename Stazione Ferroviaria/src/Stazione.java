public class Stazione {
    private String nome;
    private boolean[] arrayBinari;

    public Stazione(String nome, int nBinari) {
        this.nome = nome;
        this.arrayBinari = new boolean[nBinari];
    }
    public synchronized void ottieniBinario(Treno t) throws InterruptedException {
        while (true) {
            for (int i = 0; i < arrayBinari.length; i++) {
                if (!arrayBinari[i]) {
                    arrayBinari[i] = true;
                    t.setBinario(i);
                    System.out.println(t.getCodice() + " sta occupando il binario numero: " + i);
                    return;
                }
            }
            wait();
        }
    }
    public synchronized void liberaBinario(Treno t) {
        int i = t.getBinario();

        if (i >= 0 && i < arrayBinari.length && arrayBinari[i]) {
            arrayBinari[i] = false;
            System.out.println(t.getCodice() + " ha liberato il binario: " + i);
            notifyAll();
        }
    }
}