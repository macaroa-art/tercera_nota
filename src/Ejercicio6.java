import java.util.Scanner;

public class Ejercicio6 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Arreglos
        String[] meses = {
                "Enero", "Febrero", "Marzo", "Abril",
                "Mayo", "Junio", "Julio", "Agosto",
                "Septiembre", "Octubre", "Noviembre", "Diciembre"
        };

        int[] dias = {
                31, 28, 31, 30,
                31, 30, 31, 31,
                30, 31, 30, 31
        };

        // Pedir número del mes
        System.out.print("Ingrese un numero de mes (1-12): ");
        int numeroMes = sc.nextInt();

        // Validar
        if (numeroMes >= 1 && numeroMes <= 12) {

            System.out.println("\nMes: " + meses[numeroMes - 1]);
            System.out.println("Dias: " + dias[numeroMes - 1]);

        } else {

            System.out.println("Numero de mes invalido.");
        }

        sc.close();
    }
}