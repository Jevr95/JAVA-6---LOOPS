package Loops;
import java.util.Scanner;

public class Reto5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nombre de usuario: ");
        String usuario = scanner.nextLine();
        System.out.print("Contraseña: ");
        String password = scanner.nextLine();

        int opcion;

        do {
            System.out.println("\n--- Menú Bancario ---");
            System.out.println("1. Consultar saldo");
            System.out.println("2. Ingresar dinero");
            System.out.println("3. Retirar dinero");
            System.out.println("4. Consultar últimos movimientos");
            System.out.println("5. Convertir divisas");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1 -> System.out.println("Opción elegida: Consultar saldo");
                case 2 -> System.out.println("Opción elegida: Ingresar dinero");
                case 3 -> System.out.println("Opción elegida: Retirar dinero");
                case 4 -> System.out.println("Opción elegida: Consultar últimos movimientos");
                case 5 -> {
                    System.out.println("Conversiones disponibles: MXN, USD, EUR");
                    System.out.print("Elija divisa origen: ");
                    String origen = scanner.next();
                    System.out.print("Elija divisa destino: ");
                    String destino = scanner.next();
                    System.out.println("Convirtiendo de " + origen + " a " + destino + "...");
                }
                case 0 -> System.out.println("Saliendo del sistema...");
                default -> System.out.println("Opción no válida.");
            }
        } while (opcion != 0);

        scanner.close();
    }
}