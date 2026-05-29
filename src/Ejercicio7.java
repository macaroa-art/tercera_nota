import java.util.Scanner;

public class Ejercicio7 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Arreglos
        int[] vector1 = new int[5];
        int[] vector2 = new int[5];
        int[] vector3 = new int[5];

        // Llenar vector1
        System.out.println("Ingrese los valores del vector1:");

        for (int i = 0; i < vector1.length; i++) {

            System.out.print("Posicion " + i + ": ");
            vector1[i] = sc.nextInt();
        }

        // Llenar vector2
        System.out.println("\nIngrese los valores del vector2:");

        for (int i = 0; i < vector2.length; i++) {

            System.out.print("Posicion " + i + ": ");
            vector2[i] = sc.nextInt();
        }

        // Sumar vectores
        for (int i = 0; i < vector3.length; i++) {

            vector3[i] = vector1[i] + vector2[i];
        }

        // Mostrar vector3
        System.out.println("\nResultado del vector3:");

        for (int i = 0; i < vector3.length; i++) {

            System.out.println("Posicion " + i + ": " + vector3[i]);
        }

        sc.close();
    }
}