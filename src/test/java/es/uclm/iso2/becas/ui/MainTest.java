package es.uclm.iso2.becas.ui;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Prueba de integración del programa completo: se redirigen System.in y System.out,
 * se evalúan un estudiante válido y uno con datos inválidos, y se sale con "n".
 */
@DisplayName("Main (integración)")
class MainTest {

    private InputStream inOriginal;
    private PrintStream outOriginal;
    private final ByteArrayOutputStream bytesSalida = new ByteArrayOutputStream();

    @BeforeEach
    void redirigir() {
        inOriginal = System.in;
        outOriginal = System.out;
        System.setOut(new PrintStream(bytesSalida, true, StandardCharsets.UTF_8));
    }

    @AfterEach
    void restaurar() {
        System.setIn(inOriginal);
        System.setOut(outOriginal);
    }

    @Test
    @DisplayName("Flujo completo: beca asignada, error de datos y fin")
    void flujoCompleto() {
        String entrada = String.join("\n",
                "9", "25000", "0", "0", "0", "s",      // estudiante válido -> Excelencia
                "11", "0", "0", "0", "0", "n") + "\n"; // nota 11 -> error en los datos
        System.setIn(new ByteArrayInputStream(entrada.getBytes(StandardCharsets.UTF_8)));

        Main.main(new String[0]);

        String salida = bytesSalida.toString(StandardCharsets.UTF_8);
        assertTrue(salida.contains("Resultado: Beca de Excelencia"), salida);
        assertTrue(salida.contains("Error en los datos"), salida);
        assertTrue(salida.contains("Fin del programa."), salida);
    }
}
