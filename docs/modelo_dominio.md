# Modelo de dominio — SATE-UNIAJC

Modelo del código integrado en `95a111d`, paquete [model](../src/main/java/co/uniajc/sate/model). Las relaciones punteadas son referencias por identificador, no asociaciones JPA.

```mermaid
classDiagram
    class Estudiante {
        Long id
        String documento
        String nombre
        String programa
        String cohorte
        double porcentajeInasistencia
        double promedio
        String estadoAlerta
    }
    class Asistencia {
        Long id
        LocalDate fecha
        boolean presente
    }
    class Materia {
        Long id
        String nombre
    }
    class Alerta {
        Long id
        Long estudianteId
        String tipo
        String motivo
        LocalDateTime fecha
        boolean atendida
    }
    class Tutoria {
        Long id
        Long estudianteId
        String docente
        String tipo
        LocalDateTime fecha
        String estado
    }
    class Usuario {
        Long id
        String email
        String passwordHash
        String resetToken
        LocalDateTime resetTokenExpiry
    }
    class Rol {
        Long id
        String nombre
    }
    Estudiante "1" -- "0..*" Asistencia : registra
    Materia "1" -- "0..*" Asistencia : corresponde
    Rol "1" -- "0..*" Usuario : autoriza
    Alerta ..> Estudiante : estudianteId
    Tutoria ..> Estudiante : estudianteId
```

Asistencia tiene asociaciones ManyToOne con Estudiante y Materia; Usuario tiene ManyToOne con Rol. Alerta y Tutoria almacenan identificador y nombre del estudiante, sin relación JPA directa. El promedio está en Estudiante; no existe entidad Calificacion. Usuario y Estudiante son entidades independientes, sin asociación directa modelada.

Reglas: alerta roja por inasistencia >15 %, amarilla por promedio <3,0. La prioridad de estado global no elimina alertas independientes. Véase [clases](diagrama_clases.md) y [secuencia](secuencia.md).
