import java.util.*;

public class inventario{
    static class Producto {
        String codigo, nombre;
        int cantidad;
        Producto(String cosa1, String num, int cant){ codigo=cosa1; nombre=num; cantidad=cant; }
        public String toString(){ return codigo + ":" + nombre + " x" + cantidad; }
    }

    static class Nodo {
        Producto dato;
        Nodo sig;
        Nodo(Producto variedad){ dato=variedad; }
    }

    static class Inventario {
        Nodo cabeza;

        void agregar(Producto variedad) {
            Nodo n = new Nodo(variedad);
            n.sig = cabeza;
            cabeza = n;
        }

        Producto buscar(String codigo) {
            for (Nodo variedad = cabeza; variedad != null; variedad = variedad.sig)
                if (variedad.dato.codigo.equalsIgnoreCase(codigo)) return variedad.dato;
            return null;
        }

        boolean incrementar(String codigo, int delta) {
            Producto pr = buscar(codigo);
            if (pr == null) return false;
            pr.cantidad += delta;
            return true;
        }

        String mostrar() {
            List<String> l = new ArrayList<>();
            for (Nodo variedad = cabeza; variedad != null; variedad = variedad.sig) l.add(variedad.dato.toString());
            return l.toString();
        }
        
    }

    public static void main(String[] args) {
        Inventario inv = new Inventario();
        inv.agregar(new Producto("P1","Silla",1));
        inv.agregar(new Producto("P2","Televisor",2));
        System.out.println(inv.mostrar());
        System.out.println("Incrementar P1 en 2 -> " + inv.incrementar("P1",2));
        System.out.println(inv.mostrar());
    }
}
