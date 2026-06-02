import java.util.Scanner;

public class Ejercicio10 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese la cantidad de vehículos: ");
        int n = sc.nextInt();

        double[] pagos = new double[n];

        int pagos2000a20000 = 0;
        int pagosMayor20000 = 0;
        double totalRecaudado = 0;

        for (int i = 0; i < n; i++) {
            System.out.print("Ingrese el pago del vehículo " + (i + 1) + ": $");
            pagos[i] = sc.nextDouble();

            if (pagos[i] >= 2000 && pagos[i] <= 20000) {
                pagos2000a20000++;
            } else if (pagos[i] > 20000) {
                pagosMayor20000++;
            }

            totalRecaudado += pagos[i];
        }

        System.out.println("\nVehículos que pagaron entre $2.000 y $20.000: " + pagos2000a20000);
        System.out.println("Vehículos que pagaron más de $20.000: " + pagosMayor20000);
        System.out.println("Total recaudado por el parqueadero: $" + totalRecaudado);

        sc.close();
    }
}