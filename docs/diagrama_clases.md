# Diagrama general de clases — SATE-UNIAJC

Vista de dependencias principales del código Java en `co.uniajc.sate`, sin repetir getters ni métodos accesorios. Complementa el [modelo de dominio](modelo_dominio.md).

```mermaid
classDiagram
    class EstudianteController
    class AsistenciaController
    class AlertaController
    class DashboardController
    class AuthController
    class TutoriaController
    class EstudianteService
    class AsistenciaService
    class AlertaService
    class DashboardService
    class AuthService
    class JwtService
    class EstudianteRepository {
        <<interface>>
        findAll()
        findById(id)
        save(estudiante)
        findByCohorte(cohorte)
    }
    class EstudianteRepositoryImpl
    class EstudianteJpaRepository {
        <<interface>>
    }
    class AsistenciaRepository {
        <<interface>>
    }
    class MateriaRepository {
        <<interface>>
    }
    class AlertaRepository {
        <<interface>>
    }
    class TutoriaRepository {
        <<interface>>
    }
    class UsuarioRepository {
        <<interface>>
    }
    class EvaluadorAlerta {
        <<interface>>
        evaluar(estudiante)
    }
    class EvaluadorInasistencia
    class EvaluadorPromedio
    class NotificacionService {
        <<interface>>
    }
    class NotificacionSistemaService
    class AlertaFactory
    class DashboardResponse
    EstudianteController --> EstudianteService
    AsistenciaController --> AsistenciaService
    AsistenciaController --> EstudianteRepository
    AsistenciaController --> MateriaRepository
    AlertaController --> AlertaService
    AlertaController --> AlertaRepository
    DashboardController --> DashboardService
    AuthController --> AuthService
    AuthController --> JwtService
    TutoriaController --> TutoriaRepository
    TutoriaController --> EstudianteRepository
    AuthService --> UsuarioRepository
    EstudianteService --> EstudianteRepository
    EstudianteService --> AlertaService
    AsistenciaService --> AsistenciaRepository
    AsistenciaService --> EstudianteRepository
    AsistenciaService --> AlertaService
    DashboardService --> EstudianteRepository
    DashboardService --> TutoriaRepository
    DashboardService --> AlertaRepository
    DashboardService ..> DashboardResponse
    EstudianteRepositoryImpl ..|> EstudianteRepository
    EstudianteRepositoryImpl --> EstudianteJpaRepository
    AlertaService --> EstudianteRepository
    AlertaService --> AlertaRepository
    AlertaService --> EvaluadorAlerta
    AlertaService --> NotificacionService
    EvaluadorInasistencia ..|> EvaluadorAlerta
    EvaluadorPromedio ..|> EvaluadorAlerta
    NotificacionSistemaService ..|> NotificacionService
    NotificacionSistemaService --> AlertaRepository
    NotificacionSistemaService --> AlertaFactory
```

## Diagramas detallados existentes

- [Arquitectura MVC, Repository y Factory](diagramas/ARQUITECTURA_MVC.md).
- [HU-04 — asistencia](diagramas/CLASES_HU04.md).
- [HU-05 — registro académico](diagramas/CLASES_HU05.md).
- [Secuencia de alertas](secuencia.md).
- [ADR-0001](adr/0001-patron-mvc.md) y [ADR-0002](adr/0002-patrones-gof.md).

Los accesos directos a persistencia que aún existen en controladores se documentan como deuda técnica; el diagrama no los sustituye por servicios inexistentes.
