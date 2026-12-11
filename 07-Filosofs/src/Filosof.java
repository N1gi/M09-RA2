import java.util.Random;

public class Filosof extends Thread {
    private Forquilla forquillaEsquerra;
    private Forquilla forquillaDreta;
    private Random random = new Random();
    private int gana = 0;

    public Filosof(String nom, Forquilla forquillaEsquerra, Forquilla forquillaDreta) {
        super(nom);
        this.forquillaEsquerra = forquillaEsquerra;
        this.forquillaDreta = forquillaDreta;
    }

    public void pensar() {
        System.out.printf("Filòsof: %s pensant%n", getName());
        try {
            Thread.sleep(1000 + random.nextInt(1000));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public void menjar() {
        System.out.printf("Filòsof: %s menja%n", getName());
        try {
            Thread.sleep(1000 + random.nextInt(1000));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return;
        }
        System.out.printf("Filòsof: %s ha acabat de menjar%n", getName());
        gana = 0;
    }

    @Override
    public void run() {
        while (true) {
            if (!forquillaEsquerra.isEnUs()) {
                forquillaEsquerra.setEnUs(true);
                boolean dretaLliure;
                try {
                    System.out.printf("Filòsof: %s agafa la forquilla esquerra %d%n", getName(), forquillaEsquerra.getNum());
                    dretaLliure = !forquillaDreta.isEnUs();
                    if (dretaLliure) {
                        forquillaDreta.setEnUs(true);
                        try {
                            System.out.printf("Filòsof: %s agafa la forquilla dreta %d%n", getName(), forquillaDreta.getNum());
                            menjar();
                        } finally {
                            forquillaDreta.setEnUs(false);
                        }
                    }
                } finally {
                    forquillaEsquerra.setEnUs(false);
                }
                if (dretaLliure) {
                    if (!isInterrupted()) {
                        pensar();
                    }
                    continue;
                }
                System.out.printf("Filòsof: %s deixa l'esquerra(%d) i espera (dreta ocupada)%n", getName(), forquillaEsquerra.getNum());
            }
            gana++;
            System.out.printf("Filòsof: %s gana=%d%n", getName(), gana);
            try {
                int espera = 500 + Math.max(random.nextInt(501), random.nextInt(501));
                Thread.sleep(espera);
            } catch (InterruptedException e) {
                interrupt();
                return;
            }
        }
    }
}
