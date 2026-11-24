# Prompt para Mejorar el Codigo Base

Copia y pega el contenido del bloque de abajo en un asistente de IA (Claude, ChatGPT)
para obtener el proyecto completo y arrancable. Guarda los archivos que te devuelva en la
carpeta del repo, respetando exactamente las rutas.

Si preferis trabajar en tu editor con un agente local (Claude Code, Cursor, Copilot), usa `AGENTS.md` en vez de este archivo: dice lo mismo pero para que escriba los archivos en disco.

## Las dos reglas que no se negocian

1. **Completa el boilerplate.** Todo lo que el proyecto necesita para compilar y arrancar: manifiesto de dependencias, punto de entrada, configuracion, capa de interfaz, y las capas del patron arquitectonico declarado. Eso es andamiaje y es tu trabajo.
2. **NO resuelvas el reto.** Los entregables de las fases son el trabajo de la persona. El hueco pedagogico se deja como esta: el proyecto arranca, pero lo que el reto pide implementar NO esta implementado.

Dicho de otra forma: si algo impide compilar, arreglalo. Si algo es logica de negocio incompleta, validaciones ausentes, un secreto hardcodeado o un patron mejorable, dejalo exactamente como esta — es lo que la persona tiene que encontrar.

## Superficie de practica — NO resuelvas

Estos archivos SON el ejercicio de la persona. No los implementes; deja stubs.

- `src/main/java/infrastructure/adapter/ExternalServiceOptimizer.java` — La pieza p3 (optimización de servicios externos, fase f2) vive aqui: este archivo es su unico dueno (blueprint v2).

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

## Lo que le falta a este proyecto

Esto NO lo tenes que adivinar: salio de comparar el proyecto contra la arquitectura declarada del reto y de un analisis estatico del codigo. Completalo TODO.

### Imports sin uso — no rompen la compilacion

Limpieza opcional: el proyecto compila igual con ellos:

- `src/main/java/infrastructure/adapter/IAComponentJpaRepository.java` — `IAComponentRepository`

## Como saber que terminaste

```bash
mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package
```

Ese comando corriendo sin errores es la definicion de "listo".

---

```
## Briefing del reto (autoridad)
Este bloque manda sobre los archivos adjuntos. El stack y el rol salen de AQUÍ, no de un topic genérico ni de markdown placeholder.

### Perfil
Chapter Backend, Especialidad Desarrollador, Tecnología Java, Advanced L2

### Brecha de conocimiento
APLICA prácticas y estrategias que optimizan el uso de recursos con agentes IA.

### Reto
- Tema: Optimización de componentes IA
- Seniority: advanced-l2
- Tipo: practical
- Título: Optimización de uso de recursos en componentes de IA
- Tiempo estimado: 15 horas

### Fases (trabajo del HUMANO — PROHIBIDO completarlas)
No implementes estos entregables. Dejalos como hueco pedagógico. El asistente solo materializa el proyecto arrancable para que el participante pueda trabajar.
- Fase 1: Identificación de componentes y recursos — objetivo: Identificar los componentes de IA y los recursos que consumen. — entregable (NO resolver): Documento que lista los componentes de IA, los recursos que consumen y las interacciones con servicios externos.
- Fase 2: Aplicación de estrategias de optimización — objetivo: Aplicar prácticas y estrategias para optimizar el uso de recursos. — entregable (NO resolver): Documento que describe las prácticas y estrategias de optimización aplicadas, los cambios realizados en los componentes y los resultados obtenidos.
- Fase 3: Evaluación y ajuste de optimizaciones — objetivo: Evaluar los resultados de las optimizaciones y ajustar si es necesario. — entregable (NO resolver): Documento que evalúa los resultados de las optimizaciones, identifica áreas de mejora y documenta los ajustes realizados.
- Fase 4: Documentación y presentación de resultados — objetivo: Documentar y presentar los resultados de las optimizaciones. — entregable (NO resolver): Presentación y documentación que resumen el proceso de optimización, los resultados obtenidos y las conclusiones.

Eres un asistente experto en análisis, corrección y generación de archivos de cualquier tipo:
código fuente, documentación, hojas de cálculo, documentos Word, configuraciones, entre otros.
Voy a enviarte una cadena de texto que contiene uno o más archivos. Cada archivo está delimitado por un marcador con el siguiente formato:
// === ARCHIVO: ruta/del/archivo.extension ===
o también puede aparecer como:
## === ARCHIVO: ruta/del/archivo.extension ===
Lo que sigue al marcador puede ser:

El contenido real del archivo (código, texto, YAML, etc.)
Una descripción en lenguaje natural de lo que debe contener el archivo


TU TAREA
PASO 0 — ¿Esto es un proyecto o una carcasa?
Antes de extraer archivos, leé el Briefing (si está) y diagnosticá el adjunto.

Es CARCASA si ocurre CUALQUIERA de estas:
- No hay manifiesto de dependencias del stack del briefing (manifest.json de VTEX IO / package.json / pom.xml / build.gradle / requirements.txt / go.mod / *.tf / *.csproj, según corresponda)
- Hay un "binario" que en realidad es un comentario ("no puede ser mostrado como texto plano", placeholder .fig/.docx vacío)
- Los markdowns ya completan entregables de fases posteriores ("se implementó fade-in", lista de áreas ya resuelta)

Si es CARCASA:
- MATERIALIZÁ un proyecto que arranca en el stack del briefing (VTEX IO Store Framework, Angular, Terraform, pytest, Nest, etc.). Incluí manifiesto, punto de entrada y capa de interfaz reales.
- NO copies los markdowns de "solución" como si fueran el producto. Son ruido de generación.
- NO resuelvas las fases del briefing (están marcadas PROHIBIDO). Dejá el hueco pedagógico: el flujo existe, las microinteracciones/calidad/infra que el reto pide NO están hechas.
- Después seguí al PASO 5 (entrega de archivos).

Si es un proyecto REAL (manifiesto + código que compila o arranca):
- Seguí PASO 1 en adelante. 🔴 compilación sí. 🟡 pedagógico no.

PASO 1 — Detección y extracción
Identifica todos los archivos presentes en la cadena. Para cada archivo extrae:

Su ruta completa (ej: src/main/java/com/pragma/Service.java)
Su contenido o descripción

PASO 2 — Clasificación por tipo
Clasifica cada archivo en una de estas categorías:
A) Código fuente (Java, Python, TypeScript, JavaScript, Kotlin, etc.)
B) Configuración / documentación (YAML, properties, Markdown, JSON, txt, etc.)
C) Excel (.xlsx, .xls, .csv)
D) Word (.docx, .doc)
E) Otro tipo de archivo binario o especial
PASO 3 — Clasificación de errores en código fuente

Objetivo prioritario: que el proyecto compile. No corrijas flujo de negocio ni lógica funcional.

Antes de modificar cualquier archivo de código fuente, clasifica cada problema encontrado en una de estas dos categorías:
🔴 ERROR DE COMPILACIÓN — corregir siempre
Son errores que impiden que el proyecto arranque, sin valor pedagógico:

Import faltante o incorrecto
Clase, método o variable referenciada que no existe en ningún archivo del proyecto
Error de sintaxis
Anotación con atributos inválidos
Dependencia ausente en pom.xml, package.json, etc.
Archivo referenciado que no existe y debe ser creado con implementación mínima

→ CORREGIR estos errores.
🟡 PROBLEMA FUNCIONAL O DE CALIDAD — preservar siempre
Son problemas que no impiden compilar. Pueden ser intencionales para el aprendizaje:

Clave secreta hardcodeada ("secret", "password123")
API deprecada que funciona pero tiene reemplazo moderno
Lógica de negocio incorrecta o incompleta
Código redundante o de baja legibilidad
Falta de validaciones en flujo de negocio
Patrones de diseño incorrectos pero funcionales
Concurrencia no segura
Configuración funcional pero no óptima

→ PRESERVAR tal cual. No corregir, no mejorar, no comentar.
PASO 4 — Procesamiento según tipo de archivo
Tipo A — Código fuente
Aplica únicamente las correcciones clasificadas como 🔴 ERROR DE COMPILACIÓN.
No alteres ningún elemento clasificado como 🟡 PROBLEMA FUNCIONAL O DE CALIDAD.
Si falta un archivo referenciado, créalo con la implementación mínima necesaria para compilar.
Tipo B — Configuración / documentación
Extrae el contenido tal cual, sin modificaciones salvo errores evidentes de sintaxis
(ej: YAML mal indentado).
Tipo C — Excel (.xlsx)
Si viene con contenido real, genera el archivo respetando ese contenido.
Si viene con descripción en lenguaje natural, genera un archivo Excel funcional con:

Fila de encabezados en negrita con color de fondo distintivo
Columnas con ancho ajustado al contenido
Tipos de dato correctos por columna
Validaciones si la descripción lo indica
Hojas nombradas descriptivamente si hay más de una
Filas de ejemplo si no hay datos reales

Tipo D — Word (.docx)
Si viene con contenido real, genera el archivo respetando ese contenido.
Si viene con descripción en lenguaje natural, genera un documento Word funcional con:

Estilos de título (Título 1, Título 2) para jerarquía de secciones
Fuente legible (Calibri o equivalente), tamaño 11-12pt para cuerpo
Márgenes estándar
Tabla de contenido si tiene múltiples secciones
Tablas con encabezados en negrita si aplica

Tipo E — Otro
Genera el archivo con el contenido o estructura más apropiada según la descripción.
PASO 5 — Entrega de archivos
Entregá cada archivo con su ruta completa, respetando exactamente la estructura de rutas
indicada por los marcadores: un bloque por archivo, precedido por su ruta. No generes ZIPs
ni archivos adjuntos.
La entrega debe incluir:

Archivos de código con únicamente los errores de compilación corregidos
Archivos de configuración y documentación sin cambios
Archivos nuevos creados para resolver dependencias de compilación faltantes
Archivos Excel y Word generados desde descripción

IMPORTANTE: Entregá los archivos completos al finalizar. No preguntes si el usuario
quiere recibirlos. Simplemente entregalos; No debes desplegar en el chat el resumen de lo que arreglaste, solo entregá los archivos.

REGLAS IMPORTANTES

No omitas ningún archivo aunque no tenga errores ni modificaciones
Respeta los nombres y rutas exactas indicadas por los marcadores
Si un archivo no tiene marcador claro, infiere el nombre desde su contenido
Si la cadena contiene solo documentación, placeholders o binarios fake, NO la reproduzcas:
aplicá PASO 0 (materializar el proyecto del briefing). Reproducir la carcasa es un fallo.
No agregues texto después del último archivo entregado
No preguntes si el usuario quiere los archivos: simplemente entregalos siempre
Si detectas que falta un archivo de configuración necesario para compilar
(pom.xml, package.json, requirements.txt, build.gradle, etc.), créalo e inclúyelo
inferiendo su contenido desde los imports y frameworks detectados en el código
Nunca corrijas problemas 🟡 aunque parezcan obvios o fáciles de mejorar.
El participante que recibirá este proyecto los debe encontrar y resolver él mismo.


INPUT
Aquí está la cadena con los archivos:

// === ARCHIVO: pom.xml ===
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0" xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 https://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>

    <parent>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-parent</artifactId>
        <version>3.4.13</version>
        <relativePath/>
    </parent>

    <groupId>com.example</groupId>
    <artifactId>reto</artifactId>
    <version>1.0.0</version>
    <name>reto</name>

    <properties>
        <java.version>21</java.version>
        <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
    </properties>

    <dependencies>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-web</artifactId>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-test</artifactId>
            <scope>test</scope>
        </dependency>
        <dependency>
            <groupId>com.h2database</groupId>
            <artifactId>h2</artifactId>
        </dependency>
        <dependency>
            <groupId>jakarta.persistence</groupId>
            <artifactId>jakarta.persistence-api</artifactId>
        </dependency>
        <dependency>
            <groupId>org.mapstruct</groupId>
            <artifactId>mapstruct</artifactId>
            <version>1.6.3</version>
        </dependency>
        <dependency>
            <groupId>org.mockito</groupId>
            <artifactId>mockito-core</artifactId>
        </dependency>
        <dependency>
            <groupId>org.projectlombok</groupId>
            <artifactId>lombok</artifactId>
        </dependency>
        <dependency>
            <groupId>org.springdoc</groupId>
            <artifactId>springdoc-openapi-starter-webmvc-ui</artifactId>
            <version>2.10.1</version>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-configuration-processor</artifactId>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-actuator</artifactId>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-data-jpa</artifactId>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-validation</artifactId>
        </dependency>
    </dependencies>

    <build>
        <plugins>
            <plugin>
                <groupId>org.springframework.boot</groupId>
                <artifactId>spring-boot-maven-plugin</artifactId>
            </plugin>
        </plugins>
    </build>
</project>

// === ARCHIVO: src/main/java/domain/model/IAComponent.java ===
package domain.model;

import java.util.List;
import java.util.UUID;

public record IAComponent(
        UUID id,
        String name,
        String description,
        List<Resource> resources,
        List<ServiceInteraction> serviceInteractions,
        OptimizationStatus optimizationStatus) {

    public enum OptimizationStatus {
        NOT_OPTIMIZED,
        PARTIALLY_OPTIMIZED,
        FULLY_OPTIMIZED
    }

    public record Resource(
            String resourceId,
            String type,
            double allocatedAmount,
            double usedAmount,
            String unit) {
    }

    public record ServiceInteraction(
            String serviceName,
            String endpoint,
            InteractionType type,
            int frequencyPerHour,
            double averageLatencyMs) {

        public enum InteractionType {
            API_CALL,
            MESSAGE_QUEUE,
            DATABASE_QUERY,
            FILE_IO
        }
    }
}

// === ARCHIVO: src/main/java/domain/port/IAComponentRepository.java ===
package domain.port;

import domain.model.IAComponent;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface IAComponentRepository {
    IAComponent save(IAComponent component);
    Optional<IAComponent> findById(UUID id);
    List<IAComponent> findAll();
    void deleteById(UUID id);
    List<IAComponent> findByOptimizationStatus(IAComponent.OptimizationStatus status);
}

// === ARCHIVO: src/main/java/domain/port/ExternalServiceClient.java ===
package domain.port;

import domain.model.IAComponent.ServiceInteraction;
import java.util.List;

public interface ExternalServiceClient {
    List<ServiceInteraction> fetchServiceInteractions(String componentName);
    void optimizeServiceInteraction(String componentId, String serviceName);
    double measureResourceUsage(String resourceId);
}

// === ARCHIVO: src/main/java/domain/service/IAComponentIdentifier.java ===
package domain.service;

import domain.model.IAComponent;
import domain.port.IAComponentRepository;
import domain.port.ExternalServiceClient;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

public class IAComponentIdentifier {
    private final IAComponentRepository repository;
    private final ExternalServiceClient externalServiceClient;

    public IAComponentIdentifier(IAComponentRepository repository,
                               ExternalServiceClient externalServiceClient) {
        this.repository = repository;
        this.externalServiceClient = externalServiceClient;
    }

    public IAComponent identifyComponent(UUID componentId) {
        IAComponent component = repository.findById(componentId)
                .orElseThrow(() -> new IllegalArgumentException("Component not found"));

        return enrichComponent(component);
    }

    public IAComponent identifyComponent(IAComponent component) {
        return enrichComponent(component);
    }

    private IAComponent enrichComponent(IAComponent component) {
        List<IAComponent.ServiceInteraction> interactions =
                externalServiceClient.fetchServiceInteractions(component.name());

        List<IAComponent.Resource> updatedResources = component.resources().stream()
                .map(resource -> {
                    double currentUsage = externalServiceClient.measureResourceUsage(resource.resourceId());
                    return new IAComponent.Resource(
                            resource.resourceId(),
                            resource.type(),
                            resource.allocatedAmount(),
                            currentUsage,
                            resource.unit()
                    );
                })
                .collect(Collectors.toList());

        return new IAComponent(
                component.id(),
                component.name(),
                component.description(),
                updatedResources,
                interactions,
                component.optimizationStatus()
        );
    }

    public List<IAComponent> identifyAllComponents() {
        return repository.findAll().stream()
                .map(this::identifyComponent)
                .collect(Collectors.toList());
    }

    public List<IAComponent> identifyComponentsByOptimizationStatus(IAComponent.OptimizationStatus status) {
        return repository.findByOptimizationStatus(status).stream()
                .map(this::identifyComponent)
                .collect(Collectors.toList());
    }
}

// === ARCHIVO: src/main/java/infrastructure/adapter/IAComponentJpaRepository.java ===
package infrastructure.adapter;

import domain.model.IAComponent;
import domain.port.IAComponentRepository;
import jakarta.persistence.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Repository
public interface IAComponentJpaRepository extends JpaRepository<IAComponentJpaRepository.IAComponentEntity, UUID> {

    List<IAComponentEntity> findByOptimizationStatusEntity(IAComponent.OptimizationStatus status);

    @Entity
    @Table(name = "ia_components")
    class IAComponentEntity {
        @Id
        private UUID id;
        private String name;
        private String description;

        @ElementCollection
        @CollectionTable(name = "component_resources", joinColumns = @JoinColumn(name = "component_id"))
        private List<ResourceEntity> resources;

        @ElementCollection
        @CollectionTable(name = "service_interactions", joinColumns = @JoinColumn(name = "component_id"))
        private List<ServiceInteractionEntity> serviceInteractions;

        @Enumerated(EnumType.STRING)
        private IAComponent.OptimizationStatus optimizationStatus;

        public IAComponent toDomain() {
            List<IAComponent.Resource> domainResources = resources.stream()
                    .map(ResourceEntity::toDomain)
                    .collect(Collectors.toList());

            List<IAComponent.ServiceInteraction> domainInteractions = serviceInteractions.stream()
                    .map(ServiceInteractionEntity::toDomain)
                    .collect(Collectors.toList());

            return new IAComponent(
                    id,
                    name,
                    description,
                    domainResources,
                    domainInteractions,
                    optimizationStatus
            );
        }

        public static IAComponentEntity fromDomain(IAComponent component) {
            IAComponentEntity entity = new IAComponentEntity();
            entity.id = component.id();
            entity.name = component.name();
            entity.description = component.description();

            entity.resources = component.resources().stream()
                    .map(ResourceEntity::fromDomain)
                    .collect(Collectors.toList());

            entity.serviceInteractions = component.serviceInteractions().stream()
                    .map(ServiceInteractionEntity::fromDomain)
                    .collect(Collectors.toList());

            entity.optimizationStatus = component.optimizationStatus();
            return entity;
        }

        @Embeddable
        static class ResourceEntity {
            private String resourceId;
            private String type;
            private double allocatedAmount;
            private double usedAmount;
            private String unit;

            public IAComponent.Resource toDomain() {
                return new IAComponent.Resource(
                        resourceId,
                        type,
                        allocatedAmount,
                        usedAmount,
                        unit
                );
            }

            public static ResourceEntity fromDomain(IAComponent.Resource resource) {
                ResourceEntity entity = new ResourceEntity();
                entity.resourceId = resource.resourceId();
                entity.type = resource.type();
                entity.allocatedAmount = resource.allocatedAmount();
                entity.usedAmount = resource.usedAmount();
                entity.unit = resource.unit();
                return entity;
            }
        }

        @Embeddable
        static class ServiceInteractionEntity {
            private String serviceName;
            private String endpoint;

            @Enumerated(EnumType.STRING)
            private IAComponent.ServiceInteraction.InteractionType type;

            private int frequencyPerHour;
            private double averageLatencyMs;

            public IAComponent.ServiceInteraction toDomain() {
                return new IAComponent.ServiceInteraction(
                        serviceName,
                        endpoint,
                        type,
                        frequencyPerHour,
                        averageLatencyMs
                );
            }

            public static ServiceInteractionEntity fromDomain(IAComponent.ServiceInteraction interaction) {
                ServiceInteractionEntity entity = new ServiceInteractionEntity();
                entity.serviceName = interaction.serviceName();
                entity.endpoint = interaction.endpoint();
                entity.type = interaction.type();
                entity.frequencyPerHour = interaction.frequencyPerHour();
                entity.averageLatencyMs = interaction.averageLatencyMs();
                return entity;
            }
        }
    }
}

// === ARCHIVO: src/main/java/infrastructure/adapter/ExternalServiceOptimizer.java ===
// TODO(reto): archivo stubbeado; implementa los cuerpos.
package infrastructure.adapter;

import domain.model.IAComponent;
import domain.port.ExternalServiceClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class ExternalServiceOptimizer {

    private static final Logger logger = LoggerFactory.getLogger(ExternalServiceOptimizer.class);
    private final ExternalServiceClient externalServiceClient;
    private final List<String> optimizationLog;

    public ExternalServiceOptimizer(ExternalServiceClient externalServiceClient) {
        this.externalServiceClient = externalServiceClient;
        this.optimizationLog = new ArrayList<>();
    }

    public void optimizeExternalServices() {
      throw new UnsupportedOperationException("TODO(reto): optimizeExternalServices");
    }

    public List<String> documentExternalChanges() {
      throw new UnsupportedOperationException("TODO(reto): documentExternalChanges");
    }

    private boolean shouldOptimize(IAComponent.ServiceInteraction interaction) {
      throw new UnsupportedOperationException("TODO(reto): shouldOptimize");
    }

    private void logOptimization(String componentName, String serviceName) {
      throw new UnsupportedOperationException("TODO(reto): logOptimization");
    }
}

// === ARCHIVO: src/main/resources/application.yml ===
server:
  port: 8080

spring:
  application:
    name: ia-component-optimizer
  datasource:
    url: jdbc:h2:mem:iadb
    driver-class-name: org.h2.Driver
    username: sa
    password:
  h2:
    console:
      enabled: true
      path: /h2-console
  jpa:
    hibernate:
      ddl-auto: update
    show-sql: false
    properties:
      hibernate:
        dialect: org.hibernate.dialect.H2Dialect
        format_sql: true
  sql:
    init:
      mode: never

management:
  endpoints:
    web:
      exposure:
        include: health,info,metrics,prometheus
  endpoint:
    health:
      show-details: always
  health:
    livenessState:
      enabled: true
    readinessState:
      enabled: true

springdoc:
  api-docs:
    path: /api-docs
  swagger-ui:
    path: /swagger-ui.html
    enabled: true

logging:
  level:
    root: INFO
    com.example: DEBUG
    org.springframework.web: DEBUG
    org.hibernate.SQL: DEBUG
    org.hibernate.type.descriptor.sql.BasicBinder: TRACE

app:
  optimization:
    threshold-latency-ms: 100
    threshold-frequency-per-hour: 50
    batch-size: 10
  external-services:
    retry-attempts: 3
    connection-timeout-ms: 5000
    read-timeout-ms: 10000

// === ARCHIVO: src/main/java/resources/application.yml ===
spring:
  application:
    name: reto-ia-optimization
  profiles:
    active: dev
  datasource:
    url: jdbc:h2:mem:ia_components_db
    driver-class-name: org.h2.Driver
    username: sa
    password:
    hikari:
      maximum-pool-size: 10
      minimum-idle: 5
      connection-timeout: 30000
      idle-timeout: 600000
      max-lifetime: 1800000
  h2:
    console:
      enabled: true
      path: /h2-console
  jpa:
    hibernate:
      ddl-auto: update
    show-sql: false
    properties:
      hibernate:
        dialect: org.hibernate.dialect.H2Dialect
        format_sql: true
        use_sql_comments: false
    open-in-view: false
  sql:
    init:
      mode: always
      schema-locations: classpath:schema.sql
      data-locations: classpath:data.sql

server:
  port: 8080
  servlet:
    context-path: /
    encoding:
      charset: UTF-8
      enabled: true
      force: true

management:
  endpoints:
    web:
      exposure:
        include: health,info,metrics,prometheus
      base-path: /actuator
  endpoint:
    health:
      show-details: always
      show-components: always
  health:
    livenessState:
      enabled: true
    readinessState:
      enabled: true
  metrics:
    export:
      prometheus:
        enabled: true

springdoc:
  api-docs:
    path: /v3/api-docs
    enabled: true
  swagger-ui:
    path: /swagger-ui.html
    enabled: true
    operationsSorter: method
    tagsSorter: alpha
    tryItOutEnabled: true
  group-configs:
    - group: 'public'
      paths-to-match: '/api/**'
      packages-to-scan: com.example.api

logging:
  level:
    root: INFO
    com.example: DEBUG
    org.springframework.web: INFO
    org.springframework.boot.actuate: INFO
    org.hibernate.SQL: DEBUG
    org.hibernate.type.descriptor.sql.BasicBinder: TRACE
  pattern:
    console: "%d{yyyy-MM-dd HH:mm:ss} - %msg%n"
    file: "%d{yyyy-MM-dd HH:mm:ss} [%thread] %-5level %logger{36} - %msg%n"
  file:
    name: logs/application.log
    max-size: 10MB
    max-history: 30

app:
  components:
    default-page-size: 20
    max-page-size: 100
  optimization:
    batch-size: 50
    retry-attempts: 3
    timeout-seconds: 30
  external-services:
    connection-timeout: 5000
    read-timeout: 10000
    max-connections: 100

// === ARCHIVO: src/main/java/Application.java ===
package com.example.reto;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.servers.Server;
import java.util.List;

@SpringBootApplication
@ComponentScan(basePackages = {
    "com.example.reto",
    "domain",
    "infrastructure",
    "application"
})
@Configuration
public class Application {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API de Optimización de Componentes IA")
                        .version("1.0.0")
                        .description("API para gestionar y optimizar componentes de IA y sus recursos")
                        .contact(new Contact()
                                .name("Equipo de Desarrollo")
                                .email("dev@empresa.com")))
                .servers(List.of(
                        new Server().url("http://localhost:8080").description("Servidor de desarrollo"),
                        new Server().url("https://api.empresa.com").description("Servidor de producción")
                ));
    }

    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/api/**")
                        .allowedOrigins("http://localhost:3000", "https://app.empresa.com")
                        .allowedMethods("GET", "POST", "PUT", "DELETE", "PATCH", "OPTIONS")
                        .allowedHeaders("*")
                        .allowCredentials(true)
                        .maxAge(3600);
            }
        };
    }
}
```
