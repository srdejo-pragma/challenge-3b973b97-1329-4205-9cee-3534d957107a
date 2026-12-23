# Fase 2: Aplicación de estrategias de optimización

## 1. Estrategias aplicadas

| # | Estrategia | Problema que ataca (Fase 1) | Dónde |
|---|---|---|---|
| E1 | Caché de lecturas con TTL | 8 llamadas HTTP repetidas por ronda de identificación | `infrastructure/cache/TtlCache.java`, `infrastructure/client/CachingExternalServiceClient.java` |
| E2 | Single-flight (deduplicación de peticiones concurrentes) | Varias peticiones simultáneas piden el mismo dato al 9090 | `TtlCache.get` |
| E3 | Invalidación al escribir | Datos viejos tras optimizar una interacción | `CachingExternalServiceClient.optimizeServiceInteraction` |
| E4 | Filtrado por umbrales | Llamadas de optimización sobre interacciones que no lo necesitan | `ExternalServiceOptimizer.shouldOptimize` |
| E5 | Priorización por impacto | Lo más costoso se optimiza primero | `ExternalServiceOptimizer` (orden por frecuencia × latencia) |
| E6 | Procesamiento por lotes en paralelo con hilos virtuales | Llamadas en serie y hilos bloqueados | `ExternalServiceOptimizer.optimizeExternalServices` |
| E7 | Reintentos con backoff lineal y aislamiento de fallos | Fallos transitorios del 9090 | `ExternalServiceOptimizer.callWithRetry` |
| E8 | Idempotencia | Reoptimizar lo ya optimizado gasta llamadas | `ExternalServiceOptimizer.alreadyOptimized` |
| E9 | Memoria acotada | Caché sin límite crece sin control | `TtlCache` (`max-entries`) |
| E10 | Observabilidad | Sin datos no se puede evaluar | Contadores Micrometer `external.cache.hits/misses`, log de cambios `/api/optimization/log` |

## 2. Cambios realizados en los componentes

### 2.1 Caché (E1, E2, E3, E9)

`CachingExternalServiceClient` es un decorador de `HttpExternalServiceClient` que implementa el mismo puerto de dominio `ExternalServiceClient` y está marcado con `@Primary`. El dominio (`IAComponentIdentifier`) no cambia: recibe el cliente con caché sin saberlo. Así se respeta la arquitectura hexagonal.

| Lectura | Clave | TTL | Motivo |
|---|---|---|---|
| `fetchServiceInteractions` | nombre del componente | 300 s | Las interacciones cambian poco. |
| `measureResourceUsage` | `resourceId` | 30 s | El uso cambia más rápido; 30 s es suficiente para un panel de monitoreo. |
| `optimizeServiceInteraction` | sin caché | — | Es una escritura. Al terminar invalida la caché de interacciones. |

`TtlCache` usa `ConcurrentHashMap.compute` para registrar un `CompletableFuture` por clave. El primer hilo carga el dato y los demás esperan ese mismo futuro (single-flight). Si la carga falla, la entrada se borra: los errores no se cachean. Cuando se supera `max-entries` (500), primero se descartan las entradas vencidas y luego las más próximas a vencer.

Configuración en `application.yml`:

```yaml
app:
  cache:
    interactions-ttl-seconds: 300
    usage-ttl-seconds: 30
    max-entries: 500
```

### 2.2 Optimizador de servicios externos (E4 a E8)

`ExternalServiceOptimizer` implementa los métodos que estaban pendientes:

- `shouldOptimize`: optimiza si `averageLatencyMs > 100` o `frequencyPerHour >= 50`. Los umbrales se leen de `app.optimization.*`, que antes nadie leía.
- `optimizeExternalServices()`: lee los componentes del repositorio, filtra, ordena por impacto, agrupa en lotes de `batch-size` (10) y ejecuta cada lote en paralelo con `Executors.newVirtualThreadPerTaskExecutor()`. Devuelve un `OptimizationSummary` con candidatos, optimizados, fallidos y omitidos.
- `callWithRetry`: hasta `retry-attempts` (3) intentos con espera de `200 ms × intento`. El fallo de una interacción no detiene las demás.
- `logOptimization` y `documentExternalChanges`: registran cada cambio con fecha, en una lista sincronizada, y devuelven una copia inmutable.

Endpoints nuevos (`OptimizationController`):

| Método | Ruta | Acción |
|---|---|---|
| POST | `/api/optimization/run` | Ejecuta la optimización. |
| GET | `/api/optimization/log` | Lista los cambios aplicados. |

### 2.3 Pruebas

| Prueba | Qué verifica |
|---|---|
| `TtlCacheTest` | Acierto de caché, expiración por TTL, errores no cacheados, límite de entradas. |
| `CachingExternalServiceClientTest` | Lecturas repetidas llaman una vez al servicio; optimizar invalida interacciones. |
| `ExternalServiceOptimizerTest` | Umbrales, 3 reintentos con aislamiento de fallos, idempotencia, entrada `null`. |

`mvn -B package` ejecuta las 8 pruebas en verde.

## 3. Resultados obtenidos

Medido con la app local (`mvn spring-boot:run`) contra el mock del 9090, cliente PowerShell, 10 rondas de identificación de los 2 componentes.

| Métrica | Antes | Después |
|---|---|---|
| Llamadas HTTP al 9090 en 10 rondas | 80 (8 por ronda) | 8 (solo la primera ronda) |
| Tasa de acierto de caché | — | 90 % (72 hits / 80 lecturas) |
| Latencia de una ronda, primera vez (en frío) | — | 948 ms |
| Latencia de una ronda, con caché | 8 llamadas en serie de 1–15 ms cada una al mock | 20–22 ms, todo el viaje HTTP de punta a punta |
| Interacciones optimizadas en la primera ejecución | — | 5 de 6 (`faq-documents` omitida: 20/h, 40 ms) |
| Duración de la primera optimización | — | 155 ms |
| Segunda optimización (idempotencia) | volvería a llamar 5 veces | 0 llamadas, 10 ms |

Lectura de los números: el mock responde en 1–15 ms, así que el ahorro en tiempo absoluto es pequeño aquí. Lo importante es la reducción del 90 % de llamadas. Contra un servicio real con latencias de 90–1200 ms (Fase 1) ese mismo 90 % es lo que reduce la latencia percibida y el costo.

## 4. Casos de error y borde

| Caso | Comportamiento |
|---|---|
| El 9090 falla al leer | El error llega al llamador y no se guarda en caché; la siguiente petición vuelve a intentar. |
| El 9090 devuelve uso vacío | `HttpExternalServiceClient` lanza `IllegalStateException`; no se cachea. |
| El 9090 falla al optimizar | 3 intentos con backoff; luego se cuenta como fallida y el resto del lote sigue. |
| Hilo interrumpido durante el backoff | Se restaura el flag de interrupción y se abandona esa tarea. |
| Lista de componentes `null` o vacía | Resumen con ceros, sin llamadas. |
| Componente sin ID, sin interacciones o interacción sin nombre | Se omite. |
| Muchas peticiones simultáneas a la misma clave | Una sola llamada al 9090 (single-flight). |
| Caché llena | Expulsión de vencidas y luego las más próximas a vencer. |
| Optimizar dos veces | La segunda ejecución omite lo ya optimizado. |

## 5. Cómo aplicar lo mismo a la capa de IA (LLM, RAG)

El reto simula los agentes: no hay dependencias de LangChain ni Bedrock en el `pom.xml`. Estas son las estrategias equivalentes para cuando los agentes sean reales. No están implementadas en este repositorio.

| Estrategia | Aplicación |
|---|---|
| Caché semántica de respuestas | Guardar pregunta normalizada o su embedding junto con la respuesta. Una FAQ repetida no llama al LLM. Ataca `chatbot-tokens` (72,5 %). |
| Caché de embeddings | Clave = hash del texto. Ataca `rag-embedding-calls` (82 %). Es el mismo patrón de `TtlCache`. |
| Prompt caching de Amazon Bedrock | Marcar el prompt de sistema y el contexto fijo con puntos de caché para que Bedrock no los vuelva a procesar en cada turno. Reduce costo y latencia de entrada. |
| Gestión de la ventana de contexto | "Aumentar el contexto" sin aumentar el costo: resumir turnos viejos, mantener una ventana deslizante de los últimos N mensajes y limitar el `top-k` del RAG a los fragmentos con mejor puntuación. Más contexto solo ayuda si es relevante. |
| Enrutamiento de modelos | Preguntas simples a un modelo pequeño y barato; las complejas al modelo grande. |
| Steerings, Skills y MCP | Steerings: reglas fijas del proyecto que no se repiten en cada prompt. Skills: instrucciones que se cargan solo cuando la tarea las necesita, en vez de vivir siempre en el contexto. MCP: herramientas expuestas bajo demanda en lugar de pegar datos en el prompt. Las tres reducen tokens de contexto. |
