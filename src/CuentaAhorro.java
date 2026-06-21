public class CuentaAhorro {
    private String numeroCuenta;
    private double saldo;
    private double porcentajeInteres;
    private int anioVencimiento;

    public CuentaAhorro(String numeroCuenta, double saldoInicial, double porcentajeInteres, int anioVencimiento) {
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldoInicial;
        this.porcentajeInteres = porcentajeInteres;
        this.anioVencimiento = anioVencimiento;
    }

    public boolean verificarVencimiento(int anioActual) {
        if (this.anioVencimiento <= anioActual) {
            System.out.println("[ERROR] Transaccion bloqueada. La cuenta " + numeroCuenta + " esta vencida.");
            return false;
        }
        return true;
    }

    public void generarIntereses() {
        double intereses = this.saldo * (this.porcentajeInteres / 100.0);
        this.saldo += intereses;
        System.out.println("Intereses generados: $" + intereses + ". Nuevo saldo: $" + this.saldo);
    }

    public void deposito(double monto, int anioActual) {
        if (!verificarVencimiento(anioActual)) return;
        this.saldo += monto;
        System.out.println("Deposito exitoso. Nuevo saldo: $" + this.saldo);
    }

    public void pago(double monto, int anioActual) {
        if (!verificarVencimiento(anioActual)) return;
        if (this.saldo - monto < 100) {
            System.out.println("[ERROR] No se puede pagar. Las cuentas de ahorro deben mantener un minimo de $100.");
        } else {
            this.saldo -= monto;
            System.out.println("Pago exitoso. Nuevo saldo: $" + this.saldo);
        }
    }

    public String getNumeroCuenta() { return numeroCuenta; }
    public double getSaldo() { return saldo; }
}