import java.util.Scanner;

public class Ejercicio8 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Arreglos
        String[] nombres = new String[100];
        int[] edades = new int[100];

        int contador = 0;

        // Ingresar datos
        while (contador < nombres.length) {

            System.out.print("Ingrese el nombre del alumno (* para salir): ");
            nombres[contador] = sc.nextLine();

            // Terminar si escribe *
            if (nombres[contador].equals("*")) {
                break;
            }

            System.out.print("Ingrese la edad: ");
            edades[contador] = sc.nextInt();
            sc.nextLine();

            contador++;
        }

        // Mostrar mayores de edad
        System.out.println("\nAlumnos mayores de edad:");

        for (int i = 0; i < contador; i++) {

            if (edades[i] >= 18) {

                System.out.println(nombres[i] + " - " + edades[i] + " años");
            }
        }

        // Buscar mayor edad
        int mayorEdad = edades[0];

        for (int i = 1; i < contador; i++) {

            if (edades[i] > mayorEdad) {

                mayorEdad = edades[i];
            }
        }

        // Mostrar alumnos con mayor edad
        System.out.println("\nAlumnos con mayor edad:");

        for (int i = 0; i < contador; i++) {

            if (edades[i] == mayorEdad) {

                System.out.println(nombres[i] + " - " + edades[i] + " años");
            }
        }

        sc.close();
    }
}