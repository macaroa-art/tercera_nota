import java.util.Scanner;
public class ComparacionNumeros {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el primer número: ");
        int num1 = sc.nextInt();
        System.out.print("Ingrese el segundo número: ");
        int num2 = sc.nextInt();
        System.out.print("Ingrese el tercer número: ");
        int num3 = sc.nextInt();
        boolean resultado = (num1 > num2) && (num1 < num3);
        System.out.println("¿El primero es mayor que el segundo y menor que el tercero? " + resultado);
        sc.close();
    }
}