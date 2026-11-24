package es.uclm.iso2.becas.dominio;

/**
 * Lógica de negocio: decide qué beca corresponde a un estudiante.
 *
 * Las reglas se comprueban en el mismo orden en el que aparecen en el enunciado
 * y se asigna la primera que se cumpla:
 *  1. Excelencia:       nota >= 8,5 y renta < 30.000
 *  2. Residencia:       nota entre 6,5 y 8,4, renta < 20.000 y distancia > 50 km
 *  3. Familia Numerosa: nota >= 5,0, renta < 15.000 y hermanos >= 3
 *  4. Inclusión:        discapacidad >= 33 y nota >= 5,0
 * Si no se cumple ninguna se devuelve TipoBeca.NINGUNA.
 */
public class AsignadorBecas {

    public TipoBeca asignarBeca(Estudiante estudiante) {
        if (estudiante == null) {
            throw new IllegalArgumentException("El estudiante no puede ser nulo");
        }

        double nota = estudiante.getNotaMedia();
        double renta = estudiante.getRentaFamiliar();
        double distancia = estudiante.getDistanciaKm();
        int discapacidad = estudiante.getGradoDiscapacidad();
        int hermanos = estudiante.getNumHermanos();

        if (nota >= 8.5 && renta < 30000) {
            return TipoBeca.EXCELENCIA;
        } else if (nota >= 6.5 && nota <= 8.4 && renta < 20000 && distancia > 50) {
            return TipoBeca.RESIDENCIA;
        } else if (nota >= 5.0 && renta < 15000 && hermanos >= 3) {
            return TipoBeca.FAMILIA_NUMEROSA;
        } else if (discapacidad >= 33 && nota >= 5.0) {
            return TipoBeca.INCLUSION;
        } else {
            return TipoBeca.NINGUNA;
        }
    }
}
