import java.util.Scanner;

public class Ejercicio13 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Cantidad de conductores
        int cantidad = 3;

        // Arreglos
        String[] nombre = new String[cantidad];
        int[][] kms = new int[cantidad][7];
        int[] total_kms = new int[cantidad];

        // Ingresar datos
        for (int i = 0; i < cantidad; i++) {

            System.out.print("Ingrese el nombre del conductor: ");
            nombre[i] = sc.nextLine();

            // Kilómetros de los 7 días
            for (int j = 0; j < 7; j++) {

                System.out.print("Kilometros del dia " + (j + 1) + ": ");
                kms[i][j] = sc.nextInt();

                // Sumar kilómetros
                total_kms[i] += kms[i][j];
            }

            sc.nextLine();
            System.out.println();
        }

        // Mostrar resultados
        System.out.println("\nTotal de kilometros por conductor:\n");

        for (int i = 0; i < cantidad; i++) {

            System.out.println(nombre[i] + ": " + total_kms[i] + " km");
        }

        sc.close();
    }
}