
package gimnasio;

/**
 *
 * @author garci
 */  
public abstract class Membresia{
    
    // Contador compartido por todos los usuarios.
    // Permite generar IDs automáticamente de uno en uno. - Angel
    private static int contadorUsuarios = 0;

    //Atributos de la clase padre
    private int idUsuario;
    private String nombreCliente;
    private double cuotaBase;
    
    //Constructor
    public Membresia(String nombreCliente, double cuotaBase) {
        // Incrementa el contador y asigna el nuevo número al usuario.
        this.idUsuario = ++contadorUsuarios;

        this.nombreCliente = nombreCliente;
        this.cuotaBase = cuotaBase;
    }
    
    //Getters
    //Agregue el get de id
    public int getIdUsuario() {
        return idUsuario;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public double getCuotaBase() {
        return cuotaBase;
    }
    
    //Metodo abstracto
    public abstract double calcularPagoMensual();
    
    //Metodo mostrar
    public void mostrarResumen() {
        System.out.println("ID de usuario: " + idUsuario);
        System.out.println("Socio: " + nombreCliente);
        System.out.println("Cuota Base: $" + cuotaBase);
        System.out.println("Pago Mensual: $" + calcularPagoMensual());
    }
}
