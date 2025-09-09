public class Matriz_trans {
    public static void main(String[] args) {
        int[][] matriz = {{1, 2}, {3, 4}, {5, 6}};
        int[][] transpuesta = new int[2][3];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 2; j++) {
                transpuesta[j][i] = matriz[i][j];
            }
        }

        System.out.println("Matriz 3x2:");
        for (int[] fila : matriz) {
            for (int elem : fila) {
                System.out.print(elem + " ");
            }
            System.out.println();
        }

        System.out.println("Matriz transpuesta 2x3:");
        for (int[] fila : transpuesta) {
            for (int elem : fila) {
                System.out.print(elem + " ");
            }
            System.out.println();
        }
    }
}
