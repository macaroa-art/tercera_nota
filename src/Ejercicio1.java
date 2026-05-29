import java.util.Scanner;

public class Ejercicio1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Definir el arreglo de 10 enteros
        int[] vector_numeros = new int[10];

        // Pedir los números al usuario
        for (int i = 0; i < vector_numeros.length; i++) {

            System.out.print("Ingrese un numero en la posicion " + i + ": ");
            vector_numeros[i] = sc.nextInt();
        }

        // Mostrar número, cuadrado y cubo
        for (int i = 0; i < vector_numeros.length; i++) {

            int cuadrado = vector_numeros[i] * vector_numeros[i];
            int cubo = vector_numeros[i] * vector_numeros[i] * vector_numeros[i];

            System.out.println("\nNumero: " + vector_numeros[i]);
            System.out.println("Cuadrado: " + cuadrado);
            System.out.println("Cubo: " + cubo);
        }

        sc.close();
    }
}