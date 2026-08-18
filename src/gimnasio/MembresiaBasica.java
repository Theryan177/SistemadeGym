
package gimnasio;

/**
 *
 * @author garci
 */
public class MembresiaBasica extends Membresia{
    //Atributos de la clase hija
    private boolean incluyeLocker;
    
    //Constructor
    public MembresiaBasica(String nombreCliente, double cuotaBase,boolean incluyeLocker) {
        super(nombreCliente, cuotaBase);
        this.incluyeLocker = incluyeLocker;
    }
    
    // Getter
    public boolean getIncluyeLocker() {
        return incluyeLocker;
    }
    
    //Metodo abstracto sobreescrito
    @Override
    public double calcularPagoMensual() {
        if (incluyeLocker) {
            return getCuotaBase() + 100.0; // Cargo por locker
        }
        return getCuotaBase();
    }
    
}
