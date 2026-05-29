import java.util.Scanner;

public class Ejercicio9 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Arreglos
        double[] minima = new double[5];
        double[] maxima = new double[5];

        // Ingresar temperaturas
        for (int i = 0; i < 5; i++) {

            System.out.println("Dia " + (i + 1));

            System.out.print("Temperatura minima: ");
            minima[i] = sc.nextDouble();

            System.out.print("Temperatura maxima: ");
            maxima[i] = sc.nextDouble();
        }

        // Temperatura media de cada día
        System.out.println("\nTemperatura media de cada dia:");

        for (int i = 0; i < 5; i++) {

            double media = (minima[i] + maxima[i]) / 2;

            System.out.println("Dia " + (i + 1) + ": " + media);
        }

        // Buscar menor temperatura
        double menor = minima[0];

        for (int i = 1; i < 5; i++) {

            if (minima[i] < menor) {

                menor = minima[i];
            }
        }

        // Mostrar días con menor temperatura
        System.out.println("\nDias con menor temperatura:");

        for (int i = 0; i < 5; i++) {

            if (minima[i] == menor) {

                System.out.println("Dia " + (i + 1) + " con " + minima[i] + " grados");
            }
        }

        // Buscar temperatura máxima específica
        System.out.print("\nIngrese una temperatura maxima para buscar: ");
        double buscar = sc.nextDouble();

        boolean encontrado = false;

        System.out.println("\nDias con esa temperatura maxima:");

        for (int i = 0; i < 5; i++) {

            if (maxima[i] == buscar) {

                System.out.println("Dia " + (i + 1));
                encontrado = true;
            }
        }

        // Si no existe
        if (!encontrado) {

            System.out.println("No existe ningun dia con esa temperatura maxima.");
        }

        sc.close();
    }
}