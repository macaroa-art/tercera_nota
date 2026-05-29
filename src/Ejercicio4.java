import java.util.Scanner;

public class Ejercicio4 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Arreglo de 10 enteros
        int[] numeros = new int[10];

        int contador = 0;
        int numero;

        // Llenar arreglo
        while (contador < numeros.length) {

            System.out.print("Ingrese un numero: ");
            numero = sc.nextInt();

            // Si el número es negativo, termina
            if (numero < 0) {
                break;
            }

            numeros[contador] = numero;
            contador++;
        }

        // Mostrar solo los elementos ingresados
        System.out.println("\nNumeros ingresados:");

        for (int i = 0; i < contador; i++) {

            System.out.println(numeros[i]);
        }

        sc.close();
    }
}