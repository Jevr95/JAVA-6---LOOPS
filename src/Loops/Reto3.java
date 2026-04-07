package Loops;
import java.util.Scanner;
import java.util.Random;

public class Reto3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int numeroSecreto = random.nextInt(10) + 1;
        int intento = 0;

        System.out.println("He pensado un número del 1 al 10. ¡Adivínalo!");

        while (intento != numeroSecreto) {
            System.out.print("Ingresa tu número: ");

            if (scanner.hasNextInt()) {
                intento = scanner.nextInt();

                if (intento < numeroSecreto) {
                    System.out.println("El número secreto es mayor.");
                } else if (intento > numeroSecreto) {
                    System.out.println("El número secreto es menor.");
                } else {
                    System.out.println("¡Felicidades! Adivinaste el número.");
                }
            } else {
                System.out.println("Por favor, ingresa un número válido.");
                scanner.next();
            }
        }

        scanner.close();
    }
}