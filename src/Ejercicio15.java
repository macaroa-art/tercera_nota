import java.util.Scanner;

public class Ejercicio15 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Arreglos
        String[][] equipos = new String[15][2];
        int[][] resultados = new int[15][2];

        // Ingresar datos
        for (int i = 0; i < 15; i++) {

            System.out.println("\nPartido " + (i + 1));

            // Equipos
            System.out.print("Ingrese nombre del equipo 1: ");
            equipos[i][0] = sc.nextLine();

            System.out.print("Ingrese nombre del equipo 2: ");
            equipos[i][1] = sc.nextLine();

            // Resultados
            System.out.print("Goles de " + equipos[i][0] + ": ");
            resultados[i][0] = sc.nextInt();

            System.out.print("Goles de " + equipos[i][1] + ": ");
            resultados[i][1] = sc.nextInt();

            sc.nextLine();
        }

        // Mostrar resultados
        System.out.println("\nRESULTADOS DE LA QUINIELA\n");

        for (int i = 0; i < 15; i++) {

            System.out.println(
                    equipos[i][0] + " " + resultados[i][0]
                    + " - "
                    + resultados[i][1] + " " + equipos[i][1]
            );
        }

        sc.close();
    }
}