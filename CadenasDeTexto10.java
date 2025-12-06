import java.util.Scanner;

class CadenaTexto {
    private String cadena;
    private String identificador;
    private int longitudMaxima;

    public CadenaTexto(String cadena, String identificador, int longitudMaxima) {
        this.cadena = cadena;
        this.identificador = identificador;
        this.longitudMaxima = longitudMaxima;
    }

    public String getCadena() {
        return cadena;
    }

    public void setCadena(String cadena) {
        this.cadena = cadena;
    }

    public String getIdentificador() {
        return identificador;
    }

    public void setIdentificador(String identificador) {
        this.identificador = identificador;
    }

    public int getLongitudMaxima() {
        return longitudMaxima;
    }

    public void setLongitudMaxima(int longitudMaxima) {
        this.longitudMaxima = longitudMaxima;
    }

    // Añadir prefijo
    public String aniadirPrefijo(String prefijo) {
        return prefijo + cadena;
    }

    // Contar espacios en blanco
    public int contarEspacios() {
        int contador = 0;
        for (int i = 0; i < cadena.length(); i++) {
            if (cadena.charAt(i) == ' ') {
                contador++;
            }
        }
        return contador;
    }
}

public class CadenasDeTexto10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== PROCESAMIENTO DE CADENAS DE TEXTO ===\n");

        System.out.print("Ingrese la cadena de texto: ");
        String cadena = scanner.nextLine();

        System.out.print("Ingrese el identificador del módulo: ");
        String identificador = scanner.nextLine();

        System.out.print("Ingrese la longitud máxima permitida: ");
        int longitudMaxima = scanner.nextInt();
        scanner.nextLine(); // Limpiar buffer

        // Crear el objeto cadena de texto
        CadenaTexto texto = new CadenaTexto(cadena, identificador, longitudMaxima);

        System.out.println("\n--- INFORMACIÓN DE LA CADENA ---");
        System.out.println("Cadena: " + texto.getCadena());
        System.out.println("Identificador: " + texto.getIdentificador());
        System.out.println("Longitud máxima: " + texto.getLongitudMaxima());
        System.out.println("Longitud actual: " + texto.getCadena().length());

        // comportamiento 2
        System.out.println("\nCantidad de espacios en blanco: " + texto.contarEspacios());

        // comportamiento 1
        System.out.print("\nIngrese el prefijo a añadir: ");
        String prefijo = scanner.nextLine();
        String cadenaConPrefijo = texto.aniadirPrefijo(prefijo);

        System.out.println("\n--- CADENA CON PREFIJO ---");
        System.out.println("Cadena original: " + texto.getCadena());
        System.out.println("Cadena con prefijo: " + cadenaConPrefijo);

        scanner.close();
    }
}