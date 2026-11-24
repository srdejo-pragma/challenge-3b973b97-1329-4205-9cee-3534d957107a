# AGENTS.md

Instrucciones para el agente de IA que abra este repositorio (Claude Code, Cursor, Codex, Copilot, Gemini). Se cargan solas: no hay que pegar nada en ningun chat.

## Que es este repositorio

Es el codigo base de un reto de aprendizaje de Pragma: **Optimización de uso de recursos en componentes de IA**.

| | |
|---|---|
| Tema | Optimización de componentes IA |
| Nivel | advanced-l2 |
| Chapter | Backend |
| Especialidad | Java |
| Stack | Java / Spring Boot 3.5 |
| Patron arquitectonico | hexagonal/clean |
| Tiempo estimado | 15 horas |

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

## Receta del stack

Esqueleto obligatorio:

- `pom.xml en la raiz`
- `clase con @SpringBootApplication`
- `application.yml en src/main/resources`
- `capa de dominio con entidades y puertos`
- `capa de aplicacion con casos de uso`
- `capa de infraestructura con adaptadores y @RestController`

Trampas conocidas:

- TODA `<version>` del pom va con tres segmentos: la del parent (ej. `3.5.6`) y la de cada dependencia que la lleve (ej. Resilience4j `2.2.0`). `3.4` y `2.0` no existen como artefacto y el build muere resolviendo dependencias.
- Las dependencias que el parent POM gestiona van SIN `<version>`: `spring-boot-starter-web`, `-data-jpa`, `-validation`, `-test`, etc.
- Resilience4j publica un artefacto por linea de Spring Boot. Con Spring Boot 3 va `resilience4j-spring-boot3` con version de tres segmentos (ej. `2.2.0`, no `2.0`). `resilience4j-spring-boot2` es de Spring Boot 2 y rompe el arranque.
- Si usas anotaciones de validacion (`@NotNull`, `@Size`, `@Positive`) declara `spring-boot-starter-validation`: el starter web no las trae.
- El `spring-boot-maven-plugin` tiene que estar en `<build><plugins>` o no se empaqueta ejecutable.
- Spring Boot 3 usa `jakarta.*`, nunca `javax.*`.
- Cada archivo empieza con su `package` y con un `import` por cada clase del proyecto que viva en otro paquete. Usar `PaymentService` desde `infrastructure` sin `import com.x.application.PaymentService` no compila.

Dependencias:

- org.springframework.boot:spring-boot-starter-web
- org.springframework.boot:spring-boot-starter-test
- com.h2database:h2
- jakarta.persistence:jakarta.persistence-api
- org.mapstruct:mapstruct 1.6.3
- org.mockito:mockito-core
- org.projectlombok:lombok
- org.springdoc:springdoc-openapi-starter-webmvc-ui 2.10.1
- org.springframework.boot:spring-boot-configuration-processor
- org.springframework.boot:spring-boot-starter-actuator
- org.springframework.boot:spring-boot-starter-data-jpa
- org.springframework.boot:spring-boot-starter-validation

## Tu tarea

Dejar este proyecto en estado **verificable**: que el comando de verificacion corra sin errores. Escribi los archivos en disco, en este repositorio. No generes ZIPs ni archivos adjuntos.

En orden:

1. Corre `mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package` y mira que falla.
2. Completa lo que falte de la lista de abajo: manifiesto de dependencias, punto de entrada, capa de interfaz y las capas del patron declarado.
3. Arregla SOLO los errores que impiden compilar o arrancar.
4. Volve a correr `mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package` hasta que pase.
5. Pará ahí.

## Regla dura: las fases son trabajo del humano

**PROHIBIDO implementar los entregables de las fases.** El valor del reto esta en que la persona los resuelva. Tu trabajo es que tenga un proyecto que arranca; el hueco pedagogico se queda como esta.

No resuelvas nada de esto:

- **Fase 1 — Identificación de componentes y recursos**: Documento que lista los componentes de IA, los recursos que consumen y las interacciones con servicios externos.
- **Fase 2 — Aplicación de estrategias de optimización**: Documento que describe las prácticas y estrategias de optimización aplicadas, los cambios realizados en los componentes y los resultados obtenidos.
- **Fase 3 — Evaluación y ajuste de optimizaciones**: Documento que evalúa los resultados de las optimizaciones, identifica áreas de mejora y documenta los ajustes realizados.
- **Fase 4 — Documentación y presentación de resultados**: Presentación y documentación que resumen el proceso de optimización, los resultados obtenidos y las conclusiones.

Distincion operativa:

- **Arreglar** (si): import faltante, tipo que no existe, dependencia sin declarar, error de sintaxis, archivo referenciado que no existe.
- **No tocar** (no): logica de negocio incompleta, validaciones ausentes, secretos hardcodeados, APIs deprecadas que funcionan, concurrencia insegura, patrones mejorables. Eso es lo que la persona tiene que encontrar.

## Superficie de practica (NO completes)

Estos archivos SON el ejercicio de la persona. No los implementes; deja stubs. No toques la logica que el reto pide completar.

- [ ] `src/main/java/infrastructure/adapter/ExternalServiceOptimizer.java` — La pieza p3 (optimización de servicios externos, fase f2) vive aqui: este archivo es su unico dueno (blueprint v2).

## Mapa de fases

La **Fase 0** es clonar el repositorio, instalar dependencias y correr las pruebas de aceptacion: todas fallan porque la logica de cada pieza esta pendiente.

| Fase | Pieza (skill) | Archivo:simbolo | Criterios | Prueba | Comando |
|------|---------------|-----------------|-----------|--------|---------|
| f1 — Identificación de componentes y recursos | identificación de componentes | — | El documento lista todos los componentes de IA identificados.; El documento detalla los recursos consumidos por cada componente.; El documento describe las interacciones con servicios externos.; El documento incluye un análisis de los recursos críticos y su impacto en el rendimiento. | — | — |
| f2 — Aplicación de estrategias de optimización | aplicación de estrategias de optimización | — | El documento describe las prácticas y estrategias de optimización aplicadas.; El documento detalla los cambios realizados en los componentes.; El documento presenta los resultados obtenidos con las optimizaciones.; El documento incluye un análisis de los casos de error o borde y cómo se manejaron. | — | — |
| f2 — Aplicación de estrategias de optimización | optimización de servicios externos | `src/main/java/infrastructure/adapter/ExternalServiceOptimizer.java:ExternalServiceOptimizer` | El documento describe las prácticas y estrategias de optimización aplicadas.; El documento detalla los cambios realizados en los componentes.; El documento presenta los resultados obtenidos con las optimizaciones.; El documento incluye un análisis de los casos de error o borde y cómo se manejaron. | — | — |
| f3 — Evaluación y ajuste de optimizaciones | evaluación de optimizaciones | — | El documento evalúa los resultados de las optimizaciones.; El documento identifica áreas de mejora.; El documento documenta los ajustes realizados.; El documento incluye un análisis de los casos de error o borde y cómo se manejaron. | — | — |
| f4 — Documentación y presentación de resultados | presentación de resultados | — | La presentación resume el proceso de optimización.; La presentación detalla los resultados obtenidos.; La presentación incluye las conclusiones del proceso.; La presentación incluye un análisis de los casos de error o borde y cómo se manejaron. | — | — |

## Pruebas de aceptacion y ubicacion de la logica

Las pruebas de aceptacion (columna "Prueba" de la tabla) son de **solo lectura**: definen que significa "listo". No las edites, no las borres y no les agregues `skip`; lo que se resuelve es el codigo de cada pieza.

La logica de cada pieza va en su archivo; no la muevas a otro.

## Restricciones del pedido

| Restriccion | Donde se cumple | Estado |
|-------------|-----------------|--------|
| Experiencia personales con Skills y Specs, en seguimiento pues seguramente esto lo trabajarás en Pragma. | chequeo estatico (code): prohibe `Skill`, `Spec` | Verificada |

## Lo que falta y tenes que completar

### Imports sin uso (1) — no rompen la compilacion

Limpieza opcional: el proyecto compila igual con ellos.

- `src/main/java/infrastructure/adapter/IAComponentJpaRepository.java` — `IAComponentRepository`

### Presentes (10)

- `pom.xml`
- `src/main/java/domain/model/IAComponent.java`
- `src/main/java/domain/port/IAComponentRepository.java`
- `src/main/java/domain/port/ExternalServiceClient.java`
- `src/main/java/domain/service/IAComponentIdentifier.java`
- `src/main/java/infrastructure/adapter/IAComponentJpaRepository.java`
- `src/main/java/infrastructure/adapter/ExternalServiceOptimizer.java`
- `src/main/resources/application.yml`
- `src/main/java/resources/application.yml`
- `src/main/java/Application.java`

### Capas del patron declarado

Son las capas que la propuesta arquitectonica plantea, marcadas segun existan hoy en el repo. Orientan donde poner el codigo nuevo; no son una condicion para compilar.

- `src/main/java/com/fintech/aioptimization/domain/model` (ausente)
- `src/main/java/com/fintech/aioptimization/domain/port` (ausente)
- `src/main/java/com/fintech/aioptimization/domain/service` (ausente)
- `src/main/java/com/fintech/aioptimization/application/usecase` (ausente)
- `src/main/java/com/fintech/aioptimization/infrastructure/adapter` (ausente)
- `src/main/java/com/fintech/aioptimization/infrastructure/config` (ausente)
- `src/main/java/com/fintech/aioptimization/infrastructure/client` (ausente)
- `src/main/resources` (presente)
- `src/test/java/com/fintech/aioptimization` (ausente)

## Verificacion

```bash
mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package
```

El comando tiene que pasar SIN implementar los archivos de la superficie de practica: solo andamiaje.

Ese comando pasando es la definicion de "terminado" para vos.

## Convenciones que tenes que respetar

- Un solo ecosistema: no declares librerias de otro lenguaje ni mezcles gestores de paquetes.
- Toda libreria que uses tiene que estar declarada en el manifiesto de dependencias.
- Todo import declarado tiene que usarse; todo tipo usado tiene que existir o venir de una dependencia declarada.
- El patron es **hexagonal/clean**: los contratos (interfaces, puertos) los define la capa interna y los implementa la externa, nunca al revés.
- Los archivos que crees llevan implementacion real, no stubs: sin `TODO`, sin cuerpos vacios, sin `// getters y setters`.

## Contexto del candidato

Sirve para calibrar el nivel del codigo, no para resolver las fases.

- Perfil: Chapter Backend, Especialidad Desarrollador, Tecnología Java, Advanced L2
- Brecha que el reto ataca: APLICA prácticas y estrategias que optimizan el uso de recursos con agentes IA.

---

*Generado por Challenge Generator — Pragma. `README.md` tiene el enunciado completo del reto para la persona. `PROMPT_MEJORA.md` es la variante para pegar en un chat, si se prefiere ese flujo.*
