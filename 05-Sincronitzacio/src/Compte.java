public class Compte {
    private static Compte compte;
    private float saldo = 0.00f;

    public static Compte getInstance() {
        if (compte == null) {
            compte = new Compte();
        }
        return compte;
    }

    public float getSaldo() {
        return saldo;
    }

    public void setSaldo(float saldo) {
        this.saldo = saldo;
    }
    
}
