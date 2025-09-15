import java.util.Stack;

class Accion {
    private int id;
    private String accion;

    public Accion(int id, String accion) {
        this.id = id;
        this.accion = accion;
    }

    public int getId() {
        return id;
    }

    public String getAccion() {
        return accion;
    }

    @Override
    public String toString() {
        return "Accion id=" + id + ", accion='" + accion ;
    }
}

public class App {
    public static void main(String[] args) throws Exception {
        Stack<Accion> acciones = new Stack<>();

        acciones.push(new Accion(1, "Escribir título"));
        acciones.push(new Accion(2, "Escribir párrafo"));
        acciones.push(new Accion(3, "Borrar párrafo"));

        System.out.println("Acciones iniciales: " + acciones);

        Accion deshecha = acciones.pop();
        System.out.println("Acción deshecha: " + deshecha);

        System.out.println("Si deshaces otra vez: " + acciones.peek());

        System.out.println("\nAcciones en la pila:");
        for (Accion a : acciones) {
            System.out.println(a);
        }
    }
    
}
