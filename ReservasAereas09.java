import java.util.Scanner;

class Vuelo {
    private String codigoVuelo;
    private int capacidadMaxima;
    private int asientosReservados;

    public Vuelo(String codigoVuelo, int capacidadMaxima, int asientosReservados) {
        this.codigoVuelo = codigoVuelo;
        this.capacidadMaxima = capacidadMaxima;
        this.asientosReservados = asientosReservados;
    }

    public String getCodigoVuelo() {
        return codigoVuelo;
    }

    public void setCodigoVuelo(String codigoVuelo) {
        this.codigoVuelo = codigoVuelo;
    }

    public int getCapacidadMaxima() {
        return capacidadMaxima;
    }

    public void setCapacidadMaxima(int capacidadMaxima) {
        this.capacidadMaxima = capacidadMaxima;
    }

    public int getAsientosReservados() {
        return asientosReservados;
    }

    public void setAsientosReservados(int asientosReservados) {
        this.asientosReservados = asientosReservados;
    }

    // Realizar reserva
    public void realizarReserva() {
        if (asientosReservados < capacidadMaxima) {
            this.asientosReservados++;
            System.out.println("Reserva exitosa.");
        } else {
            System.out.println("No hay asientos disponibles.");
        }
    }

    // Calcular porcentaje de ocupación
    public double calcularPorcentajeOcupacion() {
        return (asientosReservados * 100.0) / capacidadMaxima;
    }
}

public class ReservasAereas09 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== SISTEMA DE RESERVAS AÉREAS ===\n");

        System.out.print("Ingrese el código del vuelo: ");
        String codigo = scanner.nextLine();

        System.out.print("Ingrese la capacidad máxima de asientos: ");
        int capacidad = scanner.nextInt();

        System.out.print("Ingrese el número actual de asientos reservados: ");
        int reservados = scanner.nextInt();

        // Crear el objeto vuelo
        Vuelo vuelo = new Vuelo(codigo, capacidad, reservados);

        System.out.println("\n--- INFORMACIÓN DEL VUELO ---");
        System.out.println("Código: " + vuelo.getCodigoVuelo());
        System.out.println("Capacidad máxima: " + vuelo.getCapacidadMaxima());
        System.out.println("Asientos reservados: " + vuelo.getAsientosReservados());

        // comportamiento 2
        System.out.println("\nPorcentaje de ocupación: " + vuelo.calcularPorcentajeOcupacion() + "%");

        // comportamiento 1
        System.out.print("\n¿Desea realizar una reserva? (1=Sí, 2=No): ");
        int opcion = scanner.nextInt();

        if (opcion == 1) {
            vuelo.realizarReserva();

            System.out.println("\n--- DESPUÉS DE LA RESERVA ---");
            System.out.println("Asientos reservados: " + vuelo.getAsientosReservados());
            System.out.println("Porcentaje de ocupación: " + vuelo.calcularPorcentajeOcupacion() + "%");
        }

        scanner.close();
    }
}