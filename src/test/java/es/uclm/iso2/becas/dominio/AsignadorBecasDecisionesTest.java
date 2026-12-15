package es.uclm.iso2.becas.dominio;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

/**
 * Apartado 8 del documento de la pareja 3: cobertura de decisiones.
 * asignarBeca: DC1-DC6. Constructor de Estudiante: S1-S5 a T (INV1, INV4, INV7, INV10, INV12)
 * y todas a F (DC2). Total: 11 casos.
 */
@DisplayName("Cobertura de decisiones (11 casos)")
class AsignadorBecasDecisionesTest {

    private final AsignadorBecas asignador = new AsignadorBecas();

    @Test
    @DisplayName("DC1: D0 = T (estudiante null) -> IllegalArgumentException")
    void dc1EstudianteNulo() {
        assertThrows(IllegalArgumentException.class, () -> asignador.asignarBeca(null));
    }

    @ParameterizedTest(name = "{0}: nota={1}, renta={2}, dist={3}, discap={4}, herm={5} -> {6}")
    @CsvSource({
            "DC2 (D0=F D1=T),                 9,   25000, 0,  0,  0, EXCELENCIA",
            "DC3 (D1=F D2=T),                 7.5, 10000, 60, 0,  0, RESIDENCIA",
            "DC4 (D1=F D2=F D3=T),            6,   10000, 0,  0,  3, FAMILIA_NUMEROSA",
            "DC5 (D1=F D2=F D3=F D4=T),       6,   40000, 0,  40, 0, INCLUSION",
            "DC6 (D1=F D2=F D3=F D4=F),       6,   40000, 0,  0,  0, NINGUNA"
    })
    @DisplayName("DC2-DC6: cada decisión de asignarBeca a T y a F")
    void decisionesAsignarBeca(String caso, double nota, double renta, double distancia,
                               int discapacidad, int hermanos, TipoBeca esperado) {
        Estudiante e = DatosPrueba.estudiante(nota, renta, distancia, discapacidad, hermanos);
        assertEquals(esperado, asignador.asignarBeca(e), caso);
    }

    @ParameterizedTest(name = "{0}")
    @CsvSource({
            "INV1 (S1=T nota),           -0.01, 30000, 0,     0,  0",
            "INV4 (S2=T renta),          6.49,  -0.01, 0,     0,  0",
            "INV7 (S3=T distancia),      6.49,  30000, -0.01, 0,  0",
            "INV10 (S4=T discapacidad),  6.49,  30000, 0,     -1, 0",
            "INV12 (S5=T hermanos),      6.49,  30000, 0,     0,  -1"
    })
    @DisplayName("Constructor: cada decisión S1-S5 a T")
    void decisionesConstructorATrue(String caso, double nota, double renta, double distancia,
                                    int discapacidad, int hermanos) {
        assertThrows(DatosEstudianteInvalidosException.class,
                () -> new Estudiante(nota, renta, distancia, discapacidad, hermanos), caso);
    }

    @Test
    @DisplayName("DC2 en el constructor: S1-S5 a F (datos válidos)")
    void decisionesConstructorAFalse() {
        assertDoesNotThrow(() -> new Estudiante(9, 25000, 0, 0, 0));
    }
}
