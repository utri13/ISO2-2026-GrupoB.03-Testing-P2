package es.uclm.iso2.becas.ui;

import java.io.InputStream;
import java.io.PrintStream;
import java.util.Scanner;

/**
 * Componente de entrada/salida por línea de comandos.
 * Recibe los flujos en el constructor para poder probarlo sin usar el teclado real.
 */
public class Consola {

    private final Scanner entrada;
    private final PrintStream salida;

    public Consola(InputStream in, PrintStream out) {
        this.entrada = new Scanner(in);
        this.salida = out;
    }

    public void escribir(String mensaje) {
        salida.println(mensaje);
    }

    /** Pide un número decimal hasta que el usuario introduzca uno válido (admite coma o punto). */
    public double leerDouble(String mensaje) {
        while (true) {
            salida.print(mensaje);
            String linea = leerLinea();
            try {
                return Double.parseDouble(linea.trim().replace(',', '.'));
            } catch (NumberFormatException e) {
                salida.println("Valor no válido, introduce un número.");
            }
        }
    }

    /** Pide un número entero hasta que el usuario introduzca uno válido. */
    public int leerEntero(String mensaje) {
        while (true) {
            salida.print(mensaje);
            String linea = leerLinea();
            try {
                return Integer.parseInt(linea.trim());
            } catch (NumberFormatException e) {
                salida.println("Valor no válido, introduce un número entero.");
            }
        }
    }

    /** Pregunta s/n. Devuelve true si la respuesta empieza por 's'. */
    public boolean leerSiNo(String mensaje) {
        salida.print(mensaje);
        String linea = leerLinea().trim().toLowerCase();
        return linea.startsWith("s");
    }

    private String leerLinea() {
        if (!entrada.hasNextLine()) {
            throw new IllegalStateException("No hay más datos de entrada");
        }
        return entrada.nextLine();
    }
}
