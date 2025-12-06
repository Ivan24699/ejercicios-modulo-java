import java.util.Scanner;

class CuentaAhorros {
    private String numeroCuenta;
    private String nombreTitular;
    private double saldo;

    public CuentaAhorros(String numeroCuenta, String nombreTitular, double saldo) {
        this.numeroCuenta = numeroCuenta;
        this.nombreTitular = nombreTitular;
        this.saldo = saldo;
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public void setNumeroCuenta(String numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }

    public String getNombreTitular() {
        return nombreTitular;
    }

    public void setNombreTitular(String nombreTitular) {
        this.nombreTitular = nombreTitular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    // Realizar depósito
    public void realizarDeposito(double cantidad) {
        this.saldo += cantidad;
    }

    // Realizar retiro
    public void realizarRetiro(double cantidad) {
        if (cantidad <= saldo) {
            this.saldo -= cantidad;
            System.out.println("Retiro exitoso.");
        } else {
            System.out.println("Fondos insuficientes.");
        }
    }
}

public class CuentasBancarias04 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("... SISTEMA DE CUENTAS BANCARIAS ...\n");

        System.out.print("Ingrese el número de cuenta: ");
        String numeroCuenta = scanner.nextLine();

        System.out.print("Ingrese el nombre del titular: ");
        String titular = scanner.nextLine();

        System.out.print("Ingrese el saldo inicial: ");
        double saldoInicial = scanner.nextDouble();

        // Crear el objeto cuenta
        CuentaAhorros cuenta = new CuentaAhorros(numeroCuenta, titular, saldoInicial);

        System.out.println("\n--- INFORMACIÓN DE LA CUENTA ---");
        System.out.println("Número de cuenta: " + cuenta.getNumeroCuenta());
        System.out.println("Titular: " + cuenta.getNombreTitular());
        System.out.println("Saldo actual: $" + cuenta.getSaldo());

        // comportamiento 1: Depósito
        System.out.print("\nIngrese la cantidad a depositar: ");
        double deposito = scanner.nextDouble();
        cuenta.realizarDeposito(deposito);
        System.out.println("Saldo después del depósito: $" + cuenta.getSaldo());

        // comportamiento 2: Retiro
        System.out.print("\nIngrese la cantidad a retirar: ");
        double retiro = scanner.nextDouble();
        cuenta.realizarRetiro(retiro);
        System.out.println("Saldo final: $" + cuenta.getSaldo());

        scanner.close();
    }
}