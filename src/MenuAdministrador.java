import java.util.ArrayList;
import java.util.Scanner;

public class MenuAdministrador {
    private Scanner scanner;
    private ControladorSeguridad seguridad;

    public MenuAdministrador(Scanner scanner, ControladorSeguridad seguridad) {
        this.scanner = scanner;
        this.seguridad = seguridad;
    }

    public void ejecutar(ArrayList<Cliente> listaClientes) {
        int opcion = 0;
        while (opcion != 3) {
            System.out.println("\n====== SUBMENU ADMINISTRADOR ======");
            System.out.println("1. Registrar Cliente");
            System.out.println("2. Imprimir Reporte de Clientes y Cuentas");
            System.out.println("3. Volver al Menu Principal");
            System.out.print("Seleccione una opcion: ");

            try {
                opcion = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                continue;
            }

            if (opcion == 1) {
                registrarCliente(listaClientes);
            }
            else if (opcion == 2) {
                mostrarReporteGeneral(listaClientes);
            }
        }
    }

    private void registrarCliente(ArrayList<Cliente> listaClientes) {
        System.out.print("Nombre completo: "); String nombre = scanner.nextLine();
        System.out.print("Cedula: "); String cedula = scanner.nextLine();
        System.out.print("Sexo: "); String sexo = scanner.nextLine();
        System.out.print("Correo electronico: "); String correo = scanner.nextLine();
        System.out.print("Profesion: "); String profesion = scanner.nextLine();
        System.out.print("Direccion: "); String direccion = scanner.nextLine();

        String pass = "";
        boolean esValida = false;
        while (!esValida) {
            System.out.print("Contrasenia del cliente: ");
            pass = scanner.nextLine();
            if (seguridad.validarContrasenia(pass)) {
                esValida = true;
            } else {
                System.out.println("[ERROR] Contrasenia insegura. Reintente.");
            }
        }

        listaClientes.add(new Cliente(nombre, cedula, correo, pass, sexo, profesion, direccion));
        System.out.println("Cliente guardado en el sistema.");
    }

    private void mostrarReporteGeneral(ArrayList<Cliente> listaClientes) {
        System.out.println("\n====== REPORTE DE CUENTAS EMITIDO POR ADMIN ======");
        for (Cliente c : listaClientes) {
            System.out.println("Cliente: " + c.getNombreCompleto() + " | Ced: " + c.getCedula());
            for (CuentaAhorro ca : c.getCuentasAhorro()) System.out.println("   [Ahorro] ID: " + ca.getNumeroCuenta() + " | Saldo: $" + ca.getSaldo());
            for (CuentaDebito cd : c.getCuentasDebito()) System.out.println("   [Debito] ID: " + cd.getNumeroCuenta() + " | Saldo: $" + cd.getSaldo());
            for (CuentaCredito cc : c.getCuentasCredito()) System.out.println("   [Credito] ID: " + cc.getNumeroCuenta() + " | Deuda: $" + cc.getSaldo() + " | Tipo: " + cc.getTipo());
        }
    }
}