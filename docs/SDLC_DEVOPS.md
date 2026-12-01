# Modelos SDLC, escalamiento ágil y DevOps — Sesiones 14 y 15

## 1. Modelos de proceso

| Criterio | Cascada | Incremental | Espiral | Ágil |
|---|---|---|---|---|
| Requisitos | Definidos al inicio | Por bloques | Evolucionan según riesgos | Backlog refinado |
| Entregas | Al final | Incrementos operativos | Prototipos iterativos | Incrementos por Sprint |
| Cambios | Costosos en fases tardías | En incrementos posteriores | Guiados por riesgo | Adaptación y priorización |
| Enfoque | Control de fases | Valor gradual | Mitigación de riesgos | Valor y retroalimentación |

SATE utiliza Scrum con un tablero Kanban (Scrumban): permite entregar módulos de autenticación, asistencia y alertas gradualmente, revisar requisitos con el Product Owner y limitar el trabajo simultáneo. No se afirma que se hayan cumplido todas las ceremonias o mediciones históricas.

## 2. Escalamiento ágil

| Marco | Enfoque | Aplicación potencial |
|---|---|---|
| SAFe | Coordinación empresarial y PI Planning | Varios equipos y programas institucionales |
| LeSS | Scrum a escala, backlog común | Varios equipos sobre un producto |
| Nexus | Integración de 3 a 9 equipos | Coordinar dependencias e incrementos |

El equipo de tres integrantes no necesita adoptar un marco de escalamiento. Se conserva Scrum/Kanban y se consideraría otro modelo si aumenta el número de equipos.

## 3. Cultura DevOps (CAMS)

| Pilar | Evidencia en SATE | Limitación o siguiente acción |
|---|---|---|
| Culture | Acta Scrum, colaboración y revisión [PR #17](https://github.com/darwinvf2765/SATE-UNIAJC/pull/17) | Responsabilidad compartida y DoD explícito |
| Automation | [CI](../.github/workflows/ci.yml), [CD](../.github/workflows/cd.yml), Maven, JUnit 5 | Staging real pendiente |
| Measurement | [Métricas](metricas.md), [CI anterior](https://github.com/darwinvf2765/SATE-UNIAJC/actions/runs/46081164227), [CD anterior](https://github.com/darwinvf2765/SATE-UNIAJC/actions/runs/46081164187), 37 pruebas reportadas | Completar datos históricos y monitorización de producción |
| Sharing | [Índice documental](README_DOCUMENTOS.md), ADR, retrospectiva y repositorio compartido | Revisar cambios y socializar aprendizajes |

## 4. Clean Code y revisión cruzada

La Sesión 13 separó controladores de servicios en Estudiante y Dashboard, centralizó la creación de alertas, usa Optional en Repository y evaluadores y mantuvo pruebas independientes con Mockito. Esto mejora la mantenibilidad según ISO/IEC 25010; no es una certificación ni un porcentaje de cobertura.

- Nombres: EstudianteService, EvaluadorInasistencia y crearAlerta indican su propósito.
- SRP: DashboardService calcula indicadores; DashboardResponse representa la salida.
- DRY/KISS: AlertaFactory concentra la construcción; no se agregan jerarquías innecesarias.
- Excepciones: EstudianteNoEncontradoException identifica el caso de ausencia y Spring MVC lo traduce a HTTP 404. El filtro JWT limita la captura a JwtException e IllegalArgumentException, sin silenciar fallos inesperados. Se actualiza la prueba de estudiante inexistente y se agregan dos pruebas del filtro. La ejecución remota debe confirmar los resultados.
- AAA: preparar dependencias y datos, ejecutar método, comprobar resultados e interacciones. Véanse las pruebas existentes y el [plan](PLAN_PRUEBAS.md).

La [plantilla de PR](../.github/pull_request_template.md) incorpora los cinco controles de la guía. El revisor debe comprobarlos antes de aprobar, no marcarlos automáticamente.

## 5. Evidencia de calidad

- [Evidencias de la Sesión 13](EVIDENCIAS_SESION_13.md): 37 pruebas aprobadas localmente y 10 verificaciones funcionales reportadas.
- [Deuda técnica](DEUDA_TECNICA.md): alcance parcial de HU-05, seguridad y otras mejoras pendientes.
- [Diagrama de despliegue](despliegue.md): diferencia entre entrega simulada y producción.
