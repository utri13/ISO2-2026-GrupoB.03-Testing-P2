package es.uclm.iso2.becas.ui;

import es.uclm.iso2.becas.dominio.AsignadorBecas;
import es.uclm.iso2.becas.dominio.DatosEstudianteInvalidosException;
import es.uclm.iso2.becas.dominio.Estudiante;
import es.uclm.iso2.becas.dominio.TipoBeca;

/**
 * Punto de entrada del programa. Solo se encarga de pedir los datos y mostrar el resultado;
 * la decisión la toma AsignadorBecas (capa de dominio).
 */
public class Main {

    public static void main(String[] args) {
        Consola consola = new Consola(System.in, System.out);
        AsignadorBecas asignador = new AsignadorBecas();

        consola.escribir("=== Asignación de becas universitarias ===");
        boolean continuar = true;
        while (continuar) {
            double nota = consola.leerDouble("Nota media (0-10): ");
            double renta = consola.leerDouble("Renta familiar (€): ");
            double distancia = consola.leerDouble("Distancia al campus (km): ");
            int discapacidad = consola.leerEntero("Grado de discapacidad (%): ");
            int hermanos = consola.leerEntero("Número de hermanos: ");

            try {
                Estudiante estudiante = new Estudiante(nota, renta, distancia, discapacidad, hermanos);
                TipoBeca beca = asignador.asignarBeca(estudiante);
                consola.escribir("Resultado: " + beca.getNombre() + " - " + beca.getDescripcion());
            } catch (DatosEstudianteInvalidosException e) {
                consola.escribir("Error en los datos: " + e.getMessage());
            }

            continuar = consola.leerSiNo("¿Evaluar otro estudiante? (s/n): ");
        }
        consola.escribir("Fin del programa.");
    }
}
