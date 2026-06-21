import java.util.ArrayList;

public class ControladorSeguridad {

    public boolean validarContrasenia(String pass) {
        if (pass.length() < 8) return false;

        boolean tieneMayus = false, tieneMinus = false, tieneDigito = false, tieneEspecial = false;

        for (int i = 0; i < pass.length(); i++) {
            char c = pass.charAt(i);
            if (Character.isUpperCase(c)) tieneMayus = true;
            else if (Character.isLowerCase(c)) tieneMinus = true;
            else if (Character.isDigit(c)) tieneDigito = true;
            else tieneEspecial = true;
        }
        return tieneMayus && tieneMinus && tieneDigito && tieneEspecial;
    }

    public boolean loginAdmin(Administrador admin, String correo, String pass) {
        if (admin == null) return false;
        return admin.getCorreoElectronico().equals(correo) && admin.getContrasenia().equals(pass);
    }

    public Cliente loginCliente(ArrayList<Cliente> listaClientes, String correo, String pass) {
        for (Cliente c : listaClientes) {
            if (c.getCorreoElectronico().equals(correo) && c.getContrasenia().equals(pass)) {
                return c;
            }
        }
        return null;
    }
}