package Loops;
import java.util.Scanner;

public class Reto6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("¿Cuántos números de la secuencia de Fibonacci deseas ver?: ");
        int cantidad = scanner.nextInt();

        int a = 0;
        int b = 1;

        for (int i = 0; i < cantidad; i++) {
            System.out.print(a + " ");
            int siguiente = a + b;
            a = b;
            b = siguiente;
        }

        scanner.close();
    }
}