import java.util.Scanner;

class TareaPendiente {
    private String descripcion;
    private String prioridad;
    private boolean completada;

    public TareaPendiente(String descripcion, String prioridad, boolean completada) {
        this.descripcion = descripcion;
        this.prioridad = prioridad;
        this.completada = completada;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getPrioridad() {
        return prioridad;
    }

    public void setPrioridad(String prioridad) {
        this.prioridad = prioridad;
    }

    public boolean isCompletada() {
        return completada;
    }

    public void setCompletada(boolean completada) {
        this.completada = completada;
    }

    // Completar tarea
    public void completarTarea() {
        this.completada = true;
    }

    // Verificar si es urgente
    public boolean esUrgente() {
        return prioridad.equalsIgnoreCase("ALTA") && !completada;
    }
}

public class GestionTareas07 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== GESTIÓN DE TAREAS ===\n");

        System.out.print("Ingrese la descripción de la tarea: ");
        String descripcion = scanner.nextLine();

        System.out.print("Ingrese la prioridad (BAJA/MEDIA/ALTA): ");
        String prioridad = scanner.nextLine();

        // Crear el objeto tarea no completada de primera
        TareaPendiente tarea = new TareaPendiente(descripcion, prioridad, false);

        System.out.println("\n... INFORMACIÓN DE LA TAREA ...");
        System.out.println("Descripción: " + tarea.getDescripcion());
        System.out.println("Prioridad: " + tarea.getPrioridad());
        System.out.println("Completada: " + tarea.isCompletada());

        // comportamiento 2
        System.out.println("\n¿Es urgente? " + tarea.esUrgente());

        // comportamiento 1
        System.out.print("\n¿Desea completar la tarea? (1=Sí, 2=No): ");
        int opcion = scanner.nextInt();

        if (opcion == 1) {
            tarea.completarTarea();
            System.out.println("\nTarea completada exitosamente.");
        }

        System.out.println("\n--- ESTADO FINAL DE LA TAREA ---");
        System.out.println("Completada: " + tarea.isCompletada());
        System.out.println("¿Es urgente? " + tarea.esUrgente());

        scanner.close();
    }
}