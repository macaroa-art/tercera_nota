public class Ejercicio11 {

    public static void main(String[] args) {

        // Matriz de 5x5
        int[][] diagonal = new int[5][5];

        // Cargar la matriz
        for (int fila = 0; fila < 5; fila++) {

            for (int columna = 0; columna < 5; columna++) {

                // Diagonal principal
                if (fila == columna) {

                    diagonal[fila][columna] = 1;

                } else {

                    diagonal[fila][columna] = 0;
                }
            }
        }

        // Mostrar matriz
        System.out.println("Matriz diagonal:\n");

        for (int fila = 0; fila < 5; fila++) {

            for (int columna = 0; columna < 5; columna++) {

                System.out.print(diagonal[fila][columna] + " ");
            }

            System.out.println();
        }
    }
}