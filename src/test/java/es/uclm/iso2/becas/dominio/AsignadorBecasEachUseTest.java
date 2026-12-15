package es.uclm.iso2.becas.dominio;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * Apartado 6 del documento de la pareja 3: conjunto "each use".
 * 9 casos válidos (EU1-EU9) + 12 inválidos (INV1-INV12) + 1 nulo = 22 casos.
 */
@DisplayName("Each use (22 casos)")
class AsignadorBecasEachUseTest {

    private final AsignadorBecas asignador = new AsignadorBecas();

    @ParameterizedTest(name = "{0}: nota={1}, renta={2}, dist={3}, discap={4}, herm={5} -> {6}")
    @CsvSource({
            "EU1, 0   , 0       , 0    , 0  , 0, NINGUNA",
            "EU2, 4.99, 14999.99, 50   , 32 , 2, NINGUNA",
            "EU3, 5   , 15000   , 50.01, 33 , 3, INCLUSION",
            "EU4, 6.49, 19999.99, 0    , 100, 0, INCLUSION",
            "EU5, 6.5 , 20000   , 0    , 0  , 0, NINGUNA",
            "EU6, 8.4 , 29999.99, 0    , 0  , 0, NINGUNA",
            "EU7, 8.45, 30000   , 0    , 0  , 0, NINGUNA",
            "EU8, 8.5 , 0       , 0    , 0  , 0, EXCELENCIA",
            "EU9, 10  , 0       , 0    , 0  , 0, EXCELENCIA"
    })
    @DisplayName("Casos válidos EU1-EU9")
    void casoValido(String caso, double nota, double renta, double distancia,
                    int discapacidad, int hermanos, TipoBeca esperado) {
        Estudiante e = DatosPrueba.estudiante(nota, renta, distancia, discapacidad, hermanos);
        assertEquals(esperado, asignador.asignarBeca(e), caso);
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("es.uclm.iso2.becas.dominio.DatosPrueba#invalidos")
    @DisplayName("Valores inválidos, uno por caso: DatosEstudianteInvalidosException")
    void valorInvalidoLanzaExcepcion(String caso, double nota, double renta, double distancia,
                                     int discapacidad, int hermanos) {
        assertThrows(DatosEstudianteInvalidosException.class,
                () -> new Estudiante(nota, renta, distancia, discapacidad, hermanos), caso);
    }

    @Test
    @DisplayName("NUL: asignarBeca(null) lanza IllegalArgumentException")
    void estudianteNuloLanzaExcepcion() {
        assertThrows(IllegalArgumentException.class, () -> asignador.asignarBeca(null));
    }
}
