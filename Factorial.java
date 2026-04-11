 import java.util.Scanner;
public class Factorial {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese un número: ");
        int num = sc.nextInt();
        int i = 1;
        long factorial = 1;
        while(i <= num) {
            factorial *= i;
            i++;
        }
        System.out.println("El factorial es: " + factorial);
        sc.close();
    }
}
