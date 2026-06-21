import java.util.ArrayList;
import java.util.Scanner;

public class MenuPrincipal {
    private Administrador admin = null;
    private ArrayList<Cliente> listaClientes = new ArrayList<>();
    private int anioActualSistema = 2026;

    private Scanner scanner = new Scanner(System.in);

    private ControladorSeguridad seguridad = new ControladorSeguridad();
    private MenuAdministrador menuAdmin = new MenuAdministrador(scanner, seguridad);
    private MenuCliente menuCliente = new MenuCliente(scanner, anioActualSistema);

    public void mostrarMenu() {
        int opcion = 0;
        while (opcion != 4) {
            System.out.println("\n====== MENU PRINCIPAL ======");
            System.out.println("1. Registrar Administrador (Unico)");
            System.out.println("2. Entrar al Menu Administrador");
            System.out.println("3. Entrar al Menu Clientes");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opcion: ");


            try {
                opcion = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                continue;
            }

            if (opcion == 1) {
                crearAdmin();
            }
            else if (opcion == 2) {
                procesarLoginAdmin();
            }
            else if (opcion == 3) {
                procesarLoginCliente();
            }
        }
        System.out.println("Programa finalizado correctamente.");
        scanner.close();
    }

    private void crearAdmin() {
        if (admin != null) {
            System.out.println("[ERROR] Ya existe un administrador registrado.");
            return;
        }
        System.out.print("Nombre completo: "); String nombre = scanner.nextLine();
        System.out.print("Cedula: "); String cedula = scanner.nextLine();
        System.out.print("Correo electronico: "); String correo = scanner.nextLine();

        String pass = "";
        boolean esValida = false;
        while (!esValida) {
            System.out.print("Contrasenia (Min 8 caracteres, 1 Mayus, 1 Minus, 1 Num, 1 Especial): ");
            pass = scanner.nextLine();
            if (seguridad.validarContrasenia(pass)) esValida = true;
            else System.out.println("[ERROR] Formato de contrasenia incorrecto.");
        }
        admin = new Administrador(nombre, cedula, correo, pass);
        System.out.println("Administrador creado de forma exitosa.");
    }

    private void procesarLoginAdmin() {
        System.out.print("Correo Admin: "); String correo = scanner.nextLine();
        System.out.print("Contrasenia: "); String pass = scanner.nextLine();

        if (seguridad.loginAdmin(admin, correo, pass)) {
            menuAdmin.ejecutar(listaClientes);
        } else {
            System.out.println("[ERROR] Credenciales no validas.");
        }
    }

    private void procesarLoginCliente() {
        if (admin == null) {
            System.out.println("[ERROR] Se requiere la existencia de un administrador en el sistema.");
            return;
        }
        System.out.print("Correo Cliente: "); String correo = scanner.nextLine();
        System.out.print("Contrasenia: "); String pass = scanner.nextLine();

        Cliente c = seguridad.loginCliente(listaClientes, correo, pass);
        if (c != null) {
            menuCliente.ejecutar(c);
        } else {
            System.out.println("[ERROR] No se pudo autenticar al cliente.");
        }
    }
}