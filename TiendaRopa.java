import java.util.Scanner;
public class TiendaRopa {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Precio camiseta: ");
        double camiseta = sc.nextDouble();
        System.out.print("Precio pantalón: ");
        double pantalon = sc.nextDouble();
        camiseta = camiseta * 0.85;
        pantalon = pantalon * 0.85;
        double total = camiseta + pantalon;
        System.out.println("Total con 15% descuento: " + total);
        double camiseta2 = camiseta * 0.95;
        double total2 = camiseta2 + pantalon;
        System.out.println("Total con descuento adicional: " + total2);
        sc.close();
    }
}