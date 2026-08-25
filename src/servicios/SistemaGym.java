package servicios;
import gimnasio.Membresia;
import gimnasio.MembresiaBasica;
import gimnasio.MembresiaPremium;
import java.util.Scanner;
public class SistemaGym {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        GestorGym gestor = new GestorGym();
        // REGISTRAR UN SOCIO

        System.out.println(" REGISTRO DE SOCIO ");

        System.out.print("Nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Cuota base: ");
        double cuota = sc.nextDouble();

        System.out.println("Tipo de membresía:");
        System.out.println("1. Básica");
        System.out.println("2. Premium");
        System.out.print("Selecciona: ");
        int tipo = sc.nextInt();

        Membresia socio1;

        if (tipo == 1) {
            System.out.print("¿Incluye locker? (true/false): ");
            boolean locker = sc.nextBoolean();
            socio1 = new MembresiaBasica(nombre, cuota, locker);
        } else {
            System.out.print("Costo del entrenador: ");
            double entrenador = sc.nextDouble();
            socio1 = new MembresiaPremium(nombre, cuota, entrenador);
        }

        // Sobrecarga para registrar un socio
        gestor.registrar(socio1);

        sc.nextLine();

        // REGISTRAR DOS SOCIOS
        System.out.println(" REGISTRO DE DOS SOCIOS ");

        // Segundo socio
        System.out.print("Nombre del segundo socio: ");
        String nombre2 = sc.nextLine();
        System.out.print("Cuota base: ");
        double cuota2 = sc.nextDouble();
        System.out.print("Costo del entrenador: ");
        double entrenador2 = sc.nextDouble();
        Membresia socio2 = new MembresiaPremium(nombre2,cuota2,entrenador2);

        sc.nextLine();

        // Tercer socio
        System.out.print("Nombre del tercer socio: ");
        String nombre3 = sc.nextLine();

        System.out.print("Cuota base: ");
        double cuota3 = sc.nextDouble();

        System.out.print("¿Incluye locker? (true/false): ");
        boolean locker3 = sc.nextBoolean();

        Membresia socio3 = new MembresiaBasica(nombre3,cuota3,locker3);

        // Sobrecarga para registrar dos socios
        gestor.registrar(socio2, socio3);

        // REGISTRAR VARIOS SOCIOS
        // Cuarto socio
        Membresia socio4 = new MembresiaPremium("Luis Ruiz",500,350
        );
        // Arreglo para demostrar la tercera sobrecarga
        Membresia[] socios = {socio4};
        gestor.registrar(socios);
        // MOSTRAR TODOS LOS SOCIOS
        System.out.println("SOCIOS REGISTRADOS");
        gestor.mostrarSocios();

        sc.close();
    }
}