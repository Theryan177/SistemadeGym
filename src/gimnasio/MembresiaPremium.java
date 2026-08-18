/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gimnasio;

/**
 *
 * @author garci
 */
public class MembresiaPremium extends Membresia{
    //Atributos de la clase hija
    private double costoEntrenador;
    
    //Constructor
    public MembresiaPremium(String nombreCliente, double cuotaBase,double costoEntrenador) {
        super(nombreCliente, cuotaBase);
        this.costoEntrenador = costoEntrenador;
    }
    
    //Getter
    public double getCostoEntrenador() {
        return costoEntrenador;
    }
    
    //Sobreescritura metodo abstracto
    @Override
    public double calcularPagoMensual() {
        return getCuotaBase() + costoEntrenador;
    }
    
}
