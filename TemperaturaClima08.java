import java.util.Scanner;

class RegistroTemperatura {
    private double temperatura;
    private String unidad;
    private String fecha;

    public RegistroTemperatura(double temperatura, String unidad, String fecha) {
        this.temperatura = temperatura;
        this.unidad = unidad;
        this.fecha = fecha;
    }

    public double getTemperatura() {
        return temperatura;
    }

    public void setTemperatura(double temperatura) {
        this.temperatura = temperatura;
    }

    public String getUnidad() {
        return unidad;
    }

    public void setUnidad(String unidad) {
        this.unidad = unidad;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    // Convertir temperatura
    public void convertirTemperatura() {
        if (unidad.equalsIgnoreCase("CELSIUS")) {
            this.temperatura = (temperatura * 9/5) + 32;
            this.unidad = "FAHRENHEIT";
        } else {
            this.temperatura = (temperatura - 32) * 5/9;
            this.unidad = "CELSIUS";
        }
    }

    // Verificar si es extrema
    public boolean esTemperaturaExtrema() {
        if (unidad.equalsIgnoreCase("CELSIUS")) {
            return temperatura > 40;
        } else {
            return temperatura > 104;
        }
    }
}

public class TemperaturaClima08 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== TEMPERATURA Y CLIMA ===\n");

        System.out.print("Ingrese la temperatura: ");
        double temp = scanner.nextDouble();
        scanner.nextLine();

        System.out.print("Ingrese la unidad (CELSIUS/FAHRENHEIT): ");
        String unidad = scanner.nextLine();

        System.out.print("Ingrese la fecha de registro: ");
        String fecha = scanner.nextLine();

        // Crear el objeto registro de temperatura
        RegistroTemperatura registro = new RegistroTemperatura(temp, unidad, fecha);

        System.out.println("\n--- REGISTRO DE TEMPERATURA ---");
        System.out.println("Temperatura: " + registro.getTemperatura() + " " + registro.getUnidad());
        System.out.println("Fecha: " + registro.getFecha());

        // comportamiento 2
        System.out.println("\n¿Es temperatura extrema? " + registro.esTemperaturaExtrema());

        // comportamiento 1
        System.out.println("\nConvirtiendo temperatura...");
        registro.convertirTemperatura();

        System.out.println("\n--- DESPUÉS DE LA CONVERSIÓN ---");
        System.out.println("Temperatura: " + registro.getTemperatura() + " " + registro.getUnidad());
        System.out.println("¿Es temperatura extrema? " + registro.esTemperaturaExtrema());

        scanner.close();
    }
}