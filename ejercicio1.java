import java.util.Scanner;
public class ejercicio1 {
    public class EvaluacionEmpleado {
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el nombre del empleado: ");
        String nombre = sc.nextLine();
        System.out.print("Ingrese el documento o identificación del empleado: ");
        String documento = sc.nextLine();
        System.out.print("Ingrese el puntaje de desempeño (0-100): ");
        if (!sc.hasNextDouble()) {
            System.out.println("\nError: Debe ingresar un número válido para el puntaje.");
            sc.close();
            return;
        }
        double puntaje = sc.nextDouble();
        if (puntaje < 0 || puntaje > 100) {
            System.out.println("\nError: El puntaje ingresado es inválido. Debe estar entre 0 y 100.");
        } else {
            String clasificacion;
            if (puntaje >= 0 && puntaje <= 59) {
                clasificacion = "Desempeño insuficiente";
            } else if (puntaje >= 60 && puntaje <= 74) {
                clasificacion = "Desempeño aceptable";
            } else if (puntaje >= 75 && puntaje <= 89) {
                clasificacion = "Buen desempeño";
            } else { 
                clasificacion = "Desempeño sobresaliente";
            }
            System.out.println("\n--- Evaluación del Empleado ---");
            System.out.println("Nombre del empleado: " + nombre);
            System.out.println("Documento: " + documento);
            System.out.println("Puntaje obtenido: " + puntaje);
            System.out.println("Clasificación: " + clasificacion);
            System.out.println("--------------------------------");
        }
        sc.close();
    }
    }