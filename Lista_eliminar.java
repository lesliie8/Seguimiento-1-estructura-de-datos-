class Nodo {
    int dato;
    Nodo siguiente;
    Nodo(int d) { dato = d; }
}

class ListaSimple {
    Nodo cabeza;

    public void insertar(int valor) {
        Nodo nuevo = new Nodo(valor);
        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            Nodo temp = cabeza;
            while (temp.siguiente != null) {
                temp = temp.siguiente;
            }
            temp.siguiente = nuevo;
        }
    }

    public void eliminar(int valor) {
        if (cabeza == null) return;
        if (cabeza.dato == valor) {
            cabeza = cabeza.siguiente;
            return;
        }
        Nodo temp = cabeza;
        while (temp.siguiente != null && temp.siguiente.dato != valor) {
            temp = temp.siguiente;
        }
        if (temp.siguiente != null) {
            temp.siguiente = temp.siguiente.siguiente;
        }
    }

    public void mostrar() {
        Nodo temp = cabeza;
        while (temp != null) {
            System.out.print(temp.dato + " -> ");
            temp = temp.siguiente;
        }
        System.out.println("null");
    }
}

public class Lista_eliminar {
    public static void main(String[] args) {
        ListaSimple lista = new ListaSimple();
        lista.insertar(60);
        lista.insertar(30);
        lista.insertar(80);
        lista.insertar(10);

        System.out.println("Lista original:");
        lista.mostrar();

        lista.eliminar(30);
        System.out.println("Lista después de eliminar 20:");
        lista.mostrar();
    }
}
