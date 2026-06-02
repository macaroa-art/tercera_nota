import java.util.Scanner;

public class Ejercicio9 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese la cantidad de vehículos: ");
        int n = sc.nextInt();

        int[] kilometros = new int[n];

        int vehiculos10a300 = 0;
        int vehiculosMayor300 = 0;
        int totalKilometros = 0;

        for (int i = 0; i < n; i++) {
            System.out.print("Ingrese los kilómetros recorridos por el vehículo " + (i + 1) + ": ");
            kilometros[i] = sc.nextInt();

            if (kilometros[i] >= 10 && kilometros[i] <= 300) {
                vehiculos10a300++;
            } else if (kilometros[i] > 300) {
                vehiculosMayor300++;
            }

            totalKilometros += kilometros[i];
        }

        System.out.println("\nVehículos que recorrieron entre 10 km y 300 km: " + vehiculos10a300);
        System.out.println("Vehículos que recorrieron más de 300 km: " + vehiculosMayor300);
        System.out.println("Total de kilómetros recorridos por la flota: " + totalKilometros + " km");

        sc.close();
    }
}