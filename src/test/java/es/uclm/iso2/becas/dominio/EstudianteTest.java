package es.uclm.iso2.becas.dominio;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.EnumSource;

/**
 * Unidad U1 (constructor de Estudiante) y enumerado TipoBeca.
 * Comprueba que los valores límite válidos del apartado 4 se aceptan y que los getters
 * devuelven lo que se guardó. Los inválidos están en los demás conjuntos (INV1-INV12).
 */
@DisplayName("Estudiante y TipoBeca")
class EstudianteTest {

    @Test
    @DisplayName("El constructor guarda los cinco datos")
    void constructorGuardaDatos() throws DatosEstudianteInvalidosException {
        Estudiante e = new Estudiante(7.25, 18000.5, 62.5, 45, 4);
        assertAll(
                () -> assertEquals(7.25, e.getNotaMedia()),
                () -> assertEquals(18000.5, e.getRentaFamiliar()),
                () -> assertEquals(62.5, e.getDistanciaKm()),
                () -> assertEquals(45, e.getGradoDiscapacidad()),
                () -> assertEquals(4, e.getNumHermanos()));
    }

    @ParameterizedTest(name = "{0}")
    @CsvSource({
            "nota = 0 (límite inferior),          0,    0, 0, 0,   0",
            "nota = 10 (límite superior),         10,   0, 0, 0,   0",
            "renta = 0 (límite inferior),         5,    0, 0, 0,   0",
            "distancia = 0 (límite inferior),     5,    0, 0, 0,   0",
            "discapacidad = 0 (límite inferior),  5,    0, 0, 0,   0",
            "discapacidad = 100 (límite superior),5,    0, 0, 100, 0",
            "hermanos = 0 (límite inferior),      5,    0, 0, 0,   0"
    })
    @DisplayName("Los valores límite válidos se aceptan")
    void limitesValidosSeAceptan(String caso, double nota, double renta, double distancia,
                                 int discapacidad, int hermanos) {
        assertDoesNotThrow(() -> new Estudiante(nota, renta, distancia, discapacidad, hermanos), caso);
    }

    @ParameterizedTest
    @EnumSource(TipoBeca.class)
    @DisplayName("Cada TipoBeca tiene nombre y descripción")
    void tipoBecaTieneTextos(TipoBeca tipo) {
        assertNotNull(tipo.getNombre());
        assertNotNull(tipo.getDescripcion());
    }
}
