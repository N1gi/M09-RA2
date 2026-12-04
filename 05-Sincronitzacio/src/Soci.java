import java.util.Random;

public class Soci extends Thread {
    private static Compte compte;
    private Random random = new Random();
    private float aportacio;
    private int esperaMax;
    private int maxAnys;

    public Soci() {
        aportacio = 10f;
        esperaMax = 100;
        maxAnys = 10;
        compte = Compte.getInstance();
    }

    public static Compte getCompte() {
        return compte;
    }

    @Override
    public void run() {
        float currentSaldo = 0f;
        for (int i = 0; i < maxAnys; i++) {
            for (int j = 0; j < 12; j++) {
                try {
                    sleep(random.nextInt(esperaMax));
                    synchronized (compte) { 
                        currentSaldo = compte.getSaldo();
                        if (j % 2 == 0) {
                            compte.setSaldo(currentSaldo + aportacio);
                        } else {
                            compte.setSaldo(currentSaldo - aportacio);
                        }
                            
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }

    }

}
