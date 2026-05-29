import java.util.Scanner;

public class Ejercicio5 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Arreglo de 10 elementos
        int[] numeros = new int[10];

        // Ingresar números
        for (int i = 0; i < numeros.length; i++) {

            System.out.print("Ingrese un numero: ");
            numeros[i] = sc.nextInt();
        }

        // Mostrar arreglo original
        System.out.println("\nArreglo original:");

        for (int i = 0; i < numeros.length; i++) {

            System.out.print(numeros[i] + " ");
        }

        // Ordenar de menor a mayor
        for (int i = 0; i < numeros.length - 1; i++) {

            for (int j = 0; j < numeros.length - 1; j++) {

                if (numeros[j] > numeros[j + 1]) {

                    int auxiliar = numeros[j];
                    numeros[j] = numeros[j + 1];
                    numeros[j + 1] = auxiliar;
                }
            }
        }

        // Mostrar arreglo ordenado
        System.out.println("\n\nArreglo ordenado de menor a mayor:");

        for (int i = 0; i < numeros.length; i++) {

            System.out.print(numeros[i] + " ");
        }

        sc.close();
    }
}