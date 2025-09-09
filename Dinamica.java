import java.util.*;

public class Dinamica {
    static class Nodo {
        int valor;
        Nodo sigue;
        Nodo(int v){ valor=v; }
    }

    static class ListaSimple {
        Nodo cabeza;
        void agregarAlFinal(int v){
            Nodo n = new Nodo(v);
            if (cabeza == null){ cabeza = n; return; }
            Nodo p = cabeza;
            while(p.sigue != null) p = p.sigue;
            p.sigue = n;
        }
        String mostrar(){
            StringBuilder sb = new StringBuilder("[");
            for(Nodo p=cabeza; p!=null; p=p.sigue){
                sb.append(p.valor);
                if (p.sigue!=null) sb.append(", ");
            }
            return sb.append("]").toString();
        }
    }

    public static ListaSimple diagonalPrincipal(int[][] m){
        if (m.length != m[0].length) throw new IllegalArgumentException("la Matriz debe ser cuadrada");
        ListaSimple ls = new ListaSimple();
        for (int i = 0; i < m.length; i++) ls.agregarAlFinal(m[i][i]);
        return ls;
    }

    public static void imprimir(int[][] m){
        for (int[] fila: m) System.out.println(Arrays.toString(fila));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = 3; 
        int[][] m = new int[n][n];

        System.out.println("Ingrese los valores de la matriz 3x3:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print("m[" + i + "][" + j + "] = ");
                m[i][j] = sc.nextInt();
            }
        }

        System.out.println("Matriz ingresada:");
        imprimir(m);
        System.out.println("Diagonal -> " + diagonalPrincipal(m).mostrar());
    }
}
