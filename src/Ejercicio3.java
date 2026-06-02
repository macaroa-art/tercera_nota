import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese la cantidad de vendedores: ");
        int n = sc.nextInt();

        double[] ventas = new double[n];

        int ventas50a500 = 0;
        int ventasMayores500 = 0;
        double totalVendido = 0;

        for (int i = 0; i < n; i++) {
            System.out.print("Ingrese la venta del vendedor " + (i + 1) + ": $");
            ventas[i] = sc.nextDouble();

            if (ventas[i] >= 50 && ventas[i] <= 500) {
                ventas50a500++;
            } else if (ventas[i] > 500) {
                ventasMayores500++;
            }

            totalVendido += ventas[i];
        }

        System.out.println("\nVentas entre $50 y $500: " + ventas50a500);
        System.out.println("Ventas mayores a $500: " + ventasMayores500);
        System.out.println("Total vendido por la tienda: $" + totalVendido);

        sc.close();
    }
}