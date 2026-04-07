package Loops;
import java.util.Scanner;

public class Reto2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese un texto: ");
        String original = scanner.nextLine();

        String limpio = original.replace(" ", "").toLowerCase();
        String invertido = "";

        for (int i = limpio.length() - 1; i >= 0; i--) {
            invertido += limpio.charAt(i);
        }

        if (limpio.equals(invertido)) {
            System.out.println("Es un palíndromo");
        } else {
            System.out.println("No es un palíndromo");
        }

        scanner.close();
    }
}