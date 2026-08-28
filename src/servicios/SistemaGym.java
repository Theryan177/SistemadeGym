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

        // Cuota
        double cuota;

        do {
            System.out.print("Cuota base: ");
            cuota = sc.nextDouble();

            if (cuota <= 0) {
                System.out.println("La cuota debe ser mayor a 0.");
            }

        } while (cuota <= 0);

        // Tipo
        int tipo;

        do {
            System.out.println("Tipo de membresía:");
            System.out.println("1. Básica");
            System.out.println("2. Premium");
            System.out.print("Selecciona: ");
            tipo = sc.nextInt();

            if (tipo != 1 && tipo != 2) {
                System.out.println("Opción no válida.");
            }

        } while (tipo != 1 && tipo != 2);

        Membresia socio1;

        if (tipo == 1) {

            System.out.print("¿Incluye locker? (true/false): ");
            boolean locker = sc.nextBoolean();

            socio1 = new MembresiaBasica(nombre, cuota, locker);

        } else {
            double entrenador;
            do {
                System.out.print("Costo del entrenador: ");
                entrenador = sc.nextDouble();

                if (entrenador < 0) {
                    System.out.println("El costo no puede ser negativo.");
                }

            } while (entrenador < 0);

            socio1 = new MembresiaPremium(nombre, cuota, entrenador);
        }

        // Registrar un socio
        gestor.registrar(socio1);


        // REGISTRAR DOS SOCIOS
        sc.nextLine();

        System.out.println("\n REGISTRO DE DOS SOCIOS ");

        // Segundo socio
        System.out.print("Nombre del segundo socio: ");
        String nombre2 = sc.nextLine();

        System.out.print("Cuota base: ");
        double cuota2 = sc.nextDouble();

        System.out.print("Costo del entrenador: ");
        double entrenador2 = sc.nextDouble();

        Membresia socio2 = new MembresiaPremium(nombre2, cuota2, entrenador2);


        // Tercer socio
        sc.nextLine();

        System.out.print("Nombre del tercer socio: ");
        String nombre3 = sc.nextLine();

        System.out.print("Cuota base: ");
        double cuota3 = sc.nextDouble();

        System.out.print("¿Incluye locker? (true/false): ");
        boolean locker3 = sc.nextBoolean();

        Membresia socio3 =
                new MembresiaBasica(nombre3, cuota3, locker3);

        // Registrar dos socios
        gestor.registrar(socio2, socio3);


        // REGISTRAR VARIOS SOCIOS

        Membresia socio4 =new MembresiaPremium("Luis Ruiz", 500, 350);

        Membresia[] socios = {socio4};

        // Registrar varios socios
        gestor.registrar(socios);
        // MOSTRAR TODOS LOS SOCIOS
        System.out.println("\n SOCIOS REGISTRADOS ");
        gestor.mostrarSocios();

        sc.close();
    }
}