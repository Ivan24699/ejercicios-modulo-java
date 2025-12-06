import java.util.Scanner;

class Automovil {
    private String marca;
    private int anioFabricacion;
    private double velocidadMaxima;

    public Automovil(String marca, int anioFabricacion, double velocidadMaxima) {
        this.marca = marca;
        this.anioFabricacion = anioFabricacion;
        this.velocidadMaxima = velocidadMaxima;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public int getAnioFabricacion() {
        return anioFabricacion;
    }

    public void setAnioFabricacion(int anioFabricacion) {
        this.anioFabricacion = anioFabricacion;
    }

    public double getVelocidadMaxima() {
        return velocidadMaxima;
    }

    public void setVelocidadMaxima(double velocidadMaxima) {
        this.velocidadMaxima = velocidadMaxima;
    }

    // Comportamiento 1: Simular encendido
    public String simularEncendido() {
        if (anioFabricacion >= 2000) {
            return "Encendido exitoso";
        } else {
            return "Encendido fallido - Vehículo muy antiguo";
        }
    }

    // Calcular antigüedad
    public int calcularAntiguedad() {
        return 2024 - anioFabricacion;
    }
}

public class DatosVehiculo05 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("... DATOS DE VEHÍCULOS ...\n");

        System.out.print("Ingrese la marca del vehículo: ");
        String marca = scanner.nextLine();

        System.out.print("Ingrese el año de fabricación: ");
        int anio = scanner.nextInt();

        System.out.print("Ingrese la velocidad máxima (km/h): ");
        double velocidad = scanner.nextDouble();

        // Crear el objeto automóvil
        Automovil auto = new Automovil(marca, anio, velocidad);

        System.out.println("\n--- INFORMACIÓN DEL VEHÍCULO ---");
        System.out.println("Marca: " + auto.getMarca());
        System.out.println("Año de fabricación: " + auto.getAnioFabricacion());
        System.out.println("Velocidad máxima: " + auto.getVelocidadMaxima() + " km/h");

        // comportamiento 1
        System.out.println("\nIntentando encender el vehículo...");
        System.out.println(auto.simularEncendido());

        // comportamiento 2
        System.out.println("\nAntigüedad del vehículo: " + auto.calcularAntiguedad() + " años");

        scanner.close();
    }
}