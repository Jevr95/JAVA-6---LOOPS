package Loops;
import java.util.Scanner;
public class Reto1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese el número total de participantes: ");

        if (scanner.hasNextInt()) {
            int totalParticipantes = scanner.nextInt();

            if (totalParticipantes > 0) {
                int numeroGanador = (int) (Math.random() * totalParticipantes) + 1;
                System.out.println("Número ganador: " + numeroGanador);
            } else {
                System.out.println("Error: El número debe ser mayor a cero.");
            }
        } else {
            System.out.println("Error: Ingrese un número entero.");
        }

        scanner.close();
    }
}