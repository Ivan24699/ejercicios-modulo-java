import java.util.Scanner;

class Producto {
    private String referenciaAlmacen;
    private int cantidadStock;
    private double precioUnitario;

    public Producto(String referenciaAlmacen, int cantidadStock, double precioUnitario) {
        this.referenciaAlmacen = referenciaAlmacen;
        this.cantidadStock = cantidadStock;
        this.precioUnitario = precioUnitario;
    }

    public String getReferenciaAlmacen() {
        return referenciaAlmacen;
    }

    public void setReferenciaAlmacen(String referenciaAlmacen) {
        this.referenciaAlmacen = referenciaAlmacen;
    }

    public int getCantidadStock() {
        return cantidadStock;
    }

    public void setCantidadStock(int cantidadStock) {
        this.cantidadStock = cantidadStock;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(double precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    // Incrementar stock
    public void incrementarStock(int cantidad) {
        this.cantidadStock += cantidad;
    }

    // Calcular valor total
    public double calcularValorTotal() {
        return cantidadStock * precioUnitario;
    }
}

public class ControlDInventario02 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("... CONTROL DE INVENTARIO ...\n");

        System.out.print("Ingrese la referencia del almacén: ");
        String referencia = scanner.nextLine();

        System.out.print("Ingrese la cantidad inicial en stock: ");
        int cantidadInicial = scanner.nextInt();

        System.out.print("Ingrese el precio unitario: ");
        double precio = scanner.nextDouble();

        // Crear el objeto producto
        Producto producto = new Producto(referencia, cantidadInicial, precio);

        System.out.println("\n--- INFORMACIÓN DEL PRODUCTO ---");
        System.out.println("Referencia: " + producto.getReferenciaAlmacen());
        System.out.println("Cantidad en stock: " + producto.getCantidadStock());
        System.out.println("Precio unitario: $" + producto.getPrecioUnitario());

        // comportamiento 2
        System.out.println("\nValor total del stock: $" + producto.calcularValorTotal());

        // comportamiento 1
        System.out.print("\nIngrese la cantidad a incrementar en stock: ");
        int incremento = scanner.nextInt();
        producto.incrementarStock(incremento);

        System.out.println("\n--- DESPUÉS DEL INCREMENTO ---");
        System.out.println("Nueva cantidad en stock: " + producto.getCantidadStock());
        System.out.println("Nuevo valor total del stock: $" + producto.calcularValorTotal());

        scanner.close();
    }
}
