package Loops;
import java.util.Scanner;

public class Reto4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese la edad del usuario: ");
        int edad = scanner.nextInt();

        System.out.print("Ingrese los ingresos mensuales: ");
        double ingresos = scanner.nextDouble();

        double primaBase = 0;

        if (edad > 70) {
            primaBase = 500;
        } else if (edad >= 50) {
            primaBase = 400;
        } else if (edad >= 30) {
            primaBase = 250;
        } else {
            primaBase = 100;
        }

        double aumento = (ingresos >= 300) ? 0.10 : 0.05;
        double primaFinal = primaBase * (1 + aumento);

        System.out.println("La prima mensual a pagar es: $" + primaFinal);

        scanner.close();
    }
}