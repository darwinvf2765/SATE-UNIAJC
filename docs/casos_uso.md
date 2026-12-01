# Casos de uso y criterios de aceptación — SATE-UNIAJC

**Fuente:** [Issues oficiales](https://github.com/darwinvf2765/SATE-UNIAJC/issues) y [Product Backlog](PRODUCT_BACKLOG.md). Los escenarios son criterios de aceptación, no una certificación de su ejecución.

| HU | Actor | Dado (Given) | Cuando (When) | Entonces (Then) |
|---|---|---|---|---|
| [HU-01](https://github.com/darwinvf2765/SATE-UNIAJC/issues/4) | Usuario | Credenciales válidas / inválidas | Inicia sesión | Obtiene token y rol / se rechaza el acceso |
| [HU-02](https://github.com/darwinvf2765/SATE-UNIAJC/issues/5) | Usuario | Cuenta registrada / token inválido o vencido | Solicita recuperación / restablece contraseña | Recibe token temporal / se rechaza el token inválido |
| [HU-03](https://github.com/darwinvf2765/SATE-UNIAJC/issues/6) | Administrador / usuario | Usuario con o sin permiso | Intenta acceder a una ruta | Permite o deniega según rol |
| [HU-04](https://github.com/darwinvf2765/SATE-UNIAJC/issues/13) | Docente | Estudiante, materia y fecha válidos | Registra asistencia | Persiste el registro y recalcula inasistencia; rechaza datos obligatorios ausentes |
| [HU-05](https://github.com/darwinvf2765/SATE-UNIAJC/issues/14) | Docente | Estudiante seleccionado | Registra una nota entre 0 y 5 | Actualiza información académica y evalúa riesgo; rechaza valores fuera de rango |
| [HU-06](https://github.com/darwinvf2765/SATE-UNIAJC/issues/15) | Director | Inasistencia superior a 15 % | Evalúa reglas | Genera alerta roja; al 15 % exacto no genera |
| [HU-07](https://github.com/darwinvf2765/SATE-UNIAJC/issues/16) | Director | Promedio inferior a 3,0 | Evalúa reglas | Genera alerta amarilla; a 3,0 exacto no genera |

### Escenarios complementarios de alertas

- Dado que las dos condiciones se cumplen, cuando se evalúa al estudiante, entonces se crean alertas independientes y el estado global prioriza ROJA.
- Dada una alerta pendiente del mismo tipo, cuando se repite la evaluación, entonces no se duplica.
- Dada una alerta registrada, cuando se consulta el módulo de alertas, entonces se muestran estudiante, tipo, motivo y fecha.

### Diagrama de actividades — registro académico y alertas

```mermaid
flowchart TD
    A([Inicio]) --> B[Autenticación]
    B --> C{Credenciales válidas}
    C -- No --> D[Rechazar acceso]
    C -- Sí --> E[Seleccionar estudiante]
    E --> F{Operación}
    F -- Asistencia --> G[Registrar asistencia y recalcular porcentaje]
    F -- Registro académico --> H[Actualizar promedio e inasistencia]
    G --> I[Evaluar reglas independientes]
    H --> I
    I --> J{Hay riesgo}
    J -- Sí --> K[Comprobar alerta pendiente por tipo]
    K --> L{Existe alerta}
    L -- No --> M[Crear y guardar alerta]
    L -- Sí --> N[Conservar alerta existente]
    J -- No --> O[Actualizar estado global]
    M --> O
    N --> O
    O --> P([Fin])
    D --> P
```

## Alcance implementado y límites

HU-02: la API devuelve el token de recuperación, no se ha comprobado correo automático. HU-03: hay restricciones por rol en rutas de asistencia, alertas y dashboard; no se acredita una interfaz administrativa integral de permisos. HU-05: se actualiza el promedio general, no notas individuales por materia. Tutorías y dashboard cuentan con operaciones de consulta y seguimiento; no se acredita exportación PDF/Excel ni todos los permisos de HU-08 a HU-10. Véase [deuda técnica](DEUDA_TECNICA.md) y [plan de pruebas](PLAN_PRUEBAS.md).
