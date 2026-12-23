# Fase 3: Evaluación y ajuste de optimizaciones

## 1. Evaluación de resultados

| Objetivo | Métrica | Meta | Resultado | Estado |
|---|---|---|---|---|
| Reducir llamadas al servicio externo | Llamadas en 10 rondas de identificación | ≤ 20 | 8 | Cumplido |
| Reutilizar datos | Tasa de acierto de caché | ≥ 80 % | 90 % | Cumplido |
| Optimizar solo lo necesario | Interacciones omitidas por umbral | > 0 | 1 de 6 | Cumplido |
| No repetir trabajo | Llamadas en la segunda optimización | 0 | 0 | Cumplido |
| Tolerar fallos | Una interacción caída no detiene las demás | Sí | Sí (prueba `retriesAndIsolatesFailures`) | Cumplido |
| Datos frescos tras escribir | Interacciones releídas tras optimizar | Sí | Sí (prueba `optimizeInvalidatesInteractions`) | Cumplido |

Cómo se midió:

- Contadores `external.cache.hits` y `external.cache.misses` en `/actuator/metrics`, con etiqueta `cache=interactions|usage`.
- Tiempos de cliente con `Stopwatch` en PowerShell sobre los endpoints REST.
- Log de cambios en `GET /api/optimization/log`.

## 2. Ajustes realizados durante la evaluación

| # | Hallazgo | Ajuste |
|---|---|---|
| A1 | Al arrancar la app, Spring no podía crear `CachingExternalServiceClient`: tenía dos constructores (uno para Spring, otro para pruebas) y Spring no sabía cuál usar. Las pruebas unitarias no lo detectaban porque no levantan el contexto. | Se anotó con `@Autowired` el constructor de producción. Se repitió el arranque y las mediciones. |
| A2 | Un error del 9090 podía quedar guardado y servirse a otras peticiones. | La entrada se borra si la carga falla y el futuro se completa con la excepción, de modo que los que esperaban reciben el error y la siguiente petición reintenta. |
| A3 | Tras optimizar, la caché devolvía las interacciones anteriores durante 5 minutos. | `optimizeServiceInteraction` invalida la caché de interacciones. |
| A4 | La segunda ejecución del optimizador repetía las 5 llamadas. | Registro de pares componente/servicio ya optimizados. |
| A5 | Los umbrales de `application.yml` no se usaban. | Se inyectan con `@Value` y tienen valores por defecto. |
| A6 | Había un `application.yml` duplicado en `src/main/java/resources`, con otra URL de base de datos (`ia_components_db`) y referencias a `schema.sql`/`data.sql` que no existen. Maven no lo empaqueta, pero confunde. | Se eliminó; queda solo `src/main/resources/application.yml`. |

## 3. Áreas de mejora identificadas

| Área | Riesgo actual | Propuesta |
|---|---|---|
| Idempotencia en memoria | El registro de optimizados se pierde al reiniciar y no se comparte entre instancias. | Persistir el estado (por ejemplo, actualizar `optimizationStatus` a `FULLY_OPTIMIZED` / `PARTIALLY_OPTIMIZED` en el repositorio). |
| Caché local | Con varias instancias cada una tiene su caché y la tasa de acierto baja. | Caché distribuida (Redis / ElastiCache) si se escala horizontalmente. |
| Invalidación amplia | `optimize` borra toda la caché de interacciones, no solo la del componente. | Invalidar por clave; requiere mapear ID del componente a nombre. |
| Reintentos | Backoff lineal, sin jitter ni circuit breaker. | Resilience4j (`resilience4j-spring-boot3` 2.2.0) con retry exponencial con jitter y circuit breaker. |
| Identificación en serie | Las lecturas de recursos de un componente siguen siendo secuenciales en frío (948 ms la primera ronda). | Paralelizar las lecturas de `IAComponentIdentifier` o pedir los recursos en una sola llamada al servicio externo. |
| Log de cambios | Crece sin límite en memoria. | Limitar tamaño o persistirlo. |
| Pruebas de integración | A1 se escapó de las pruebas unitarias. | Agregar un `@SpringBootTest` que levante el contexto. |
| Capa de IA real | Agentes simulados. | Caché semántica, prompt caching de Bedrock y gestión de contexto (ver Fase 2, sección 5). |

## 4. Casos de error y borde evaluados

| Caso | Evidencia | Resultado |
|---|---|---|
| Fallo permanente de una interacción | `retriesAndIsolatesFailures`: 3 intentos sobre `bad`, `good` optimizada. | Correcto |
| Error de carga en caché | `failuresAreNotCached`. | Correcto |
| Expiración del TTL | `secondCallIsServedFromCacheAndExpiresAfterTtl` con reloj controlado. | Correcto |
| Límite de memoria | `respectsMaxEntries`: 10 inserciones, quedan 3. | Correcto |
| Entrada nula y reoptimización | `doesNotRepeatAlreadyOptimizedAndHandlesNulls`. | Correcto |
| Arranque del contexto Spring | Arranque manual con `mvn spring-boot:run`. | Falló la primera vez (A1); corregido. |
| Servicio externo caído | No se pudo probar en vivo sin detener el mock; queda cubierto por la lógica de A2 y las pruebas unitarias. | Pendiente de prueba en vivo |
