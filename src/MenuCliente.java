import java.util.Scanner;

public class MenuCliente {
    private Scanner scanner;
    private int anioActualSistema;

    public MenuCliente(Scanner scanner, int anioActualSistema) {
        this.scanner = scanner;
        this.anioActualSistema = anioActualSistema;
    }

    public void ejecutar(Cliente cliente) {
        int opcion = 0;
        while (opcion != 4) {
            System.out.println("\n====== SUBMENU CLIENTE: " + cliente.getNombreCompleto() + " ======");
            System.out.println("1. Abrir nueva Cuenta Bancaria");
            System.out.println("2. Realizar Operacion (Pago, Deposito, Interes, Abono)");
            System.out.println("3. Ver Reporte de Estado Consolidado");
            System.out.println("4. Volver al Menu Principal");
            System.out.print("Seleccione una opcion: ");

            try {
                opcion = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                continue;
            }

            if (opcion == 1) {
                crearCuenta(cliente);
            }
            else if (opcion == 2) {
                gestionarTransacciones(cliente);
            }
            else if (opcion == 3) {
                mostrarEstadoConsolidado(cliente);
            }
        }
    }

    private void crearCuenta(Cliente cliente) {
        System.out.println("Tipo de cuenta:\n1. Ahorro\n2. Debito\n3. Credito");
        System.out.print("Seleccione una opcion: ");
        int t = 0;
        try { t = Integer.parseInt(scanner.nextLine()); } catch(NumberFormatException e) { return; }

        System.out.print("Numero de cuenta: "); String num = scanner.nextLine();

        double intAnual = 0;
        System.out.print("Interes anual (%): ");
        try { intAnual = Double.parseDouble(scanner.nextLine()); } catch(NumberFormatException e) { return; }

        int anioVence = 0;
        System.out.print("Anio de vencimiento: ");
        try { anioVence = Integer.parseInt(scanner.nextLine()); } catch(NumberFormatException e) { return; }

        if (t == 1) {
            double saldo = 0;
            System.out.print("Saldo de apertura (Min $100): ");
            try { saldo = Double.parseDouble(scanner.nextLine()); } catch(NumberFormatException e) { return; }

            if (saldo < 100) System.out.println("[ERROR] Rechazado. Minimo requerido de $100.");
            else { cliente.getCuentasAhorro().add(new CuentaAhorro(num, saldo, intAnual, anioVence)); System.out.println("Cuenta de Ahorro creada."); }
        } else if (t == 2) {
            double saldo = 0;
            System.out.print("Saldo inicial: ");
            try { saldo = Double.parseDouble(scanner.nextLine()); } catch(NumberFormatException e) { return; }

            cliente.getCuentasDebito().add(new CuentaDebito(num, saldo, intAnual, anioVence)); System.out.println("Cuenta de Debito creada.");
        } else if (t == 3) {
            double limite = 0;
            System.out.print("Limite de credito: ");
            try { limite = Double.parseDouble(scanner.nextLine()); } catch(NumberFormatException e) { return; }

            System.out.print("Categoria (Cashback, Millas...): "); String cat = scanner.nextLine();
            cliente.getCuentasCredito().add(new CuentaCredito(num, limite, intAnual, anioVence, cat)); System.out.println("Cuenta de Credito creada.");
        }
    }

    private void gestionarTransacciones(Cliente cliente) {
        System.out.println("Seleccione tipo:\n1. Ahorro\n2. Debito\n3. Credito");
        System.out.print("Seleccione una opcion: ");
        int seleccion = 0;
        try { seleccion = Integer.parseInt(scanner.nextLine()); } catch(NumberFormatException e) { return; }

        System.out.print("Numero de cuenta: "); String numBuscar = scanner.nextLine();

        if (seleccion == 1) {
            for (CuentaAhorro ca : cliente.getCuentasAhorro()) {
                if (ca.getNumeroCuenta().equals(numBuscar)) {
                    System.out.println("1. Pago\n2. Deposito\n3. Aplicar Interes");
                    System.out.print("Seleccione una opcion: ");
                    int op = 0;
                    try { op = Integer.parseInt(scanner.nextLine()); } catch(NumberFormatException e) { return; }

                    double monto = 0;
                    if (op == 1) {
                        System.out.print("Monto: ");
                        try { monto = Double.parseDouble(scanner.nextLine()); } catch(NumberFormatException e) { return; }
                        ca.pago(monto, anioActualSistema);
                    }
                    else if (op == 2) {
                        System.out.print("Monto: ");
                        try { monto = Double.parseDouble(scanner.nextLine()); } catch(NumberFormatException e) { return; }
                        ca.deposito(monto, anioActualSistema);
                    }
                    else if (op == 3) ca.generarIntereses();
                }
            }
        } else if (seleccion == 2) {
            for (CuentaDebito cd : cliente.getCuentasDebito()) {
                if (cd.getNumeroCuenta().equals(numBuscar)) {
                    System.out.println("1. Pago\n2. Deposito\n3. Aplicar Interes");
                    System.out.print("Seleccione una opcion: ");
                    int op = 0;
                    try { op = Integer.parseInt(scanner.nextLine()); } catch(NumberFormatException e) { return; }

                    double monto = 0;
                    if (op == 1) {
                        System.out.print("Monto: ");
                        try { monto = Double.parseDouble(scanner.nextLine()); } catch(NumberFormatException e) { return; }
                        cd.pago(monto, anioActualSistema);
                    }
                    else if (op == 2) {
                        System.out.print("Monto: ");
                        try { monto = Double.parseDouble(scanner.nextLine()); } catch(NumberFormatException e) { return; }
                        cd.deposito(monto, anioActualSistema);
                    }
                    else if (op == 3) cd.generarIntereses();
                }
            }
        } else if (seleccion == 3) {
            for (CuentaCredito cc : cliente.getCuentasCredito()) {
                if (cc.getNumeroCuenta().equals(numBuscar)) {
                    System.out.println("1. Pago (Consumo)\n2. Abonar Deuda\n3. Aplicar Interes");
                    System.out.print("Seleccione una opcion: ");
                    int op = 0;
                    try { op = Integer.parseInt(scanner.nextLine()); } catch(NumberFormatException e) { return; }

                    double monto = 0;
                    if (op == 1) {
                        System.out.print("Monto: ");
                        try { monto = Double.parseDouble(scanner.nextLine()); } catch(NumberFormatException e) { return; }
                        cc.pago(monto, anioActualSistema);
                    }
                    else if (op == 2) {
                        System.out.print("Monto: ");
                        try { monto = Double.parseDouble(scanner.nextLine()); } catch(NumberFormatException e) { return; }
                        cc.abono(monto, anioActualSistema);
                    }
                    else if (op == 3) cc.generarIntereses();
                }
            }
        }
    }

    private void mostrarEstadoConsolidado(Cliente cliente) {
        System.out.println("\n====== ESTADO CONSOLIDADO TOTAL ======");
        double balanceTotal = 0;
        for (CuentaAhorro ca : cliente.getCuentasAhorro()) { System.out.println(" -> Ahorro " + ca.getNumeroCuenta() + ": $" + ca.getSaldo()); balanceTotal += ca.getSaldo(); }
        for (CuentaDebito cd : cliente.getCuentasDebito()) { System.out.println(" -> Debito " + cd.getNumeroCuenta() + ": $" + cd.getSaldo()); balanceTotal += cd.getSaldo(); }
        for (CuentaCredito cc : cliente.getCuentasCredito()) { System.out.println(" -> Credito " + cc.getNumeroCuenta() + ": $" + cc.getSaldo() + " (Deuda)"); balanceTotal -= cc.getSaldo(); }
        System.out.println("---------------------------------------------");
        System.out.println("BALANCE CONSOLIDADO NETO: $" + balanceTotal);
    }
}