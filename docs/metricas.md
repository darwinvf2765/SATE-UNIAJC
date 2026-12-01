# Métricas ágiles — SATE-UNIAJC

**Sesión 14 | Ingeniería de Software I | Corte III**

**Corte:** 30 de noviembre de 2026 (UTC). **Base técnica:** `95a111d`. Fuentes: [Issues](https://github.com/darwinvf2765/SATE-UNIAJC/issues?q=is%3Aissue), [Projects](https://github.com/users/darwinvf2765/projects/1), [PR #17](https://github.com/darwinvf2765/SATE-UNIAJC/pull/17), [Product Backlog](PRODUCT_BACKLOG.md) y [plan de pruebas](PLAN_PRUEBAS.md). Se excluyen los PR del conteo de Issues.

## 1. Situación observada

| Indicador | Resultado |
|---|---:|
| Issues registradas | 12 |
| Historias HU-01 a HU-07 cerradas | 7 |
| Tareas abiertas T-01 a T-05 (#7–#11) | 5 |
| Historias cerradas / Issues registradas | 58,33 % |
| Pruebas unitarias reportadas en sesión 13 | 37 |

El cierre de una Issue no acredita por sí solo el Definition of Done (DoD). HU-05 actualiza el promedio general; las notas individuales no se almacenan todavía. HU-02 devuelve un token por API, sin envío de correo verificado. Los cierres se registran tal como aparecen en GitHub, sin afirmar que estas historias cumplan íntegramente sus criterios.

## 2. Lead Time y Cycle Time

El Lead Time se mide desde el registro de la necesidad hasta la entrega. La guía admite la fusión del PR como fin académico. Como no existe despliegue productivo verificado ni un PR asociado inequívocamente a cada HU, se utiliza un indicador alternativo explícito: tiempo de creación a cierre de Issue. Todas las fechas están en UTC.

| Historia | Creación (UTC) | Cierre (UTC) | Tiempo registro–cierre |
|---|---|---|---|
| [HU-01 (#4)](https://github.com/darwinvf2765/SATE-UNIAJC/issues/4) | 2026-10-16 00:31:49 | 2026-10-18 21:30:14 | 2 d 20 h 58 min 25 s |
| [HU-02 (#5)](https://github.com/darwinvf2765/SATE-UNIAJC/issues/5) | 2026-10-16 00:33:24 | 2026-10-18 21:30:21 | 2 d 20 h 56 min 57 s |
| [HU-03 (#6)](https://github.com/darwinvf2765/SATE-UNIAJC/issues/6) | 2026-10-16 00:35:50 | 2026-10-18 21:30:25 | 2 d 20 h 54 min 35 s |
| [HU-04 (#13)](https://github.com/darwinvf2765/SATE-UNIAJC/issues/13) | 2026-11-14 21:19:09 | 2026-11-14 21:19:23 | 0 d 0 h 0 min 14 s |
| [HU-05 (#14)](https://github.com/darwinvf2765/SATE-UNIAJC/issues/14) | 2026-11-14 21:21:37 | 2026-11-14 21:21:48 | 0 d 0 h 0 min 11 s |
| [HU-06 (#15)](https://github.com/darwinvf2765/SATE-UNIAJC/issues/15) | 2026-11-14 21:25:53 | 2026-11-14 22:05:11 | 0 d 0 h 39 min 18 s |
| [HU-07 (#16)](https://github.com/darwinvf2765/SATE-UNIAJC/issues/16) | 2026-11-14 21:27:31 | 2026-11-14 21:27:41 | 0 d 0 h 0 min 10 s |

**Promedio registro–cierre:** 1,235 días naturales (7 HU). Los cierres en segundos indican registro retrospectivo, no desarrollo en segundos. El indicador no representa el Lead Time real de ingeniería.

El Cycle Time requiere la primera transición confirmada a In Progress y la finalización. Los historiales de las Issues contienen eventos de cambio de estado, pero la consulta disponible no devuelve el nombre de la columna. Por ello no es posible calcular Cycle Time por HU sin evidencia adicional de Projects.

Como dato independiente, el PR #17 fue abierto el 27/11/2026 a las 22:34:59 UTC y fusionado a las 23:12:24 UTC: **37 min 25 s de tiempo de revisión/integración**, no Cycle Time de una HU.

## 3. Throughput

Ventana de observación: 16/10/2026 a 30/11/2026 inclusive (46 días naturales UTC). Se cerraron 7 Issues y no se cerraron tareas T-01 a T-05.

- Throughput observado: 7 / 46 = **0,1522 Issues/día** (aprox. 1,07 Issues/semana).
- Octubre: 3 HU cerradas; noviembre: 4 HU cerradas.
- No se contabilizan commits ni PR como historias adicionales.

## 4. Velocity (Story Points)

| Grupo de cierre (no equivale a Sprint verificado) | HU | Puntos registrados en Issues |
|---|---|---:|
| Octubre | HU-01, HU-02, HU-03 | 2 + 3 + 5 = 10 |
| Noviembre | HU-04, HU-05, HU-06, HU-07 | Sin puntos visibles en descripción de Issues |

La velocidad oficial es la suma de puntos que cumplen DoD por iteración. El promedio requiere tres Sprints cerrados: (V1 + V2 + V3) / 3. No hay tres iteraciones con puntos y DoD confirmados en las fuentes disponibles. Los 10 puntos son puntos documentados asociados a historias cerradas, no velocidad certificada. No se sustituyen los campos de Projects por estimaciones inventadas.

## 5. Burnup y Burndown

Reconstrucción del registro de HU-01 a HU-07 por fechas de creación y cierre, en unidades de historias (no Story Points). El alcance es el conjunto de HU efectivamente registradas, no la totalidad del Product Backlog.

| Fecha UTC (fin del día) | Alcance registrado | Cerradas acumuladas | Restantes |
|---|---:|---:|---:|
| 16/10/2026 | 3 | 0 | 3 |
| 18/10/2026 | 3 | 3 | 0 |
| 14/11/2026 | 7 | 7 | 0 |
| 30/11/2026 | 7 | 7 | 0 |

![Burnup de HU registradas](metricas/burnup.svg)

![Trabajo restante de HU registradas](metricas/burndown.svg)

Los gráficos usan fechas de corte, no intervalos diarios de un Sprint. El alcance creció de 3 a 7 historias registradas; esto no demuestra por sí solo Scope Creep. El Burndown oficial necesita alcance inicial, puntos y fechas de la iteración.

## 6. WIP, Ley de Little y CFD

Se propone limitar a **2 tarjetas en progreso por desarrollador activo**, de acuerdo con la práctica del equipo; confirmar el límite total según capacidad. Las cinco tareas abiertas no equivalen a WIP: pueden estar en backlog o fuera del tablero.

Ley de Little: L = λ × W; tiempo medio W = WIP medio / Throughput, con límites del sistema y unidades coherentes y un flujo aproximadamente estable.

Ejemplo de la guía (simulación, no datos del equipo): 12 / 3 = 4 días; 4 / 3 ≈ 1,33 días si se mantiene el throughput. El resultado real del equipo requiere WIP medio histórico y un throughput del mismo sistema y periodo. Con el throughput observado no se calcula un Lead Time real sin ese WIP.

### Flujo acumulado de Issues por estado abierto/cerrado (aproximación)

| Fecha UTC (fin del día) | Registradas | Abiertas | Cerradas |
|---|---:|---:|---:|
| 16/10/2026 | 7 | 7 | 0 |
| 18/10/2026 | 8 | 5 | 3 |
| 14/11/2026 | 12 | 5 | 7 |
| 30/11/2026 | 12 | 5 | 7 |

![Flujo acumulado de Issues](metricas/flujo.svg)

La franja de abiertas no distingue To Do, In Progress o In Review; no permite identificar cuellos de botella de una columna. No es el CFD oficial de Projects. Las tareas retiradas del tablero siguen siendo Issues abiertas; no se reinterpretan como trabajo terminado.

## 7. Evidencia de GitHub Projects

El 30/11/2026 (hora Colombia) se verificó en la interfaz de Insights el gráfico [Flujo acumulado - SATE-UNIAJC](https://github.com/users/darwinvf2765/projects/1/insights/2?period=max), con Layout = Stacked area, X-axis = Time, Y-axis = Count of items y periodo Max, sin filtro adicional.

| Fecha | Completed | Open |
|---|---:|---:|
| 16/10/2026 | 0 | 3 |
| 18/10/2026 | 3 | 0 |
| 14/11/2026 | 7 | 0 |
| Último punto visible | 7 | 0 |

La leyenda identifica Completed (morado) y Open (verde). La captura revisada confirma la evolución de 3 a 7 elementos completados del tablero; no se publica la captura de la interfaz privada. El gráfico nativo no permite agrupar por Status al seleccionar Time, por lo cual no identifica las franjas To Do, In Progress e In Review y no permite estimar WIP histórico por columna. Los cinco Issues de tareas abiertos del repositorio no forman parte del conjunto de siete elementos mostrado; no se cuentan como completados. El vínculo al gráfico requiere acceso al proyecto.

En la interfaz examinada no apareció Iteration en el selector del eje X; Size aparece como campo de selección y no se confirmó un campo numérico de Story Points. Se conserva la estimación de 10 SP documentada en las Issues HU-01 a HU-03. Queda pendiente validar iteraciones, puntos y DoD, así como las fechas de transición a In Progress. Crear estos campos a futuro no reconstruye el historial que no se registró.

## 8. Conclusión

La trazabilidad de las Issues permite medir cierre y volumen entregado administrativamente. Se dispone de evidencia nativa de flujo abierto/completado en Projects. La velocidad de tres Sprints, el Cycle Time y el CFD por columnas siguen sin datos suficientes para su cálculo completo. Se recomienda mantener actualizados los cambios de estado durante el desarrollo y no registrar retrospectivamente historias ya terminadas.

Ver [modelos SDLC y DevOps](SDLC_DEVOPS.md).
