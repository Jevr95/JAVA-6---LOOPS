package Loops;

import java.util.Scanner;

public class While {
    public static void main(String[] args) {

//        // -- While
//        int contador = 1;
//
//          while (contador <= 10){
//            //Operaciones, impresión de mensajes o resultados
//            System.out.println("El contador es: " + contador);
//            //Incrementamos el contador de uno en uno para evitar un bucle infinito
//            contador ++;
//        }
        // Do while
//        int contador = 1;
//
//        do {
//            System.out.println("El contador es: " + contador);
//            contador++;
//        }while (contador <= 5);

        //Switch - como menú
        Scanner scanner = new Scanner(System.in);
        int opcion;

do{
        System.out.println("MENÚ");
        System.out.println("1. Opción 1");
        System.out.println("2. Opción 2");
        System.out.println("3. Salir...");

        opcion = scanner.nextInt();

        switch (opcion) {
            case 1:
                System.out.println("Has elegido la opción 1");
                break;
            case 2:
                System.out.println("Hes elegido la opción 2");
                break;
            case 3:
                System.out.println("Has elegido la opción 3");
                break;
            default:
                System.out.println("Opción no válida");
        }
}while(opcion !=3);


    }
}
