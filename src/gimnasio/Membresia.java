
package gimnasio;

/**
 *
 * @author garci
 */
public abstract class Membresia{
    //Atributos de la clase padre
    private String nombreCliente;
    private double cuotaBase;
    
    //Constructor
    public Membresia(String nombreCliente, double cuotaBase) {
        this.nombreCliente = nombreCliente;
        this.cuotaBase = cuotaBase;
    }
    
    //Getters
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
        System.out.println("Socio: " + nombreCliente);
        System.out.println("Cuota Base: $" + cuotaBase);
    }
}
