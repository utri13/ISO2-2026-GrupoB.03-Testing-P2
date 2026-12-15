package es.uclm.iso2.becas.dominio;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * Apartado 9 del documento de la pareja 3: cobertura MC/DC.
 * asignarBeca: 15 casos (D1: 3, D2: 5, D3: 4, D4: 3) + null = 16.
 * Constructor: 1 válido + 12 inválidos (INV1-INV12) = 13. Total 29
 * (el documento habla de 28; el valor válido del constructor se cuenta aquí aparte).
 * Los datos que no aparecen en las tablas valen 0 (en D4 la renta es 40000).
 */
@DisplayName("Cobertura MC/DC (29 casos)")
class AsignadorBecasMCDCTest {

    private final AsignadorBecas asignador = new AsignadorBecas();

    private void comprobar(String caso, double nota, double renta, double distancia,
                           int discapacidad, int hermanos, TipoBeca esperado) {
        Estudiante e = DatosPrueba.estudiante(nota, renta, distancia, discapacidad, hermanos);
        assertEquals(esperado, asignador.asignarBeca(e), caso);
    }

    @Nested
    @DisplayName("D1: A = nota >= 8.5, B = renta < 30000")
    class D1 {
        @ParameterizedTest(name = "{0} -> {3}")
        @CsvSource({
                "A=T B=T -> T, 9,    25000, EXCELENCIA",
                "A=F B=T -> F, 8.49, 25000, NINGUNA",
                "A=T B=F -> F, 9,    30000, NINGUNA"
        })
        void d1(String caso, double nota, double renta, TipoBeca esperado) {
            comprobar("D1 " + caso, nota, renta, 0, 0, 0, esperado);
        }
    }

    @Nested
    @DisplayName("D2: A = nota >= 6.5, B = nota <= 8.4, C = renta < 20000, D = distancia > 50")
    class D2 {
        @ParameterizedTest(name = "{0} -> {4}")
        @CsvSource({
                "A=T B=T C=T D=T -> T, 7.5,  10000, 60, RESIDENCIA",
                "A=F B=T C=T D=T -> F, 6.49, 10000, 60, NINGUNA",
                "A=T B=F C=T D=T -> F, 8.45, 10000, 60, NINGUNA",
                "A=T B=T C=F D=T -> F, 7.5,  20000, 60, NINGUNA",
                "A=T B=T C=T D=F -> F, 7.5,  10000, 50, NINGUNA"
        })
        void d2(String caso, double nota, double renta, double distancia, TipoBeca esperado) {
            comprobar("D2 " + caso, nota, renta, distancia, 0, 0, esperado);
        }
    }

    @Nested
    @DisplayName("D3: A = nota >= 5, B = renta < 15000, C = hermanos >= 3")
    class D3 {
        @ParameterizedTest(name = "{0} -> {4}")
        @CsvSource({
                "A=T B=T C=T -> T, 6,    10000, 3, FAMILIA_NUMEROSA",
                "A=F B=T C=T -> F, 4.99, 10000, 3, NINGUNA",
                "A=T B=F C=T -> F, 6,    15000, 3, NINGUNA",
                "A=T B=T C=F -> F, 6,    10000, 2, NINGUNA"
        })
        void d3(String caso, double nota, double renta, int hermanos, TipoBeca esperado) {
            comprobar("D3 " + caso, nota, renta, 0, 0, hermanos, esperado);
        }
    }

    @Nested
    @DisplayName("D4: A = discapacidad >= 33, B = nota >= 5 (renta 40000)")
    class D4 {
        @ParameterizedTest(name = "{0} -> {3}")
        @CsvSource({
                "A=T B=T -> T, 33, 6,    INCLUSION",
                "A=F B=T -> F, 32, 6,    NINGUNA",
                "A=T B=F -> F, 33, 4.99, NINGUNA"
        })
        void d4(String caso, int discapacidad, double nota, TipoBeca esperado) {
            comprobar("D4 " + caso, nota, 40000, 0, discapacidad, 0, esperado);
        }
    }

    @Nested
    @DisplayName("D0: estudiante == null")
    class D0 {
        @Test
        @DisplayName("D0 = T -> IllegalArgumentException (D0 = F lo cubre cualquier caso válido)")
        void d0() {
            assertThrows(IllegalArgumentException.class, () -> asignador.asignarBeca(null));
        }
    }

    @Nested
    @DisplayName("Constructor: condiciones unidas con ||")
    class Constructor {
        @Test
        @DisplayName("Todas las condiciones a F (datos válidos)")
        void todasFalse() {
            assertDoesNotThrow(() -> new Estudiante(9, 25000, 0, 0, 0));
        }

        @ParameterizedTest(name = "{0}")
        @MethodSource("es.uclm.iso2.becas.dominio.DatosPrueba#invalidos")
        @DisplayName("Una condición a T cada vez (INV1-INV12)")
        void unaCondicionTrue(String caso, double nota, double renta, double distancia,
                              int discapacidad, int hermanos) {
            assertThrows(DatosEstudianteInvalidosException.class,
                    () -> new Estudiante(nota, renta, distancia, discapacidad, hermanos), caso);
        }
    }
}
