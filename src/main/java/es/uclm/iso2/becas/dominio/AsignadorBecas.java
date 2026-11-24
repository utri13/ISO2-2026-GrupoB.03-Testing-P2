package es.uclm.iso2.becas.dominio;

/**
 * Lógica de negocio: decide qué beca corresponde a un estudiante.
 *
 * Suposiciones tomadas ante las ambigüedades del enunciado:
 *  - La Beca de Residencia cubre notas en el intervalo [6,5 ; 8,5), para no dejar
 *    sin beca las notas entre 8,4 y 8,5.
 *  - Si un estudiante cumple varias becas, se le asigna una sola según esta prioridad:
 *    Excelencia > Residencia > Inclusión > Familia Numerosa.
 *  - El número de hermanos no incluye al propio estudiante.
 *  - Si no cumple ninguna beca se devuelve TipoBeca.NINGUNA (no es un error).
 */
public class AsignadorBecas {

    public static final double NOTA_EXCELENCIA = 8.5;
    public static final double RENTA_MAX_EXCELENCIA = 30000;

    public static final double NOTA_MIN_RESIDENCIA = 6.5;
    public static final double RENTA_MAX_RESIDENCIA = 20000;
    public static final double DISTANCIA_MIN_RESIDENCIA = 50;

    public static final double NOTA_MINIMA_BECA = 5.0;
    public static final int DISCAPACIDAD_MIN_INCLUSION = 33;

    public static final double RENTA_MAX_FAMILIA_NUMEROSA = 15000;
    public static final int HERMANOS_MIN_FAMILIA_NUMEROSA = 3;

    public TipoBeca asignarBeca(Estudiante estudiante) {
        if (estudiante == null) {
            throw new IllegalArgumentException("El estudiante no puede ser nulo");
        }

        double nota = estudiante.getNotaMedia();
        double renta = estudiante.getRentaFamiliar();

        if (nota >= NOTA_EXCELENCIA && renta < RENTA_MAX_EXCELENCIA) {
            return TipoBeca.EXCELENCIA;
        }
        if (nota >= NOTA_MIN_RESIDENCIA && nota < NOTA_EXCELENCIA
                && renta < RENTA_MAX_RESIDENCIA
                && estudiante.getDistanciaKm() > DISTANCIA_MIN_RESIDENCIA) {
            return TipoBeca.RESIDENCIA;
        }
        if (estudiante.getGradoDiscapacidad() >= DISCAPACIDAD_MIN_INCLUSION
                && nota >= NOTA_MINIMA_BECA) {
            return TipoBeca.INCLUSION;
        }
        if (nota >= NOTA_MINIMA_BECA && renta < RENTA_MAX_FAMILIA_NUMEROSA
                && estudiante.getNumHermanos() >= HERMANOS_MIN_FAMILIA_NUMEROSA) {
            return TipoBeca.FAMILIA_NUMEROSA;
        }
        return TipoBeca.NINGUNA;
    }
}
