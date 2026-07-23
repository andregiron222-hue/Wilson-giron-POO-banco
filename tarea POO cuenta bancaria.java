public class Main {

    static class CuentaBancaria {
        private String titular;
        private String numeroCuenta;
        private double saldo;

        public CuentaBancaria(String titular, String numeroCuenta, double saldo) {
            this.titular = titular;
            this.numeroCuenta = numeroCuenta;
            this.saldo = saldo;
        }

        public void depositar(double monto) {
            if (monto > 0) {
                saldo += monto;
            }
        }

        public boolean retirar(double monto) {
            if (monto > 0 && saldo >= monto) {
                saldo -= monto;
                return true;
            }
            return false;
        }

        public double consultarSaldo() {
            return saldo;
        }

        public String getTitular() {
            return titular;
        }
    }

    public static void main(String[] args) {

        CuentaBancaria cuenta1 = new CuentaBancaria("Juan Perez", "001", 1000);
        CuentaBancaria cuenta2 = new CuentaBancaria("Maria Lopez", "002", 500);

        cuenta1.depositar(300);
        cuenta2.depositar(200);

        if (cuenta1.retirar(700)) {
            System.out.println("Retiro exitoso de " + cuenta1.getTitular());
        } else {
            System.out.println("Saldo insuficiente en " + cuenta1.getTitular());
        }

        if (cuenta2.retirar(800)) {
            System.out.println("Retiro exitoso de " + cuenta2.getTitular());
        } else {
            System.out.println("Saldo insuficiente en " + cuenta2.getTitular());
        }

        for (int i = 0; i < 3; i++) {
            cuenta1.depositar(100);
            cuenta2.depositar(50);
        }

        System.out.println("\nSaldo final:");
        System.out.println(cuenta1.getTitular() + ": $" + cuenta1.consultarSaldo());
        System.out.println(cuenta2.getTitular() + ": $" + cuenta2.consultarSaldo());
    }
}