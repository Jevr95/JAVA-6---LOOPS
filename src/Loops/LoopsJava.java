package Loops;

import java.util.Locale;

public class LoopsJava {
    public static void main(String[] args) {
        // -- Contador ciclo for
        for (int i = 1; i <= 10; i++) {
            // Operaciones
            System.out.println("Contador: " + i);
        } // for

        // -- Programa que muestre los caracteres de un String
        String name = "Henry";

        for (int i = 0; i < name.length(); i++) {
            char caracter = name
                    .toLowerCase()
                    .charAt(i);
            System.out.println("El caracter es: " + caracter);
        } // for
    } // main
} // class
