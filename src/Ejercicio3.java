import java.util.Scanner;

public class Ejercicio3 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Arreglo para guardar las notas
        double[] notas = new double[5];

        double suma = 0;
        double mayor;
        double menor;

        // Leer notas
        for (int i = 0; i < notas.length; i++) {

            System.out.print("Ingrese la nota " + (i + 1) + ": ");
            notas[i] = sc.nextDouble();
        }

        // Inicializar mayor y menor
        mayor = notas[0];
        menor = notas[0];

        // Recorrer arreglo
        for (int i = 0; i < notas.length; i++) {

            suma = suma + notas[i];

            if (notas[i] > mayor) {
                mayor = notas[i];
            }

            if (notas[i] < menor) {
                menor = notas[i];
            }
        }

        // Calcular promedio
        double promedio = suma / notas.length;

        // Mostrar notas
        System.out.println("\nNotas ingresadas:");

        for (int i = 0; i < notas.length; i++) {

            System.out.println("Nota " + (i + 1) + ": " + notas[i]);
        }

        // Mostrar resultados
        System.out.println("\nNota media: " + promedio);
        System.out.println("Nota mas alta: " + mayor);
        System.out.println("Nota mas baja: " + menor);

        sc.close();
    }
}