import java.util.Scanner;
public class Ejercicio8 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese la cantidad de clientes: ");
        int n = sc.nextInt();

        double[] gastos = new double[n];

        int clientes20a100 = 0;
        int clientesMayor100 = 0;
        double totalDinero = 0;

        for (int i = 0; i < n; i++) {
            System.out.print("Ingrese el gasto del cliente " + (i + 1) + ": $");
            gastos[i] = sc.nextDouble();

            if (gastos[i] >= 20000 && gastos[i] <= 100000) {
                clientes20a100++;
            } else if (gastos[i] > 100000) {
                clientesMayor100++;
            }

            totalDinero += gastos[i];
        }

        System.out.println("\nClientes que gastaron entre $20.000 y $100.000: " + clientes20a100);
        System.out.println("Clientes que gastaron más de $100.000: " + clientesMayor100);
        System.out.println("Total de dinero recibido: $" + totalDinero);

        sc.close();
    }
}