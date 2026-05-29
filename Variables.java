import java.util.Scanner;
public class Variables {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese su edad: ");
        int edad = sc.nextInt();
        System.out.print("Ingrese su altura: ");
        double altura = sc.nextDouble();
        System.out.print("Ingrese la inicial de su nombre: ");
        char inicial = sc.next().charAt(0);
        boolean esMayor = edad >= 18;
        System.out.println("Edad: " + edad);
        System.out.println("Altura: " + altura);
        System.out.println("Inicial: " + inicial);
        System.out.println("¿Es mayor de edad?: " + esMayor);
        sc.close();
    }
}