import java.util.ArrayList;

public class Cliente {
    private String nombreCompleto;
    private String cedula;
    private String correoElectronico;
    private String contrasenia;
    private String sexo;
    private String profesion;
    private String direccion;

    private ArrayList<CuentaAhorro> cuentasAhorro = new ArrayList<>();
    private ArrayList<CuentaDebito> cuentasDebito = new ArrayList<>();
    private ArrayList<CuentaCredito> cuentasCredito = new ArrayList<>();

    public Cliente(String nombreCompleto, String cedula, String correoElectronico, String contrasenia,
                   String sexo, String profesion, String direccion) {
        this.nombreCompleto = nombreCompleto;
        this.cedula = cedula;
        this.correoElectronico = correoElectronico;
        this.contrasenia = contrasenia;
        this.sexo = sexo;
        this.profesion = profesion;
        this.direccion = direccion;
    }


    public String getNombreCompleto() { return nombreCompleto; }
    public String getCedula() { return cedula; }
    public String getCorreoElectronico() { return correoElectronico; }
    public String getContrasenia() { return contrasenia; }

    public ArrayList<CuentaAhorro> getCuentasAhorro() { return cuentasAhorro; }
    public ArrayList<CuentaDebito> getCuentasDebito() { return cuentasDebito; }
    public ArrayList<CuentaCredito> getCuentasCredito() { return cuentasCredito; }
}