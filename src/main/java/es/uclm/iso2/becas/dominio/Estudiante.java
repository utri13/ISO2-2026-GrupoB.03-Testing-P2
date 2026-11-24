package es.uclm.iso2.becas.dominio;

/**
 * Datos de un estudiante necesarios para asignarle una beca.
 * Los datos se validan al construir el objeto (a través de los setters privados),
 * de modo que nunca puede existir un Estudiante con datos inválidos.
 */
public class Estudiante {

    public static final double NOTA_MINIMA = 0.0;
    public static final double NOTA_MAXIMA = 10.0;
    public static final int DISCAPACIDAD_MINIMA = 0;
    public static final int DISCAPACIDAD_MAXIMA = 100;

    private double notaMedia;
    private double rentaFamiliar;
    private double distanciaKm;
    private int gradoDiscapacidad;
    private int numHermanos;

    public Estudiante(double notaMedia, double rentaFamiliar, double distanciaKm,
                      int gradoDiscapacidad, int numHermanos) throws DatosEstudianteInvalidosException {
        setNotaMedia(notaMedia);
        setRentaFamiliar(rentaFamiliar);
        setDistanciaKm(distanciaKm);
        setGradoDiscapacidad(gradoDiscapacidad);
        setNumHermanos(numHermanos);
    }

    private void setNotaMedia(double notaMedia) throws DatosEstudianteInvalidosException {
        if (Double.isNaN(notaMedia) || notaMedia < NOTA_MINIMA || notaMedia > NOTA_MAXIMA) {
            throw new DatosEstudianteInvalidosException(
                    "La nota media debe estar entre " + NOTA_MINIMA + " y " + NOTA_MAXIMA);
        }
        this.notaMedia = notaMedia;
    }

    private void setRentaFamiliar(double rentaFamiliar) throws DatosEstudianteInvalidosException {
        if (Double.isNaN(rentaFamiliar) || Double.isInfinite(rentaFamiliar) || rentaFamiliar < 0) {
            throw new DatosEstudianteInvalidosException("La renta familiar no puede ser negativa");
        }
        this.rentaFamiliar = rentaFamiliar;
    }

    private void setDistanciaKm(double distanciaKm) throws DatosEstudianteInvalidosException {
        if (Double.isNaN(distanciaKm) || Double.isInfinite(distanciaKm) || distanciaKm < 0) {
            throw new DatosEstudianteInvalidosException("La distancia al campus no puede ser negativa");
        }
        this.distanciaKm = distanciaKm;
    }

    private void setGradoDiscapacidad(int gradoDiscapacidad) throws DatosEstudianteInvalidosException {
        if (gradoDiscapacidad < DISCAPACIDAD_MINIMA || gradoDiscapacidad > DISCAPACIDAD_MAXIMA) {
            throw new DatosEstudianteInvalidosException(
                    "El grado de discapacidad debe estar entre " + DISCAPACIDAD_MINIMA
                    + " y " + DISCAPACIDAD_MAXIMA);
        }
        this.gradoDiscapacidad = gradoDiscapacidad;
    }

    private void setNumHermanos(int numHermanos) throws DatosEstudianteInvalidosException {
        if (numHermanos < 0) {
            throw new DatosEstudianteInvalidosException("El número de hermanos no puede ser negativo");
        }
        this.numHermanos = numHermanos;
    }

    public double getNotaMedia() {
        return notaMedia;
    }

    public double getRentaFamiliar() {
        return rentaFamiliar;
    }

    public double getDistanciaKm() {
        return distanciaKm;
    }

    public int getGradoDiscapacidad() {
        return gradoDiscapacidad;
    }

    public int getNumHermanos() {
        return numHermanos;
    }
}
