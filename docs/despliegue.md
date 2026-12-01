
# Diagrama de Despliegue UML — SATE-UNIAJC

## Sesión 12 — Ingeniería de Software I

**Proyecto:** SATE-UNIAJC — Sistema de Alertas Tempranas y Acompañamiento Estudiantil.

## 1. Objetivo

Representar los nodos de infraestructura involucrados en la ejecución y entrega del sistema SATE-UNIAJC.

Se distingue entre el entorno local actualmente utilizado y una arquitectura de staging propuesta para entrega continua.

## 2. Diagrama de despliegue

```mermaid
flowchart TB
    subgraph CLIENTE["Nodo cliente"]
        Navegador["Navegador web<br/>HTML / CSS / JavaScript"]
    end

    subgraph DEVOPS["Nodo CI/CD - GitHub Actions"]
        GitHub["Repositorio GitHub<br/>Rama master"]
        Runner["Runner Linux<br/>Java 25 + Maven"]
        Artefacto["Artefacto JAR<br/>SATE-UNIAJC"]
        GitHub --> Runner
        Runner -->|"Compilacion y pruebas"| Artefacto
    end

    subgraph LOCAL["Entorno local - Implementado"]
        Servidor["Servidor Spring Boot<br/>Java 25 - Puerto 8080"]
        H2[("Base de datos H2<br/>En memoria")]
        Servidor -->|"JPA / JDBC"| H2
    end

    subgraph STAGING["Entorno de staging - Propuesto"]
        AppCloud["Servidor de aplicacion<br/>Spring Boot + Java 25"]
        MySQL[("Base de datos MySQL<br/>Persistente")]
        AppCloud -->|"JPA / JDBC"| MySQL
    end

    Navegador -->|"HTTP / REST - entorno local"| Servidor
    Artefacto -.->|"Entrega futura"| AppCloud
    Navegador -.->|"HTTPS - cuando exista staging"| AppCloud
```

## 3. Descripción de nodos

### Nodo cliente

El usuario accede al sistema mediante un navegador web.

La interfaz está desarrollada con HTML, CSS y JavaScript.

### Nodo de aplicación

La aplicación utiliza Spring Boot 3.4.5 sobre Java 25.

Expone los controladores REST y ejecuta los servicios del sistema.

En desarrollo local utiliza el puerto 8080.

### Nodo de base de datos

Actualmente, la configuración local utiliza H2 en memoria.

El proyecto también cuenta con configuración alternativa para MySQL.

No se ha verificado todavía un servidor MySQL desplegado en producción o staging.

### Nodo CI/CD

GitHub Actions utiliza un runner Linux para descargar el código, configurar Java 25 y ejecutar las pruebas Maven.

El workflow de integración continua se encuentra en:

`.github/workflows/ci.yml`

El archivo [cd.yml](../.github/workflows/cd.yml) automatiza las pruebas, empaquetado, staging simulado y publicación del JAR. La ejecución remota debe confirmar el resultado de la simulación.

## 4. Entorno local implementado

El entorno actual permite:

- Ejecutar Spring Boot mediante Maven.
- Abrir la aplicación en http://localhost:8080.
- Utilizar H2 como base de datos en memoria.
- Ejecutar pruebas automatizadas con Java 25.
- Verificar la integración continua en GitHub Actions.

## 5. Entorno de staging propuesto

Como evolución del proyecto, se plantea:

- Alojar el servidor Spring Boot en un entorno de pruebas.
- Utilizar una base de datos persistente.
- Entregar el archivo JAR generado por Maven.
- Configurar variables de entorno y credenciales seguras.
- Proteger las comunicaciones externas mediante HTTPS.
- Verificar el despliegue mediante pruebas de disponibilidad.

Este entorno es una propuesta y no debe interpretarse como un despliegue real ya completado.

## 6. Evidencias

Repositorio:
https://github.com/darwinvf2765/SATE-UNIAJC

GitHub Actions:
https://github.com/darwinvf2765/SATE-UNIAJC/actions

## 7. Relación con la Sesión 12

El diagrama representa los nodos Cliente, CI/CD, Servidor de Aplicación y Base de Datos solicitados en la guía.

Se adaptó el ejemplo académico a Java 25 y la rama master, utilizados realmente por SATE-UNIAJC.

## 8. Staging simulado — Sesión 15

```mermaid
flowchart LR
    R[Runner GitHub Actions] --> J[JAR empaquetado]
    J --> S[Directorio temporal de staging]
    S --> A[Spring Boot en puerto 18080]
    A --> H[(H2 en memoria)]
    A --> C[Comprobación HTTP de index.html]
    C --> P[Publicación del artefacto]
```

El workflow CD arranca el JAR en un directorio temporal del runner, en la interfaz loopback, y verifica una respuesta HTTP exitosa de la página pública. Si no inicia o no responde, el job falla. Se termina el proceso al salir del paso. No se utilizan datos de producción ni se publica una aplicación en Internet. La prueba de disponibilidad no sustituye pruebas funcionales o de seguridad.
