import java.util.Scanner;
    class controlCalificaciones {
     public static void main(final String[] args) {
        final Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese la cantidad de estudiantes: ");
        final int numEstudiantes = sc.nextInt();
        final double[] notas = new double[numEstudiantes];
        for (int i = 0; i < numEstudiantes; i++) {
            double nota;
            do {
                System.out.print("Ingrese la nota del estudiante " + (i + 1) + ": ");
                nota = sc.nextDouble();
                if (nota < 0 || nota > 5) {
                    System.out.println("Nota inválida. Debe estar entre 0 y 5.");
                }
            } while (nota < 0 || nota > 5);
            notas[i] = nota;
        }
        double notaMasAlta = notas[0];
        double notaMasBaja = notas[0];
        double sumaNotas = 0;
        int aprobados = 0;
        int reprobados = 0;
        for (int i = 0; i < notas.length; i++) {
            final double nota = notas[i];
            if (nota > notaMasAlta) {
                notaMasAlta = nota;
            }
            if (nota < notaMasBaja) {
                notaMasBaja = nota;
            }
            sumaNotas += nota;
            if (nota >= 3.0) {
                aprobados++;
            } else {
                reprobados++;
            }
        }
        final double promedio = sumaNotas / numEstudiantes;
        System.out.println("\nNotas del grupo:");
        for (int i = 0; i < notas.length; i++) {
            System.out.println("Estudiante " + (i + 1) + ": " + notas[i]);
        }
        System.out.println("\n--- Resumen General ---");
        System.out.println("Nota más alta: " + notaMasAlta);
        System.out.println("Nota más baja: " + notaMasBaja);
        System.out.println(promedio);
        System.out.println("Cantidad de estudiantes aprobados: " + aprobados);
        System.out.println("Cantidad de estudiantes reprobados: " + reprobados);
        sc.close();
    }
}