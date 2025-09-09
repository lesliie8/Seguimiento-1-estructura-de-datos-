public class Lista_circu {
    static class Nodo {
        String nombre;
        Nodo siguiente;
        Nodo(String n) { this.nombre = n; }
    }

    static class ListaCircular {
        Nodo cola;

        void agregar(String nombre) {
            Nodo n = new Nodo(nombre);
            if (cola == null) {
                cola = n;
                cola.siguiente = cola;
            } else {
                n.siguiente = cola.siguiente;
                cola.siguiente = n;
                cola = n;
            }
        }

        String recorrerDosVueltas() {
            if (cola == null) return "[]";
            StringBuilder sb = new StringBuilder();
            Nodo p = cola.siguiente;
            int count = 0;
            int total = tamaño() * 2;
            while (count < total) {
                sb.append(p.nombre);
                count++;
                if (count < total) sb.append(" -> ");
                p = p.siguiente;
            }
            return sb.toString();
        }

        int tamaño() {
            if (cola == null) return 0;
            int c = 1;
            for (Nodo p = cola.siguiente; p != cola; p = p.siguiente) c++;
            return c;
        }
    }

    public static void main(String[] args) {
        ListaCircular lc = new ListaCircular();
        lc.agregar("Ana"); lc.agregar("Luis"); lc.agregar("Maya"); lc.agregar("Leo");
        System.out.println(lc.recorrerDosVueltas());
    }

    public static void demo() {
        ListaCircular lc = new ListaCircular();
        lc.agregar("Carlos"); lc.agregar("Diana"); lc.agregar("Esteban"); lc.agregar("Fernanda");
        System.out.println(lc.recorrerDosVueltas());
    }
}
