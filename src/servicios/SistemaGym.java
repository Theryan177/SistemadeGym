
package servicios;

import gimnasio.Membresia;
import gimnasio.MembresiaBasica;
import gimnasio.MembresiaPremium;

/**
 *
 * @author garci
 */
public class SistemaGym {
    public static void main(String[] args) {
        //Instancia de Metodos de las clases
        Membresia socio1 = new MembresiaBasica("Bryan Garcia", 500.0, true);
        Membresia socio2 = new MembresiaPremium("Gael Morin", 500.0, 350.0);
        Membresia socio3 = new MembresiaBasica("Luiz Ruiz", 500.0,false);
        
        System.out.println("--- RESUMEN DE MEMBRESÍAS ---");
        socio1.mostrarResumen();
        System.out.println("Total a pagar: $" + socio1.calcularPagoMensual());
        System.out.println("-----------------------------");
        
        socio2.mostrarResumen();
        System.out.println("Total a pagar: $" + socio2.calcularPagoMensual());
        System.out.println("-----------------------------");
        
        // Usamos el GestorGym
        GestorGym gestor = new GestorGym();
        gestor.buscarCliente(socio1);                          
        gestor.buscarCliente(socio2, "Premium");      
        gestor.buscarCliente(socio1, "Basica");      
        gestor.buscarCliente(1042, socio3);
    }
}
