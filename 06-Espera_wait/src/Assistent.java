import java.util.Random;

public class Assistent extends Thread {
    private Random random = new Random();
    private Esdeveniment esdeveniment;

    public Assistent(String name, Esdeveniment esdeveniment) {
        super(name);
        this.esdeveniment = esdeveniment;
    }
}
