# ADR-0002: Repository y Factory

- **Proyecto:** SATE-UNIAJC.
- **Fecha de registro:** 30/11/2026.
- **Estado:** Implementado e integrado en `master` mediante [PR #17](https://github.com/darwinvf2765/SATE-UNIAJC/pull/17); este registro complementa ADR-0001 y queda sujeto a revisión documental.
- **Base:** `95a111d`.

## Contexto

El acceso a datos y la construcción de alertas estaban acoplados a otros componentes. Se buscó reducir dependencias de infraestructura y concentrar la creación de alertas sin introducir jerarquías innecesarias.

## Decisión

1. Repository: `persistence.EstudianteRepository` define findAll, findById (Optional), save y findByCohorte. `EstudianteRepositoryImpl` delega a `EstudianteJpaRepository` (Spring Data JPA). Los servicios dependen del contrato, no de la implementación JPA.
2. Factory: `service.factory.AlertaFactory` recibe Estudiante y ResultadoEvaluacion; construye Alerta con su tipo, motivo, fecha y estado no atendido. `NotificacionSistemaService` verifica si existe una alerta pendiente del mismo tipo antes de construir y guardar otra.

Repository es un patrón de acceso a datos, no un patrón GoF clásico. La Factory implementada es una fábrica simple, no una jerarquía formal Factory Method. Se conserva la denominación solicitada por la guía académica.

```mermaid
flowchart LR
    S[EstudianteService] --> R[EstudianteRepository]
    I[EstudianteRepositoryImpl] -. implementa .-> R
    I --> J[EstudianteJpaRepository]
    N[NotificacionSistemaService] --> F[AlertaFactory]
    F --> A[Alerta]
    N --> AR[AlertaRepository]
```

## Alternativas y consecuencias

- Usar JPA directamente en servicios: menos clases, pero mayor acoplamiento; se mantiene en otros repositorios hasta justificar una abstracción.
- Construir alertas dentro del notificador: menos archivos, pero mezcla responsabilidades.
- Fábricas por tipo o Abstract Factory: no justificadas mientras una entidad Alerta sea suficiente (YAGNI/KISS).

La solución mejora la separación, la prueba aislada y la extensión de reglas. Introduce clases adicionales y no resuelve por sí sola la concurrencia en la comprobación de duplicados.

## Evidencia

[Pruebas Repository](../../src/test/java/co/uniajc/sate/persistence/EstudianteRepositoryImplTest.java), [Factory](../../src/test/java/co/uniajc/sate/service/factory/AlertaFactoryTest.java), [notificación](../../src/test/java/co/uniajc/sate/service/notificacion/NotificacionSistemaServiceTest.java). [CI de integración](https://github.com/darwinvf2765/SATE-UNIAJC/actions/runs/46081164227) y [CD](https://github.com/darwinvf2765/SATE-UNIAJC/actions/runs/46081164187) exitosos para la base. Véanse [ADR-0001](0001-patron-mvc.md) y [deuda técnica](../DEUDA_TECNICA.md).
