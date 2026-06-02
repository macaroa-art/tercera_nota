import java.util.Scanner;

public class Ejercicio7 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese la cantidad de operarios: ");
        int n = sc.nextInt();

        int[] produccion = new int[n];

        int operarios10a100 = 0;
        int operariosMayor100 = 0;
        int produccionTotal = 0;

        for (int i = 0; i < n; i++) {
            System.out.print("Ingrese la producción del operario " + (i + 1) + ": ");
            produccion[i] = sc.nextInt();

            if (produccion[i] >= 10 && produccion[i] <= 100) {
                operarios10a100++;
            } else if (produccion[i] > 100) {
                operariosMayor100++;
            }

            produccionTotal += produccion[i];
        }

        System.out.println("\nOperarios que produjeron entre 10 y 100 unidades: " + operarios10a100);
        System.out.println("Operarios que produjeron más de 100 unidades: " + operariosMayor100);
        System.out.println("Producción total de la fábrica: " + produccionTotal + " unidades");

        sc.close();
    }
}