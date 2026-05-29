import java.util.Scanner;

public class Ejercicio10 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Matriz de 5x5
        int[][] matriz = new int[5][5];

        // Cargar datos en la matriz
        for (int fila = 0; fila < 5; fila++) {

            for (int columna = 0; columna < 5; columna++) {

                System.out.print("Ingrese un numero en [" + fila + "][" + columna + "]: ");
                matriz[fila][columna] = sc.nextInt();
            }
        }

        // Mostrar matriz
        System.out.println("\nMatriz:");

        for (int fila = 0; fila < 5; fila++) {

            for (int columna = 0; columna < 5; columna++) {

                System.out.print(matriz[fila][columna] + "\t");
            }

            System.out.println();
        }

        // Suma de filas
        System.out.println("\nSuma de cada fila:");

        for (int fila = 0; fila < 5; fila++) {

            int sumaFila = 0;

            for (int columna = 0; columna < 5; columna++) {

                sumaFila += matriz[fila][columna];
            }

            System.out.println("Fila " + fila + ": " + sumaFila);
        }

        // Suma de columnas
        System.out.println("\nSuma de cada columna:");

        for (int columna = 0; columna < 5; columna++) {

            int sumaColumna = 0;

            for (int fila = 0; fila < 5; fila++) {

                sumaColumna += matriz[fila][columna];
            }

            System.out.println("Columna " + columna + ": " + sumaColumna);
        }

        sc.close();
    }
}