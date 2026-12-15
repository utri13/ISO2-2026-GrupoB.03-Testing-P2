package es.uclm.iso2.becas.dominio;

import java.util.stream.Stream;

import org.junit.jupiter.params.provider.Arguments;

/**
 * Datos de prueba comunes a varios conjuntos (Paso 3, pareja 1: Carlos y Ana).
 * Los casos salen del documento ISO2-2026-GrupoB.03-Testing-P2 (Paso 2, pareja 3).
 */
final class DatosPrueba {

    private DatosPrueba() {
    }

    /** Crea un estudiante válido; los tests lo usan para no repetir el try/catch. */
    static Estudiante estudiante(double nota, double renta, double distancia, int discapacidad, int hermanos) {
        try {
            return new Estudiante(nota, renta, distancia, discapacidad, hermanos);
        } catch (DatosEstudianteInvalidosException e) {
            throw new AssertionError("Los datos deberían ser válidos: " + e.getMessage(), e);
        }
    }

    /**
     * Casos INV1-INV12: un único dato inválido sobre el caso base
     * (nota 6.49, renta 30000, distancia 0, discapacidad 0, hermanos 0).
     * Todos deben lanzar DatosEstudianteInvalidosException.
     */
    static Stream<Arguments> invalidos() {
        return Stream.of(
                Arguments.of("INV1 nota = -0.01", -0.01, 30000.0, 0.0, 0, 0),
                Arguments.of("INV2 nota = 10.01", 10.01, 30000.0, 0.0, 0, 0),
                Arguments.of("INV3 nota = NaN", Double.NaN, 30000.0, 0.0, 0, 0),
                Arguments.of("INV4 renta = -0.01", 6.49, -0.01, 0.0, 0, 0),
                Arguments.of("INV5 renta = NaN", 6.49, Double.NaN, 0.0, 0, 0),
                Arguments.of("INV6 renta = +inf", 6.49, Double.POSITIVE_INFINITY, 0.0, 0, 0),
                Arguments.of("INV7 distancia = -0.01", 6.49, 30000.0, -0.01, 0, 0),
                Arguments.of("INV8 distancia = NaN", 6.49, 30000.0, Double.NaN, 0, 0),
                Arguments.of("INV9 distancia = +inf", 6.49, 30000.0, Double.POSITIVE_INFINITY, 0, 0),
                Arguments.of("INV10 discapacidad = -1", 6.49, 30000.0, 0.0, -1, 0),
                Arguments.of("INV11 discapacidad = 101", 6.49, 30000.0, 0.0, 101, 0),
                Arguments.of("INV12 hermanos = -1", 6.49, 30000.0, 0.0, 0, -1));
    }
}
