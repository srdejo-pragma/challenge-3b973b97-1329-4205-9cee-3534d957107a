---
marp: true
title: Optimización de recursos en componentes de IA
paginate: true
---

# Optimización de recursos en componentes de IA

Fintech · `ia-component-optimizer` · Java 21 / Spring Boot 3.5

Documentación completa: `fase-1` a `fase-3` en esta carpeta.

---

## Proceso

1. **Identificar** (Fase 1): 2 agentes (`chatbot-langchain`, `rag-faq`), 6 recursos, 6 interacciones externas.
2. **Optimizar** (Fase 2): caché con TTL, single-flight, umbrales, prioridad por impacto, lotes paralelos, reintentos, idempotencia.
3. **Evaluar y ajustar** (Fase 3): métricas de Actuator, 8 pruebas, 6 ajustes.
4. **Presentar** (Fase 4): este documento.

---

## Qué encontramos

- `bedrock-llm` concentra el 77 % de la carga de latencia (900/h × 1200 ms).
- Tokens del LLM al 72,5 %, embeddings al 82 %, memoria de ambos agentes por encima del 80 %.
- Cada ronda de identificación hacía 8 llamadas HTTP en serie y no reutilizaba nada.

---

## Qué cambiamos

| Pieza | Cambio |
|---|---|
| `TtlCache` | Caché con TTL, tope de 500 entradas, single-flight, errores no cacheados |
| `CachingExternalServiceClient` | Decorador del puerto `ExternalServiceClient`; el dominio no cambia |
| `ExternalServiceOptimizer` | Umbrales, prioridad, lotes con hilos virtuales, 3 reintentos, idempotencia, log |
| `OptimizationController` | `POST /api/optimization/run`, `GET /api/optimization/log` |

---

## Resultados

| Métrica | Antes | Después |
|---|---|---|
| Llamadas al servicio externo (10 rondas) | 80 | 8 (−90 %) |
| Acierto de caché | — | 90 % |
| Ronda de identificación con caché | 8 llamadas | 20–22 ms |
| Interacciones optimizadas | — | 5 de 6, en 155 ms |
| Segunda optimización | 5 llamadas | 0 llamadas |

---

## Casos de error y borde

- Fallo del servicio externo al leer: no se cachea, la siguiente petición reintenta.
- Fallo al optimizar: 3 intentos con backoff; no detiene el resto del lote.
- Peticiones concurrentes a la misma clave: una sola llamada.
- Caché llena: expulsa vencidas y luego las más próximas a vencer.
- Arranque de Spring con dos constructores: falló, se corrigió con `@Autowired` y ahora hay una prueba de integración en la lista de mejoras.

---

## Conclusiones

- La mayor ganancia vino de **no repetir trabajo** (caché e idempotencia), más que de hacer cada llamada más rápida.
- Medir antes de optimizar: los umbrales y la prioridad salen de los datos de la Fase 1.
- Una optimización sin observabilidad no se puede evaluar: los contadores de caché fueron la evidencia principal.
- Próximo paso con mayor retorno: caché semántica y prompt caching sobre `bedrock-llm`, el recurso más caro.

---

## Preguntas esperadas de stakeholders

- **¿Datos viejos por la caché?** Uso de recursos máximo 30 s; interacciones 5 min o hasta la siguiente optimización.
- **¿Qué pasa si el servicio externo cae?** Lectura: error inmediato, sin cachear. Optimización: reintenta 3 veces y sigue con el resto.
- **¿Escala a varias instancias?** La caché y la idempotencia son locales; para escalar se propone Redis y persistir el estado.
- **¿Cuánto ahorra en dinero?** Con el mock no se puede medir; el 90 % menos de llamadas aplicado a Bedrock reduce el costo de forma proporcional a las llamadas evitadas.

---

## Cómo reproducir

```powershell
mvn -B package                      # compila y corre las 8 pruebas
mvn -B spring-boot:run              # requiere el mock en http://localhost:9090
Invoke-RestMethod http://localhost:8080/api/components/11111111-1111-1111-1111-111111111111/identification
Invoke-RestMethod -Method Post http://localhost:8080/api/optimization/run
Invoke-RestMethod http://localhost:8080/api/optimization/log
Invoke-RestMethod "http://localhost:8080/actuator/metrics/external.cache.hits?tag=cache:usage"
```
