public class Associacio {
    private int numSocis;
    private Soci[] socis;

    public Associacio() {
        numSocis = 1000;
        socis = new Soci[numSocis];
    }

    public void iniciaCompteTempsSocis() {
        for (int i = 0; i < numSocis; i++) {
            socis[i] = new Soci();
            socis[i].start();
        }
    }

    public void esperarPeriodeSocis() {
        try {
            for (Soci soci : socis) {
                soci.join();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void mostraBalancComptes() {
        System.out.println("Saldo: " + Soci.getCompte().getSaldo());
    }

    public static void main(String[] args) {
        Associacio associacio = new Associacio();
        associacio.iniciaCompteTempsSocis();
        associacio.esperarPeriodeSocis();
        associacio.mostraBalancComptes();
    }
}
