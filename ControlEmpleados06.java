import java.util.Scanner;

class Empleado {
    private String claveEmpleado;
    private double salarioMensual;
    private double porcentajeRetencion;

    public Empleado(String claveEmpleado, double salarioMensual, double porcentajeRetencion) {
        this.claveEmpleado = claveEmpleado;
        this.salarioMensual = salarioMensual;
        this.porcentajeRetencion = porcentajeRetencion;
    }

    public String getClaveEmpleado() {
        return claveEmpleado;
    }

    public void setClaveEmpleado(String claveEmpleado) {
        this.claveEmpleado = claveEmpleado;
    }

    public double getSalarioMensual() {
        return salarioMensual;
    }

    public void setSalarioMensual(double salarioMensual) {
        this.salarioMensual = salarioMensual;
    }

    public double getPorcentajeRetencion() {
        return porcentajeRetencion;
    }

    public void setPorcentajeRetencion(double porcentajeRetencion) {
        this.porcentajeRetencion = porcentajeRetencion;
    }

    // Calcular salario neto
    public double calcularSalarioNeto() {
        return salarioMensual - (salarioMensual * porcentajeRetencion / 100);
    }

    // Aplicar aumento
    public void aplicarAumento(double porcentaje) {
        this.salarioMensual += salarioMensual * porcentaje / 100;
    }
}

public class ControlEmpleados06 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("... CONTROL DE EMPLEADOS ...\n");

        System.out.print("Ingrese la clave del empleado: ");
        String clave = scanner.nextLine();

        System.out.print("Ingrese el salario mensual: ");
        double salario = scanner.nextDouble();

        System.out.print("Ingrese el porcentaje de retención de impuestos: ");
        double retencion = scanner.nextDouble();

        // Crear el objeto empleado
        Empleado empleado = new Empleado(clave, salario, retencion);

        System.out.println("\n--- INFORMACIÓN DEL EMPLEADO ---");
        System.out.println("Clave: " + empleado.getClaveEmpleado());
        System.out.println("Salario mensual: $" + empleado.getSalarioMensual());
        System.out.println("Retención de impuestos: " + empleado.getPorcentajeRetencion() + "%");

        // comportamiento 1
        System.out.println("\nSalario neto (después de impuestos): $" + empleado.calcularSalarioNeto());

        // comportamiento 2
        System.out.print("\nIngrese el porcentaje de aumento a aplicar: ");
        double aumento = scanner.nextDouble();
        empleado.aplicarAumento(aumento);

        System.out.println("\n--- DESPUÉS DEL AUMENTO ---");
        System.out.println("Nuevo salario mensual: $" + empleado.getSalarioMensual());
        System.out.println("Nuevo salario neto: $" + empleado.calcularSalarioNeto());

        scanner.close();
    }
}