import java.util.Scanner;
public class CuentaBancaria {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Dinero inicial: ");
        int dinero = sc.nextInt();
        System.out.print("Retiro semanal: ");
        int retiro = sc.nextInt();
        for (int i = 1; i <= 4; i++) {
            dinero -= retiro;
        }
        System.out.println("Dinero restante: " + dinero);
        sc.close();
    }
}