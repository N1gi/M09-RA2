import java.util.Random;

public class Assistent extends Thread {
    private final Random random = new Random();
    private final Esdeveniment esdeveniment;

    public Assistent(String name, Esdeveniment esdeveniment) {
        super(name);
        this.esdeveniment = esdeveniment;
    }

    @Override
    public void run() {
        try {
            while (!isInterrupted()) {
                if (random.nextBoolean()) {
                    esdeveniment.ferReserva(this);
                } else {
                    esdeveniment.cancelaReserva(this);
                }
                Thread.sleep(random.nextInt(1001));
            }
        } catch (InterruptedException e) {
            interrupt();
        } finally {
            esdeveniment.cancelaReserva(this);
        }
    }
}
