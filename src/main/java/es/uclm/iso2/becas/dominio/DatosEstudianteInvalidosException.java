package es.uclm.iso2.becas.dominio;

/**
 * Se lanza cuando alguno de los datos del estudiante está fuera de su rango válido.
 */
public class DatosEstudianteInvalidosException extends Exception {

    private static final long serialVersionUID = 1L;

    public DatosEstudianteInvalidosException(String mensaje) {
        super(mensaje);
    }
}
