package servicios;
import gimnasio.Membresia;
public class GestorGym {

    // Arreglo donde se almacenan los socios registrados
    private Membresia[] socios;

    // Cantidad de socios registrados actualmente
    private int cantidadSocios;

    // Constructor por defecto
    public GestorGym() {
        socios = new Membresia[100];
        cantidadSocios = 0;
    }

    // Registrar un socio
    public void registrar(Membresia socio) {

        if (socio == null) {
        System.out.println("Error: el socio no puede ser null.");
        return;
        }
        if (cantidadSocios >= socios.length) {
        System.out.println("No hay espacio para registrar más socios.");
        return;
        }

        socios[cantidadSocios] = socio;
        cantidadSocios++;

        System.out.println("Socio registrado correctamente.");
        socio.mostrarResumen();
    }

    // Registrar dos socios
    public void registrar(Membresia socio1, Membresia socio2) {

        registrar(socio1);
        registrar(socio2);
    }
    // Registrar varios socios mediante un arreglo
    public void registrar(Membresia[] nuevosSocios) {

        if (nuevosSocios == null) {
        System.out.println("Error: el arreglo de socios no puede ser null.");
        return;
        }
        for (Membresia socio : nuevosSocios) {
            registrar(socio);
        }
    }

    // Mostrar todos los socios registrados
    public void mostrarSocios() {

        if (cantidadSocios == 0) {

            System.out.println("No hay socios registrados.");
            return;
        }
        System.out.println(" SOCIOS REGISTRADOS ");

        for (int i = 0; i < cantidadSocios; i++) {
            socios[i].mostrarResumen();
        }
    }
}