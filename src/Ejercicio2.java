import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese la cantidad de personas: ");
        int n = sc.nextInt();

        int[] edades = new int[n];

        int entre18y30 = 0;
        int mayores30 = 0;
        int sumaEdades = 0;

        for (int i = 0; i < n; i++) {
            System.out.print("Ingrese la edad de la persona " + (i + 1) + ": ");
            edades[i] = sc.nextInt();

            if (edades[i] >= 18 && edades[i] <= 30) {
                entre18y30++;
            } else if (edades[i] > 30) {
                mayores30++;
            }

            sumaEdades += edades[i];
        }

        System.out.println("\nPersonas entre 18 y 30 años: " + entre18y30);
        System.out.println("Personas mayores de 30 años: " + mayores30);
        System.out.println("Suma total de las edades: " + sumaEdades);

        sc.close();
    }
}