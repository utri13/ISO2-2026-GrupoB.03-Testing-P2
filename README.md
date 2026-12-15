# ISO2-2026 – Testing – Problema 2 (Asignación de becas)

Paso 1 (implementación del programa) del segundo trabajo de ISO II.

## Estructura

| Paquete | Clase | Responsabilidad |
|---|---|---|
| `dominio` | `Estudiante` | Datos del estudiante, validados en el constructor |
| `dominio` | `DatosEstudianteInvalidosException` | Excepción para datos fuera de rango |
| `dominio` | `TipoBeca` | Tipos de beca posibles (incluye `NINGUNA`) |
| `dominio` | `AsignadorBecas` | Lógica de negocio: método `asignarBeca(Estudiante)` |
| `ui` | `Consola` | Lectura de teclado y escritura en pantalla |
| `ui` | `Main` | Punto de entrada por línea de comandos |

El dominio no depende de la interfaz de usuario.

## Reglas implementadas (tal cual el enunciado)

Se comprueban en este orden y se asigna la primera que se cumpla:

| Orden | Beca | Condiciones |
|---|---|---|
| 1 | Excelencia | nota ≥ 8,5 y renta < 30.000 € |
| 2 | Residencia | 6,5 ≤ nota ≤ 8,4, renta < 20.000 € y distancia > 50 km |
| 3 | Familia Numerosa | nota ≥ 5,0, renta < 15.000 € y hermanos ≥ 3 |
| 4 | Inclusión | discapacidad ≥ 33 % y nota ≥ 5,0 |

Si no se cumple ninguna regla se devuelve `TipoBeca.NINGUNA`.

## Suposiciones (ambigüedades del enunciado)

1. **Varias becas a la vez**: si un estudiante cumple más de una regla, se le asigna la primera
   en el orden en que aparecen en el enunciado (Excelencia, Residencia, Familia Numerosa, Inclusión).
2. **Notas entre 8,4 y 8,5** (p. ej. 8,45): se respetan los límites del enunciado, así que no
   cumplen ni Excelencia (≥ 8,5) ni Residencia (≤ 8,4).

## Validación de datos (lanza `DatosEstudianteInvalidosException`)

- Nota media fuera de [0, 10]
- Renta familiar o distancia negativas (o no numéricas)
- Grado de discapacidad fuera de [0, 100]
- Número de hermanos negativo

`asignarBeca(null)` lanza `IllegalArgumentException`.

## Uso

```bash
mvn compile exec:java     # ejecutar el programa
mvn test                  # tests + informes (Surefire y Jacoco)
```

- Informe de Surefire: `target/surefire-reports/`
- Informe de Jacoco: `target/site/jacoco/index.html`

## Pruebas (Paso 3 – Pareja 1: Carlos y Ana)

Casos diseñados por la pareja 3 (Roberto y Alejandro) en `ISO2-2026-GrupoB.03-Testing-P2`,
implementados en JUnit 5 en la rama `hotfix`.

| Clase de test | Apartado del documento | Ejecuciones |
|---|---|---|
| `AsignadorBecasEachUseTest` | 6. Each use (EU1-EU9, INV1-INV12, NUL) | 22 |
| `AsignadorBecasPairwiseTest` | 7. Pairwise (PW1-PW63, INV1-INV12, NUL) | 76 |
| `AsignadorBecasDecisionesTest` | 8. Cobertura de decisiones (DC1-DC6, S1-S5) | 12 |
| `AsignadorBecasMCDCTest` | 9. Cobertura MC/DC (D0-D4 y constructor) | 29 |
| `EstudianteTest` | Límites válidos, getters y `TipoBeca` | 13 |
| `ConsolaTest` | Interfaz: lectura de datos y errores de formato | 15 |
| `MainTest` | Integración del programa completo | 1 |
| **Total** | | **168** |

```bash
mvn clean test                 # ejecuta los tests y genera target/site/jacoco/index.html
mvn surefire-report:report     # informe HTML de Surefire en target/site/surefire-report.html
mvn clean verify               # además comprueba que la cobertura de líneas es >= 80 %
```
