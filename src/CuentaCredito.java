public class CuentaCredito {
    private String numeroCuenta;
    private double saldo;
    private double porcentajeInteres;
    private int anioVencimiento;
    private double limiteCredito;
    private String tipo;

    public CuentaCredito(String numeroCuenta, double limiteCredito, double porcentajeInteres, int anioVencimiento, String tipo) {
        this.numeroCuenta = numeroCuenta;
        this.saldo = 0.0;
        this.porcentajeInteres = porcentajeInteres;
        this.anioVencimiento = anioVencimiento;
        this.limiteCredito = limiteCredito;
        this.tipo = tipo;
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
        System.out.println("Intereses generados: $" + intereses + ". Nueva deuda: $" + this.saldo);
    }

    public void abono(double monto, int anioActual) {
        if (!verificarVencimiento(anioActual)) return;
        if (this.saldo - monto < 0) {
            System.out.println("[ERROR] El abono excede la deuda acumulada actual.");
        } else {
            this.saldo -= monto;
            System.out.println("Abono realizado con exito. Deuda actual: $" + this.saldo);
        }
    }

    public void pago(double monto, int anioActual) {
        if (!verificarVencimiento(anioActual)) return;
        if (this.saldo + monto > limiteCredito) {
            System.out.println("[ERROR] Pago rechazado. Supera el limite de credito de $" + limiteCredito);
        } else {
            this.saldo += monto;
            System.out.println("Transaccion procesada. Nueva deuda acumulada: $" + this.saldo);
        }
    }

    public String getNumeroCuenta() { return numeroCuenta; }
    public double getSaldo() { return saldo; }
    public String getTipo() { return tipo; }
}