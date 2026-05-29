import java.util.Scanner;

public class Ejercicio2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Arreglos
        String[] arregloOriginal = new String[5];
        String[] arregloInverso = new String[5];

        // Llenar arreglo original
        for (int i = 0; i < arregloOriginal.length; i++) {

            System.out.print("Ingrese una palabra: ");
            arregloOriginal[i] = sc.nextLine();
        }

        // Copiar en orden inverso
        int j = 0;

        for (int i = arregloOriginal.length - 1; i >= 0; i--) {

            arregloInverso[j] = arregloOriginal[i];
            j++;
        }

        // Mostrar arreglo inverso
        System.out.println("\nArreglo en orden inverso:");

        for (int i = 0; i < arregloInverso.length; i++) {

            System.out.println(arregloInverso[i]);
        }

        sc.close();
    }
}