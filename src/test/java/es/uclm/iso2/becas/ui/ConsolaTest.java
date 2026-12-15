package es.uclm.iso2.becas.ui;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

/**
 * Pruebas de la interfaz de consola (no aparecen en el documento de la pareja 3; se añaden
 * para cubrir el paquete ui y superar el 80 % de cobertura). La entrada se simula con un
 * ByteArrayInputStream y la salida se captura en un ByteArrayOutputStream.
 */
@DisplayName("Consola")
class ConsolaTest {

    private final ByteArrayOutputStream bytesSalida = new ByteArrayOutputStream();

    private Consola consola(String entrada) {
        return new Consola(new ByteArrayInputStream(entrada.getBytes(StandardCharsets.UTF_8)),
                new PrintStream(bytesSalida, true, StandardCharsets.UTF_8));
    }

    private String salida() {
        return bytesSalida.toString(StandardCharsets.UTF_8);
    }

    @Test
    @DisplayName("escribir muestra el mensaje")
    void escribir() {
        consola("").escribir("hola");
        assertTrue(salida().contains("hola"));
    }

    @ParameterizedTest(name = "\"{0}\" -> {1}")
    @CsvSource(delimiter = '|', value = {
            "7.5   | 7.5",
            "7,5   | 7.5",
            "' 8 ' | 8.0"
    })
    @DisplayName("leerDouble acepta punto, coma y espacios")
    void leerDoubleValido(String texto, double esperado) {
        assertEquals(esperado, consola(texto + "\n").leerDouble("? "));
    }

    @Test
    @DisplayName("leerDouble vuelve a preguntar si el valor no es numérico")
    void leerDoubleReintenta() {
        assertEquals(3.0, consola("abc\n3\n").leerDouble("? "));
        assertTrue(salida().contains("Valor no válido, introduce un número."));
    }

    @Test
    @DisplayName("leerEntero lee un entero")
    void leerEnteroValido() {
        assertEquals(42, consola(" 42 \n").leerEntero("? "));
    }

    @Test
    @DisplayName("leerEntero vuelve a preguntar si el valor no es entero")
    void leerEnteroReintenta() {
        assertEquals(2, consola("2.5\n2\n").leerEntero("? "));
        assertTrue(salida().contains("Valor no válido, introduce un número entero."));
    }

    @ParameterizedTest(name = "\"{0}\" -> {1}")
    @CsvSource({"s, true", "Si, true", "S, true", "n, false", "no, false", "x, false"})
    @DisplayName("leerSiNo: true si empieza por s")
    void leerSiNo(String texto, boolean esperado) {
        assertEquals(esperado, consola(texto + "\n").leerSiNo("? "));
    }

    @Test
    @DisplayName("leerSiNo con línea vacía devuelve false")
    void leerSiNoVacio() {
        assertFalse(consola("\n").leerSiNo("? "));
    }

    @Test
    @DisplayName("Sin más datos de entrada lanza IllegalStateException")
    void finDeEntrada() {
        assertThrows(IllegalStateException.class, () -> consola("").leerDouble("? "));
    }
}
