# Optimización de uso de recursos en componentes de IA

El sistema de IA de una empresa fintech necesita optimizar el uso de recursos para mejorar la eficiencia y reducir costos. Los componentes de IA incluyen agentes que interactúan con diferentes servicios y APIs. El objetivo es aplicar prácticas y estrategias que optimicen el uso de estos recursos.

## Informacion General

| Campo | Valor |
|-------|-------|
| **Tema** | Optimización de componentes IA |
| **Nivel** | advanced-l2 |
| **Tipo** | practical |
| **Tiempo estimado** | 15 horas |

## Stack

- **Lenguaje:** Java
- **Framework:** Spring Boot 3.5
- **Version:** Java 21

## Fases del Reto

### Fase 0: Configuración del Proyecto

**Objetivo:** Tener el proyecto base del reto funcionando en tu máquina: clonar el repositorio, instalar las herramientas y verificar que compila y arranca antes de empezar a practicar.

**Tiempo estimado:** 15-30 minutos

**Instrucciones:**

- Instala las herramientas para ejecutar el proyecto: JDK 17+ y Maven 3.9+.
- Clona el repositorio del reto (el enlace viene en la entrega del reto y en la sección "Repositorio del Proyecto" del PDF) y ábrelo en tu IDE.
- Instala las dependencias y compila ejecutando `mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package` en la raíz del repositorio.
- Confirma que el comando termina sin errores: el proyecto arranca y sus pruebas corren.
- Ubica los archivos de práctica: son los que contienen `TODO(reto)` (búscalos en el repositorio). Lee el README.md y el AGENTS.md antes de empezar.

**Entregable:** El proyecto compila/arranca sin errores con `mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package`.

<details>
<summary>Pistas de conocimiento</summary>

- Los archivos con `TODO(reto)` son el ejercicio: el resto del repositorio ya está resuelto y no hace falta tocarlo.
- Si el comando de verificación falla, revisa la versión de las herramientas instaladas antes de modificar código.
- AGENTS.md describe el reto, el comando de verificación y las reglas del repositorio.

</details>

### Fase 1: Identificación de componentes y recursos

**Objetivo:** Identificar los componentes de IA y los recursos que consumen.

**Tiempo estimado:** 3 horas

**Instrucciones:**

- Documentar los componentes de IA y los recursos que consumen.
- Documentar las interacciones con servicios externos.

**Entregable:** Documento que lista los componentes de IA, los recursos que consumen y las interacciones con servicios externos.

<details>
<summary>Pistas de conocimiento</summary>

- Considera los diferentes tipos de agentes y sus funciones.
- Analiza los logs y métricas para identificar consumo de recursos.

</details>

### Fase 2: Aplicación de estrategias de optimización

**Objetivo:** Aplicar prácticas y estrategias para optimizar el uso de recursos.

**Tiempo estimado:** 6 horas

**Instrucciones:**

- Aplicar prácticas y estrategias de optimización.
- Documentar los cambios realizados en los componentes.
- Documentar los resultados obtenidos.

**Entregable:** Documento que describe las prácticas y estrategias de optimización aplicadas, los cambios realizados en los componentes y los resultados obtenidos.

<details>
<summary>Pistas de conocimiento</summary>

- Considera técnicas como la reducción de latencia, la optimización de algoritmos y la gestión eficiente de memoria.
- Utiliza herramientas de profiling para medir el impacto de las optimizaciones.

</details>

### Fase 3: Evaluación y ajuste de optimizaciones

**Objetivo:** Evaluar los resultados de las optimizaciones y ajustar si es necesario.

**Tiempo estimado:** 4 horas

**Instrucciones:**

- Evaluar los resultados de las optimizaciones.
- Identificar áreas de mejora.
- Documentar los ajustes realizados.

**Entregable:** Documento que evalúa los resultados de las optimizaciones, identifica áreas de mejora y documenta los ajustes realizados.

<details>
<summary>Pistas de conocimiento</summary>

- Utiliza métricas de rendimiento para evaluar los resultados.
- Considera feedback de usuarios y stakeholders para identificar áreas de mejora.

</details>

### Fase 4: Documentación y presentación de resultados

**Objetivo:** Documentar y presentar los resultados de las optimizaciones.

**Tiempo estimado:** 2 horas

**Instrucciones:**

- Documentar el proceso de optimización.
- Resumen los resultados obtenidos.
- Presentar las conclusiones.

**Entregable:** Presentación y documentación que resumen el proceso de optimización, los resultados obtenidos y las conclusiones.

<details>
<summary>Pistas de conocimiento</summary>

- Utiliza herramientas de presentación para crear un resumen claro y conciso.
- Prepara respuestas a posibles preguntas de los stakeholders.

</details>

## Dimensiones Evaluadas

- **queEs**: ¿Qué son las prácticas y estrategias de optimización de recursos en componentes de IA?
- **paraQueSirve**: ¿Para qué sirven las optimizaciones en el contexto de una empresa fintech?
- **comoSeUsa**: ¿Cómo se aplican las estrategias de optimización en los componentes de IA?
- **erroresComunes**: ¿Cuáles son los errores comunes al aplicar optimizaciones en componentes de IA?
- **queDecisionesImplica**: ¿Qué decisiones implica la aplicación de estrategias de optimización en componentes de IA?

## Criterios de Evaluacion

- Identificación correcta de componentes de IA y recursos consumidos.
- Aplicación efectiva de prácticas y estrategias de optimización.
- Evaluación y ajuste de optimizaciones basados en resultados.
- Documentación y presentación clara y concisa de los resultados.

## Mapa de fases

La **Fase 0** es clonar el repositorio, instalar dependencias y correr las pruebas de aceptacion: todas fallan porque la logica de cada pieza esta pendiente.

| Fase | Pieza (skill) | Archivo:simbolo | Criterios | Prueba | Comando |
|------|---------------|-----------------|-----------|--------|---------|
| f1 — Identificación de componentes y recursos | identificación de componentes | — | El documento lista todos los componentes de IA identificados.; El documento detalla los recursos consumidos por cada componente.; El documento describe las interacciones con servicios externos.; El documento incluye un análisis de los recursos críticos y su impacto en el rendimiento. | — | — |
| f2 — Aplicación de estrategias de optimización | aplicación de estrategias de optimización | — | El documento describe las prácticas y estrategias de optimización aplicadas.; El documento detalla los cambios realizados en los componentes.; El documento presenta los resultados obtenidos con las optimizaciones.; El documento incluye un análisis de los casos de error o borde y cómo se manejaron. | — | — |
| f2 — Aplicación de estrategias de optimización | optimización de servicios externos | `src/main/java/infrastructure/adapter/ExternalServiceOptimizer.java:ExternalServiceOptimizer` | El documento describe las prácticas y estrategias de optimización aplicadas.; El documento detalla los cambios realizados en los componentes.; El documento presenta los resultados obtenidos con las optimizaciones.; El documento incluye un análisis de los casos de error o borde y cómo se manejaron. | — | — |
| f3 — Evaluación y ajuste de optimizaciones | evaluación de optimizaciones | — | El documento evalúa los resultados de las optimizaciones.; El documento identifica áreas de mejora.; El documento documenta los ajustes realizados.; El documento incluye un análisis de los casos de error o borde y cómo se manejaron. | — | — |
| f4 — Documentación y presentación de resultados | presentación de resultados | — | La presentación resume el proceso de optimización.; La presentación detalla los resultados obtenidos.; La presentación incluye las conclusiones del proceso.; La presentación incluye un análisis de los casos de error o borde y cómo se manejaron. | — | — |

## Pruebas de aceptacion

Las pruebas de aceptacion (columna "Prueba" de la tabla) son de **solo lectura**: definen que significa "listo". No las edites, no las borres y no les agregues `skip`; lo que se resuelve es el codigo de cada pieza.

## Restricciones del pedido

| Restriccion | Donde se cumple | Estado |
|-------------|-----------------|--------|
| Experiencia personales con Skills y Specs, en seguimiento pues seguramente esto lo trabajarás en Pragma. | chequeo estatico (code): prohibe `Skill`, `Spec` | Verificada |

## Herramientas

- **Langchain**: Tecnologia pedida para este reto: forma parte del stack con el que se resuelve el ejercicio.
- **kairos**: Tecnologia pedida para este reto: forma parte del stack con el que se resuelve el ejercicio.
- **Skills**: Tecnologia pedida para este reto: forma parte del stack con el que se resuelve el ejercicio.
- **MCPs**: Tecnologia pedida para este reto: forma parte del stack con el que se resuelve el ejercicio.
- **RAGs**: Tecnologia pedida para este reto: forma parte del stack con el que se resuelve el ejercicio.
- **Mimir**: Tecnologia pedida para este reto: forma parte del stack con el que se resuelve el ejercicio.
- **Kratos**: Tecnologia pedida para este reto: forma parte del stack con el que se resuelve el ejercicio.
- **Amazon Bedrock**: Tecnologia pedida para este reto: forma parte del stack con el que se resuelve el ejercicio.
- **sopp**: Tecnologia pedida para este reto: forma parte del stack con el que se resuelve el ejercicio.
- **Steerings**: Tecnologia pedida para este reto: forma parte del stack con el que se resuelve el ejercicio.

## Verificacion

El proyecto esta listo para trabajar cuando este comando corre sin errores:

```bash
mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package
```

---

*Reto generado automaticamente por Challenge Generator - Pragma*
