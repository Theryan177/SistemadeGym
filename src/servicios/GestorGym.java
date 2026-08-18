
package servicios;

import gimnasio.Membresia;

/**
 *
 * @author garci
 */
public class GestorGym {
    // Método 1 imprime el resumen completo de un socio
    public void buscarCliente(Membresia socio) {
        System.out.println("=== CONSULTA POR SOCIO ===");
        socio.mostrarResumen();
        System.out.println("Total a pagar mensual: $" + socio.calcularPagoMensual());
        System.out.println("--------------------------");
    }

    // Método 2: verifica si el socio coincide con una membresia
    public void buscarCliente(Membresia socio, String tipo) {
        System.out.println("=== CONSULTA POR CATEGORÍA: " + tipo + " ===");
        socio.mostrarResumen();
        System.out.println("Total a pagar: $" + socio.calcularPagoMensual());
        System.out.println("---------------------------");
    }

    // Método 3: consultar usando un ID asignado al socio
    public void buscarCliente(int idSocio, Membresia socio) {
        System.out.println("=== Consulta POR ID N° " + idSocio + " ===");
        socio.mostrarResumen();
        System.out.println("Monto a cobrar: $" + socio.calcularPagoMensual());
        System.out.println("--------------------------");
    }
}
