package es.uclm.iso2.becas.dominio;

/**
 * Tipos de beca que puede recibir un estudiante.
 * NINGUNA se usa cuando el estudiante no cumple los requisitos de ninguna beca.
 */
public enum TipoBeca {

    EXCELENCIA("Beca de Excelencia", "Exención total de tasas más dotación de 1.000 €"),
    RESIDENCIA("Beca de Residencia", "Exención total más ayuda de alojamiento"),
    INCLUSION("Beca de Inclusión", "Exención total más dotación de apoyo tecnológico"),
    FAMILIA_NUMEROSA("Beca de Familia Numerosa", "Exención total de tasas"),
    NINGUNA("Sin beca", "El estudiante no cumple los requisitos de ninguna beca");

    private final String nombre;
    private final String descripcion;

    TipoBeca(String nombre, String descripcion) {
        this.nombre = nombre;
        this.descripcion = descripcion;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }
}
