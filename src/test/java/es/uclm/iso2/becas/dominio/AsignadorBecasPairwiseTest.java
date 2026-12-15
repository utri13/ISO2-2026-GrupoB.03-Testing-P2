package es.uclm.iso2.becas.dominio;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * Apartado 7 del documento de la pareja 3: conjunto "pairwise".
 * 63 casos con valores válidos (PW1-PW63, cubren los 256 pares)
 * + 12 inválidos (INV1-INV12) + 1 nulo = 76 casos.
 */
@DisplayName("Pairwise (76 casos)")
class AsignadorBecasPairwiseTest {

    private final AsignadorBecas asignador = new AsignadorBecas();

    @ParameterizedTest(name = "{0}: nota={1}, renta={2}, dist={3}, discap={4}, herm={5} -> {6}")
    @CsvSource({
            "PW1 , 0   , 0       , 0    , 0  , 0, NINGUNA",
            "PW2 , 0   , 14999.99, 50   , 32 , 2, NINGUNA",
            "PW3 , 0   , 15000   , 50.01, 33 , 3, NINGUNA",
            "PW4 , 0   , 19999.99, 0    , 100, 2, NINGUNA",
            "PW5 , 0   , 20000   , 50   , 0  , 3, NINGUNA",
            "PW6 , 0   , 29999.99, 50.01, 0  , 2, NINGUNA",
            "PW7 , 0   , 30000   , 0    , 0  , 3, NINGUNA",
            "PW8 , 4.99, 0       , 50.01, 32 , 0, NINGUNA",
            "PW9 , 4.99, 14999.99, 0    , 0  , 3, NINGUNA",
            "PW10, 4.99, 15000   , 50   , 100, 0, NINGUNA",
            "PW11, 4.99, 19999.99, 50   , 33 , 0, NINGUNA",
            "PW12, 4.99, 20000   , 0    , 32 , 2, NINGUNA",
            "PW13, 4.99, 29999.99, 0    , 32 , 3, NINGUNA",
            "PW14, 4.99, 30000   , 50   , 32 , 0, NINGUNA",
            "PW15, 5   , 0       , 0    , 33 , 2, INCLUSION",
            "PW16, 5   , 14999.99, 50.01, 100, 0, INCLUSION",
            "PW17, 5   , 15000   , 0    , 0  , 2, NINGUNA",
            "PW18, 5   , 19999.99, 50   , 32 , 3, NINGUNA",
            "PW19, 5   , 20000   , 50.01, 33 , 0, INCLUSION",
            "PW20, 5   , 29999.99, 50   , 33 , 0, INCLUSION",
            "PW21, 5   , 30000   , 50.01, 33 , 2, INCLUSION",
            "PW22, 6.49, 0       , 50   , 100, 3, FAMILIA_NUMEROSA",
            "PW23, 6.49, 14999.99, 0    , 33 , 0, INCLUSION",
            "PW24, 6.49, 15000   , 50.01, 32 , 2, NINGUNA",
            "PW25, 6.49, 19999.99, 50.01, 0  , 0, NINGUNA",
            "PW26, 6.49, 20000   , 0    , 100, 0, INCLUSION",
            "PW27, 6.49, 29999.99, 0    , 100, 0, INCLUSION",
            "PW28, 6.49, 30000   , 0    , 100, 0, INCLUSION",
            "PW29, 6.5 , 0       , 0    , 0  , 0, NINGUNA",
            "PW30, 6.5 , 14999.99, 50   , 32 , 2, NINGUNA",
            "PW31, 6.5 , 15000   , 50.01, 33 , 3, RESIDENCIA",
            "PW32, 6.5 , 19999.99, 0    , 100, 0, INCLUSION",
            "PW33, 6.5 , 20000   , 0    , 0  , 0, NINGUNA",
            "PW34, 6.5 , 29999.99, 0    , 0  , 0, NINGUNA",
            "PW35, 6.5 , 30000   , 0    , 0  , 0, NINGUNA",
            "PW36, 8.4 , 0       , 0    , 0  , 0, NINGUNA",
            "PW37, 8.4 , 14999.99, 50   , 32 , 2, NINGUNA",
            "PW38, 8.4 , 15000   , 50.01, 33 , 3, RESIDENCIA",
            "PW39, 8.4 , 19999.99, 0    , 100, 0, INCLUSION",
            "PW40, 8.4 , 20000   , 0    , 0  , 0, NINGUNA",
            "PW41, 8.4 , 29999.99, 0    , 0  , 0, NINGUNA",
            "PW42, 8.4 , 30000   , 0    , 0  , 0, NINGUNA",
            "PW43, 8.45, 0       , 0    , 0  , 0, NINGUNA",
            "PW44, 8.45, 14999.99, 50   , 32 , 2, NINGUNA",
            "PW45, 8.45, 15000   , 50.01, 33 , 3, INCLUSION",
            "PW46, 8.45, 19999.99, 0    , 100, 0, INCLUSION",
            "PW47, 8.45, 20000   , 0    , 0  , 0, NINGUNA",
            "PW48, 8.45, 29999.99, 0    , 0  , 0, NINGUNA",
            "PW49, 8.45, 30000   , 0    , 0  , 0, NINGUNA",
            "PW50, 8.5 , 0       , 0    , 0  , 0, EXCELENCIA",
            "PW51, 8.5 , 14999.99, 50   , 32 , 2, EXCELENCIA",
            "PW52, 8.5 , 15000   , 50.01, 33 , 3, EXCELENCIA",
            "PW53, 8.5 , 19999.99, 0    , 100, 0, EXCELENCIA",
            "PW54, 8.5 , 20000   , 0    , 0  , 0, EXCELENCIA",
            "PW55, 8.5 , 29999.99, 0    , 0  , 0, EXCELENCIA",
            "PW56, 8.5 , 30000   , 0    , 0  , 0, NINGUNA",
            "PW57, 10  , 0       , 0    , 0  , 0, EXCELENCIA",
            "PW58, 10  , 14999.99, 50   , 32 , 2, EXCELENCIA",
            "PW59, 10  , 15000   , 50.01, 33 , 3, EXCELENCIA",
            "PW60, 10  , 19999.99, 0    , 100, 0, EXCELENCIA",
            "PW61, 10  , 20000   , 0    , 0  , 0, EXCELENCIA",
            "PW62, 10  , 29999.99, 0    , 0  , 0, EXCELENCIA",
            "PW63, 10  , 30000   , 0    , 0  , 0, NINGUNA"
    })
    @DisplayName("Casos válidos PW1-PW63")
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
