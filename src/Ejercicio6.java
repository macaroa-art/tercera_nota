import java.util.Scanner;

public class Ejercicio6 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese la cantidad de paquetes: ");
        int n = sc.nextInt();

        double[] pesos = new double[n];

        int paquetes1a20 = 0;
        int paquetesMayor20 = 0;
        double pesoTotal = 0;

        for (int i = 0; i < n; i++) {
            System.out.print("Ingrese el peso del paquete " + (i + 1) + " (kg): ");
            pesos[i] = sc.nextDouble();

            if (pesos[i] >= 1 && pesos[i] <= 20) {
                paquetes1a20++;
            } else if (pesos[i] > 20) {
                paquetesMayor20++;
            }

            pesoTotal += pesos[i];
        }

        System.out.println("\nPaquetes con peso entre 1 kg y 20 kg: " + paquetes1a20);
        System.out.println("Paquetes con peso mayor a 20 kg: " + paquetesMayor20);
        System.out.println("Peso total transportado: " + pesoTotal + " kg");

        sc.close();
    }
}