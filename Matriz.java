public class Matriz {
    public static void main(String[] args) {
        int[][] identidad = new int[4][4];

        for (int i = 0; i < 4; i++) {
            identidad[i][i] = 1;
        }

        System.out.println("Matriz identidad 4x4:");
        for (int[] fila : identidad) {
            for (int elemento : fila) {
                System.out.print(elemento + " ");
            }
            System.out.println();
        }
    }
}
