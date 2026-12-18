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
        try {
            agafarForquilles();
            System.out.printf("Fil%d menja%n", numComensal);
            Thread.sleep(1000 + random.nextInt(1000));
            System.out.printf("Fil%d ha acabat de menjar%n", numComensal);
            gana = 0;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            deixarForquilles();
        }
    }

    private void agafarForquilles() throws InterruptedException {
        boolean potMenjar = false;
        while (!potMenjar) {
            if (agafarForquillaEsquerra()) {
                if (agafarForquillaDreta()) {
                    potMenjar = true;
                    System.out.printf("Fil%d té forquilles esq(%d) dreta(%d) i gana:%d%n",
                            numComensal, forquillaEsquerra.getNum(), forquillaDreta.getNum(), gana);
                } else {
                    deixarForquilles(); 
                }
            }
            
            if (!potMenjar) {
                gana++;
                Thread.sleep(500 + random.nextInt(501));
            }
        }
    }

    private boolean agafarForquillaEsquerra() {
        System.out.printf("Fil%d intenta agafar forquilla esquerra%n", numComensal);
        synchronized (forquillaEsquerra) {
            if (forquillaEsquerra.getPropietari() == Forquilla.LLIURE) {
                forquillaEsquerra.setPropietari(numComensal);
                return true;
            }
            System.out.printf("Fil%d espera forquilla esq en mans de:%d%n",
                    numComensal, forquillaEsquerra.getPropietari());
            return false;
        }
    }

    private boolean agafarForquillaDreta() {
        synchronized (forquillaDreta) {
            if (forquillaDreta.getPropietari() == Forquilla.LLIURE) {
                forquillaDreta.setPropietari(numComensal);
                return true;
            }
            return false;
        }
    }

    private void deixarForquilles() {
        synchronized (forquillaDreta) {
            if (forquillaDreta.getPropietari() == numComensal) {
                forquillaDreta.setPropietari(Forquilla.LLIURE);
                forquillaDreta.notifyAll(); 
            }
        }
        synchronized (forquillaEsquerra) {
            if (forquillaEsquerra.getPropietari() == numComensal) {
                forquillaEsquerra.setPropietari(Forquilla.LLIURE);
                forquillaEsquerra.notifyAll();
            }
        }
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
