import java.util.Random;

public class Filosof extends Thread {
    private int numComensal;
    private Forquilla forquillaEsquerra;
    private Forquilla forquillaDreta;
    private Random random = new Random();
    private int gana = 0;

    public Filosof(int numComensal, Forquilla forquillaEsquerra, Forquilla forquillaDreta) {
        this.numComensal = numComensal;
        this.forquillaEsquerra = forquillaEsquerra;
        this.forquillaDreta = forquillaDreta;
    }

    public void pensar() {
        System.out.printf("Fil%d pensant%n", numComensal);
        try {
            Thread.sleep(1000 + random.nextInt(1000));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public void menjar() {
        agafarForquilles();
        System.out.printf("Fil%d menja%n", numComensal);
        try {
            Thread.sleep(1000 + random.nextInt(1000));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return;
        }
        System.out.printf("Fil%d ha acabat de menjar%n", numComensal);
        gana = 0;
        deixarForquilles();
    }


    @Override
    public void run() {
         try {
            while (true) {
                pensar();
                menjar();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
