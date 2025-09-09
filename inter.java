public class inter {
    static class NodoD {
        int valor;
        NodoD ante, sigue;
        NodoD(int v) { this.valor = v; }
    }

    static class ListaDoble {
        NodoD cabeza, cola;

        void insertarAlFinal(int v) {
            NodoD n = new NodoD(v);
            if (cola == null) {
                cabeza = cola = n;
            } else {
                cola.sigue = n;
                n.ante = cola;
                cola = n;
            }
        }

        String recorrerInicioAFin() {
            StringBuilder sb = new StringBuilder("[");
            for (NodoD p = cabeza; p != null; p = p.sigue) {
                sb.append(p.valor);
                if (p.sigue != null) sb.append(", ");
            }
            return sb.append("]").toString();
        }
    }

    public static void main(String[] args) {
        ListaDoble ld = new ListaDoble();
        ld.insertarAlFinal(14); ld.insertarAlFinal(5); ld.insertarAlFinal(7);
        System.out.println(ld.recorrerInicioAFin());
    }

    public static void demo() {
        ListaDoble ld = new ListaDoble();
        ld.insertarAlFinal(5); ld.insertarAlFinal(8); ld.insertarAlFinal(14);
        System.out.println(ld.recorrerInicioAFin());
    }
}
