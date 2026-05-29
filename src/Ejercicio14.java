import java.util.Scanner;

public class Ejercicio14 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Arreglos
        double[] precios = new double[5];
        int[][] cantidades = new int[5][4];

        double[] recaudacionSucursal = new double[4];

        // Ingresar precios de artículos
        for (int i = 0; i < 5; i++) {

            System.out.print("Ingrese el precio del articulo " + (i + 1) + ": ");
            precios[i] = sc.nextDouble();
        }

        // Ingresar cantidades vendidas
        for (int i = 0; i < 5; i++) {

            for (int j = 0; j < 4; j++) {

                System.out.print("Cantidad vendida del articulo " + (i + 1)
                        + " en sucursal " + (j + 1) + ": ");

                cantidades[i][j] = sc.nextInt();
            }
        }

        // Cantidades totales de cada artículo
        System.out.println("\nCantidades totales de cada articulo:");

        for (int i = 0; i < 5; i++) {

            int totalArticulo = 0;

            for (int j = 0; j < 4; j++) {

                totalArticulo += cantidades[i][j];
            }

            System.out.println("Articulo " + (i + 1) + ": " + totalArticulo);
        }

        // Cantidad de artículos en sucursal 2
        int totalSucursal2 = 0;

        for (int i = 0; i < 5; i++) {

            totalSucursal2 += cantidades[i][1];
        }

        System.out.println("\nCantidad total en sucursal 2: " + totalSucursal2);

        // Cantidad del artículo 3 en sucursal 1
        System.out.println("Cantidad del articulo 3 en sucursal 1: "
                + cantidades[2][0]);

        // Recaudación total de cada sucursal
        System.out.println("\nRecaudacion por sucursal:");

        for (int j = 0; j < 4; j++) {

            for (int i = 0; i < 5; i++) {

                recaudacionSucursal[j] += precios[i] * cantidades[i][j];
            }

            System.out.println("Sucursal " + (j + 1) + ": "
                    + recaudacionSucursal[j]);
        }

        // Recaudación total de la empresa
        double totalEmpresa = 0;

        for (int j = 0; j < 4; j++) {

            totalEmpresa += recaudacionSucursal[j];
        }

        System.out.println("\nRecaudacion total de la empresa: " + totalEmpresa);

        // Sucursal de mayor recaudación
        double mayor = recaudacionSucursal[0];
        int sucursalMayor = 1;

        for (int j = 1; j < 4; j++) {

            if (recaudacionSucursal[j] > mayor) {

                mayor = recaudacionSucursal[j];
                sucursalMayor = j + 1;
            }
        }

        System.out.println("Sucursal con mayor recaudacion: Sucursal "
                + sucursalMayor);

        sc.close();
    }
}