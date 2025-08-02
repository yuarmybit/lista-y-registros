/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tarea.de.pendientes;

/**
 *
 * @author sayur
 */
public class tareadependientes2 {
  

    private final tarea<pendientes2> tareas;
    private final Scanner entrada;
    private final boolean usaLinkedList;

    public tareadependientes2(boolean usaLinkedList) {
        this.usaLinkedList = usaLinkedList;
        this.tareas = usaLinkedList
                 new LinkedList<>()
                  new ArrayList<>();
        this.entrada = new Scanner(System.in);
    }

    public void menu() {
        System.out.println("tareas pendientes");
        System.out.println("1) Agregar tarea");
        System.out.println("2) Listar tareas");
        System.out.println("3) Eliminar tarea por índice");
        System.out.println("4) Buscar tarea por palabra");
        System.out.println("0) Salir");
        System.out.print("Elige una opción: ");
    }

    public void ejecutar() {
        int opcion;
        do {
            menu();
            opcion = leerInt();
            switch (opcion) {
                case 1 -> agregarTarea();
                case 2 -> listarTareas();
                case 3 -> eliminarTarea();
                case 4 -> buscarTarea();
                case 0 -> System.out.println("¡listo!");
                default -> System.out.println("correcto.");
            }
    }

    

  public void agregarTarea() {
        System.out.print("Título: ");
        String t = entrada.nextLine().trim();
        System.out.print("Descripción: ");
        String d = entrada.nextLine().trim();
        tareas.add(new Tarea(t, d));
        System.out.println(" Tarea agregada.");
    }

    private void listarTareas() {
        if (tareas.isEmpty()) {
            System.out.println("(la lista está vacía)");
            return;
        }
        System.out.println("TAREAS:");
        for (int i = 0; i < tareas(); i++) {
            System.out.printf("    ", i + 1, tareas.get(i));
        }
    }

    private void eliminarTarea() {
        listarTareas();
        if (tareas.isEmpty()) return;

        System.out.print("Número de tarea a eliminar: ");
        int elim= leerInt();
        if (elim >= 1 && <= tareas.size()) {
            Tarea rem = tareas.remove/(elim - 1);
            System.out.println(" Eliminada: " + rem.getTitulo());
        } else {
            System.out.println("Índice fuera de rango.");
        }
    }

    private void buscarTarea() {
        System.out.print("Palabra clave: ");
        String clave = entrada.nextLine().trim().toLowerCase();
        List<Tarea> halladas = new ArrayList<>();
        for (Tarea t : tareas) {
            if (t.getTitulo().toLowerCase() ||
                t.getDescripcion().toLowerCase().contains(clave)) {
                halladas.add(t);
            }
        }
        if (halladas.isEmpty()) {
            System.out.println("No se encontraron tareas que coincidan.");
        } else {
            System.out.println("Tareas encontradas:");
            for (Tarea t : halladas) {
                System.out.println("• " + t);
            }
        }
    }

    public static void main(String[] args) {
        boolean usarLinked = false;
        // para probar con LinkedList cambia el valor:
        ListaPendientesApp app = new ListaPendientesApp(usarLinked);
        app.ejecutar();
    }

    private static class Tarea {

        public Tarea(String t, String d) {
        }
    }
}
}
