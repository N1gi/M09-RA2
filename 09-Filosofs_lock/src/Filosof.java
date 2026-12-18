import java.util.Random;

public class Filosof extends Thread {
    private int numComensal;
    private Forquilla forquillaEsquerra;
    private Forquilla forquillaDreta;
    private Random random = new Random();
    private long iniciGana = System.currentTimeMillis();
    private long fiGana;
    private long gana = 0;

    public Filosof(int numComensal, Forquilla forquillaEsquerra, Forquilla forquillaDreta) {
        this.numComensal = numComensal;
        this.forquillaEsquerra = forquillaEsquerra;
        this.forquillaDreta = forquillaDreta;
    }

    public void pensar() {
        System.out.printf("Fil%d pensant%n", numComensal);
        iniciGana = System.currentTimeMillis();
        try {
            Thread.sleep(1000 + random.nextInt(1000));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public void menjar() {
        try {
            agafarForquilles();
            System.out.printf("Fil%d menja amb gana %d%n", numComensal, calcularGana());
            Thread.sleep(1000 + random.nextInt(1000));
            System.out.printf("Fil%d ha acabat de menjar%n", numComensal);
            resetGana();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            deixarForquilles();
        }
    }

    private void agafarForquilles() {
        agafarForquillaEsquerra();
        agafarForquillaDreta();
        System.out.printf("Fil%d té forquilles esq(%d) dreta(%d)%n",
                numComensal, forquillaEsquerra.getNum(), forquillaDreta.getNum());
    }

    private boolean agafarForquillaEsquerra() {
        forquillaEsquerra.agafar();
        return true;
    }

    private boolean agafarForquillaDreta() {
        forquillaDreta.agafar();
        return true;
    }

    private void deixarForquilles() {
        forquillaDreta.deixar();
        forquillaEsquerra.deixar();
        System.out.printf("Fil%d deixa les forquilles%n", numComensal);
    }

    private long calcularGana(){
        fiGana = System.currentTimeMillis();
        gana = (fiGana - iniciGana) / 1000;
        return gana;
    }

    private void resetGana(){
        iniciGana = System.currentTimeMillis();
        gana = 0;
    }

    @Override
    public void run() {
        while (!isInterrupted()) {
            menjar();
            if (!isInterrupted()) {
                pensar();
            }
        }
    }
}
