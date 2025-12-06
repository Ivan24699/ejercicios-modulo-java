import java.util.Scanner;

class ArticuloBibliografico {
    private String identificador;
    private String nombreAutor;
    private boolean estadoPrestamo;
    private int antiguedad;

    public ArticuloBibliografico(String identificador, String nombreAutor, boolean estadoPrestamo, int antiguedad) {
        this.identificador = identificador;
        this.nombreAutor = nombreAutor;
        this.estadoPrestamo = estadoPrestamo;
        this.antiguedad = antiguedad;
    }

    public String getIdentificador() {
        return identificador;
    }

    public void setIdentificador(String identificador) {
        this.identificador = identificador;
    }

    public String getNombreAutor() {
        return nombreAutor;
    }

    public void setNombreAutor(String nombreAutor) {
        this.nombreAutor = nombreAutor;
    }

    public boolean isEstadoPrestamo() {
        return estadoPrestamo;
    }

    public void setEstadoPrestamo(boolean estadoPrestamo) {
        this.estadoPrestamo = estadoPrestamo;
    }

    public int getAntiguedad() {
        return antiguedad;
    }

    public void setAntiguedad(int antiguedad) {
        this.antiguedad = antiguedad;
    }

    // Reservar el libro
    public void reservarLibro() {
        this.estadoPrestamo = true;
    }

    // Verificar si es apto para préstamo
    public boolean esAptoParaPrestamo() {
        return antiguedad > 5;
    }
}

public class GestionDeLibros01 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("... GESTIÓN DE LIBROS ...\n");

        System.out.print("Ingrese el identificador del libro: ");
        String identificador = scanner.nextLine();

        System.out.print("Ingrese el nombre del autor: ");
        String autor = scanner.nextLine();

        System.out.print("Ingrese la antigüedad del libro (años): ");
        int antiguedad = scanner.nextInt();

        // Crear el objeto libro
        ArticuloBibliografico libro = new ArticuloBibliografico(identificador, autor, false, antiguedad);

        System.out.println("\n--- INFORMACIÓN DEL LIBRO ---");
        System.out.println("Identificador: " + libro.getIdentificador());
        System.out.println("Autor: " + libro.getNombreAutor());
        System.out.println("Antigüedad: " + libro.getAntiguedad() + " años");
        System.out.println("Estado de préstamo: " + libro.isEstadoPrestamo());

        // comportamiento 2
        System.out.println("\n¿Es apto para préstamo? " + libro.esAptoParaPrestamo());

        // comportamiento 1
        System.out.println("\nReservando el libro...");
        libro.reservarLibro();
        System.out.println("Estado de préstamo después de reservar: " + libro.isEstadoPrestamo());

        scanner.close();
    }
}