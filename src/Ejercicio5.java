import java.util.Scanner;

public class Ejercicio5 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese la cantidad de apartamentos: ");
        int n = sc.nextInt();

        int[] consumos = new int[n];

        int consumo1a50 = 0;
        int consumoMayor50 = 0;
        int consumoTotal = 0;

        for (int i = 0; i < n; i++) {
            System.out.print("Ingrese el consumo del apartamento " + (i + 1) + " (m³): ");
            consumos[i] = sc.nextInt();

            if (consumos[i] >= 1 && consumos[i] <= 50) {
                consumo1a50++;
            } else if (consumos[i] > 50) {
                consumoMayor50++;
            }

            consumoTotal += consumos[i];
        }

        System.out.println("\nApartamentos con consumo entre 1 y 50 m³: " + consumo1a50);
        System.out.println("Apartamentos con consumo mayor a 50 m³: " + consumoMayor50);
        System.out.println("Consumo total de agua: " + consumoTotal + " m³");

        sc.close();
    }
}