import java.util.*;

public class Agenda {
    static class Contacto {
        String nombre, telefono, correo;
        Contacto(String n, String t, String c) { nombre=n; telefono=t; correo=c; }
        public String toString() { return nombre + " (" + telefono + ", " + correo + ")"; }
    }

    static class Nodo {
        Contacto dato;
        Nodo ante, sigue;
        Nodo(Contacto c){ dato=c; }
    }

    static class AgendaDoble {
        Nodo cabeza, cola;

        void agregar(Contacto c) {
            Nodo n = new Nodo(c);
            if (cola == null) cabeza = cola = n;
            else { cola.sigue = n; n.ante = cola; cola = n; }
        }

        Contacto buscar(String nombre) {
            for (Nodo desparche = cabeza; desparche != null; desparche = desparche.sigue)
                if (desparche.dato.nombre.equalsIgnoreCase(nombre)) return desparche.dato;
            return null;
        }

        boolean eliminar(String nombre) {
            for (Nodo desparche = cabeza; desparche != null; desparche = desparche.sigue) {
                if (desparche.dato.nombre.equalsIgnoreCase(nombre)) {
                    if (desparche.ante != null) desparche.ante.sigue = desparche.sigue; else cabeza = desparche.sigue;
                    if (desparche.sigue != null) desparche.sigue.ante = desparche.ante; else cola = desparche.ante;
                    return true;
                }
            }
            return false;
        }

        String mostrarTodos() {
            List<String> lista = new ArrayList<>();
            for (Nodo desparche = cabeza; desparche != null; desparche = desparche.sigue) lista.add(desparche.dato.toString());
            return lista.toString();
        }
    }

    public static void main(String[] args) {
        AgendaDoble ag = new AgendaDoble();
        ag.agregar(new Contacto("Martin Elias","321","meestrelle01@gmail.com"));
        ag.agregar(new Contacto("Diomedes","322","Periquitocontento@gmail.com"));
        System.out.println(ag.mostrarTodos());
        System.out.println("Buscar Martin Elias -> " + ag.buscar("Martin Elias "));
        System.out.println("Eliminar Diomedes  -> " + ag.eliminar("Diomedes"));
        System.out.println(ag.mostrarTodos());
    }

    public static void demo() {
        AgendaDoble ag = new AgendaDoble();
        ag.agregar(new Contacto("jaira","55555","jairaenrique@unidex.edu"));
        ag.agregar(new Contacto("Jose Luis","301304","jtigoune@unidex.edu"));
        ag.agregar(new Contacto("Sara Isabel","018000","selameadomicilio@unidex.edu"));
        System.out.println("Agenda: " + ag.mostrarTodos());
        System.out.println("Buscar 'Sara': " + ag.buscar("Sara"));
        System.out.println("Eliminar 'Jose': " + ag.eliminar("Jose Luis"));
        System.out.println("Agenda: " + ag.mostrarTodos());
    }
}
