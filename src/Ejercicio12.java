public class Ejercicio12 {

    public static void main(String[] args) {

        // Matriz de 5x15
        int[][] marco = new int[5][15];

        // Llenar la matriz
        for (int fila = 0; fila < 5; fila++) {

            for (int columna = 0; columna < 15; columna++) {

                // Bordes de la matriz
                if (fila == 0 || fila == 4 || columna == 0 || columna == 14) {

                    marco[fila][columna] = 1;

                } else {

                    marco[fila][columna] = 0;
                }
            }
        }

        // Mostrar matriz
        System.out.println("Matriz marco:\n");

        for (int fila = 0; fila < 5; fila++) {

            for (int columna = 0; columna < 15; columna++) {

                System.out.print(marco[fila][columna]);
            }

            System.out.println();
        }
    }
}