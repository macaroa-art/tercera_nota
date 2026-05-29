import java.util.Scanner;
public class MenuInteractivo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("MENÚ:");
        System.out.println("1. Sumar");
        System.out.println("2. Restar");
        System.out.println("3. Multiplicar");
        System.out.println("4. Dividir");
        System.out.print("Elige una opción: ");
        int opcion = sc.nextInt();
        System.out.print("Número 1: ");
        double a = sc.nextDouble();
        System.out.print("Número 2: ");
        double b = sc.nextDouble();
        switch(opcion) {
            case 1:
                System.out.println("Resultado: " + (a + b));
                break;
            case 2:
                System.out.println("Resultado: " + (a - b));
                break;
            case 3:
                System.out.println("Resultado: " + (a * b));
                break;
            case 4:
                if(b != 0) {
                    System.out.println("Resultado: " + (a / b));
                } else {
                    System.out.println("No se puede dividir entre 0");
                }
                break;
            default:
                System.out.println("Opción inválida");
        }
        sc.close();
    }
}