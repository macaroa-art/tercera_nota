import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese la cantidad de empleados: ");
        int n = sc.nextInt();

        double[] sueldos = new double[n];

        int entre100y300 = 0;
        int masDe300 = 0;
        double totalSueldos = 0;

        for (int i = 0; i < n; i++) {
            System.out.print("Ingrese el sueldo del empleado " + (i + 1) + ": ");
            sueldos[i] = sc.nextDouble();

            if (sueldos[i] >= 100 && sueldos[i] <= 300) {
                entre100y300++;
            } else if (sueldos[i] > 300) {
                masDe300++;
            }

            totalSueldos += sueldos[i];
        }

        System.out.println("\nEmpleados que cobran entre $100 y $300: " + entre100y300);
        System.out.println("Empleados que cobran más de $300: " + masDe300);
        System.out.println("Importe total en sueldos: $" + totalSueldos);

        sc.close();
    }
}