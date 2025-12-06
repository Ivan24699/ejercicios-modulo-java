import java.util.Scanner;

class Rectangulo {
    private double base;
    private double altura;
    private String etiqueta;

    public Rectangulo(double base, double altura, String etiqueta) {
        this.base = base;
        this.altura = altura;
        this.etiqueta = etiqueta;
    }

    public double getBase() {
        return base;
    }

    public void setBase(double base) {
        this.base = base;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public String getEtiqueta() {
        return etiqueta;
    }

    public void setEtiqueta(String etiqueta) {
        this.etiqueta = etiqueta;
    }

    // Calcular área
    public double calcularArea() {
        return base * altura;
    }

    // Calcular perímetro
    public double calcularPerimetro() {
        return 2 * (base + altura);
    }
}

public class GeometriaBasica03 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("... GEOMETRÍA BÁSICA - RECTÁNGULO ...\n");

        System.out.print("Ingrese la base del rectángulo: ");
        double base = scanner.nextDouble();

        System.out.print("Ingrese la altura del rectángulo: ");
        double altura = scanner.nextDouble();
        scanner.nextLine();

        System.out.print("Ingrese la etiqueta de identificación: ");
        String etiqueta = scanner.nextLine();

        // Crear el objeto rectángulo
        Rectangulo rectangulo = new Rectangulo(base, altura, etiqueta);

        System.out.println("\n--- INFORMACIÓN DEL RECTÁNGULO ---");
        System.out.println("Etiqueta: " + rectangulo.getEtiqueta());
        System.out.println("Base: " + rectangulo.getBase());
        System.out.println("Altura: " + rectangulo.getAltura());

        // Probar comportamiento 1
        System.out.println("\nÁrea del rectángulo: " + rectangulo.calcularArea());

        // Probar comportamiento 2
        System.out.println("Perímetro del rectángulo: " + rectangulo.calcularPerimetro());

        scanner.close();
    }
}