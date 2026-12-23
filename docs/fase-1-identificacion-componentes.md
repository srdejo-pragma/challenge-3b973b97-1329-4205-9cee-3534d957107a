# Fase 1: Identificación de componentes de IA y recursos

## 1. Alcance

El sistema analizado es el servicio `ia-component-optimizer` (Spring Boot 3.5, Java 21, arquitectura hexagonal). Registra los componentes de IA de la fintech, consulta su consumo real a un servicio externo (simulado en `http://localhost:9090`) y aplica optimizaciones sobre sus interacciones.

Fuentes usadas para este inventario:

- Datos sembrados por `infrastructure/seed/IAComponentSeedRunner.java` (tablas H2 `IA_COMPONENTS`, `COMPONENT_RESOURCES`, `SERVICE_INTERACTIONS`).
- Respuestas del servicio externo (`HttpExternalServiceClient`).
- Métricas de Actuator (`/actuator/metrics/http.server.requests`) y logs de la aplicación.

## 2. Componentes de IA identificados

| Componente | ID | Tipo de agente | Función | Tecnologías |
|---|---|---|---|---|
| `chatbot-langchain` | `1111…1111` | Agente conversacional (orquestador) | Atención al cliente. Recibe la pregunta, mantiene el historial y decide si consulta el RAG o llama directo al LLM. | LangChain, LLM en Amazon Bedrock, base de datos de historial |
| `rag-faq` | `2222…2222` | Agente de recuperación (RAG) | Responde preguntas frecuentes: genera embeddings y busca en un vector store. | Embeddings en Amazon Bedrock, vector store, documentos FAQ |

Componentes de soporte que no son agentes de IA pero consumen recursos por cuenta de ellos:

| Componente | Rol |
|---|---|
| `IAComponentIdentifier` (dominio) | Enriquece cada componente con interacciones y uso real del servicio externo. |
| `HttpExternalServiceClient` (infraestructura) | Cliente HTTP síncrono hacia el 9090 (`RestClient`, timeouts 5 s conexión / 10 s lectura). |
| `ExternalServiceOptimizer` (infraestructura) | Pieza de la Fase 2: decide y ejecuta optimizaciones sobre las interacciones. |

## 3. Recursos consumidos por componente

### `chatbot-langchain`

| Recurso | Tipo | Asignado | Usado | Unidad | Ocupación |
|---|---|---|---|---|---|
| `chatbot-tokens` | LLM_TOKENS | 2 000 000 | 1 450 000 | tokens/día | 72,5 % |
| `chatbot-memory` | MEMORY | 2048 | 1700 | MB | 83,0 % |
| `chatbot-cpu` | CPU | 2 | 1,4 | vCPU | 70,0 % |

### `rag-faq`

| Recurso | Tipo | Asignado | Usado | Unidad | Ocupación |
|---|---|---|---|---|---|
| `rag-embedding-calls` | EMBEDDING_CALLS | 50 000 | 41 000 | llamadas/día | 82,0 % |
| `rag-vectorstore` | STORAGE | 5120 | 3900 | MB | 76,2 % |
| `rag-memory` | MEMORY | 1024 | 870 | MB | 85,0 % |

Recursos del propio servicio de optimización:

| Recurso | Consumidor | Observación |
|---|---|---|
| Llamadas HTTP al 9090 | `IAComponentIdentifier` | 1 llamada de interacciones + 1 por recurso. Por componente son 4 llamadas; los 2 componentes suman 8 por cada identificación completa. |
| Hilos de servlet | Tomcat | Cada petición de identificación bloquea un hilo mientras espera las 8 llamadas en serie. |
| Pool JDBC | H2 / Hikari | Lecturas del repositorio en cada identificación. |

## 4. Interacciones con servicios externos

| Componente | Interacción | Tipo | Endpoint | Frecuencia/h | Latencia media | Carga (frec. × lat.) |
|---|---|---|---|---|---|---|
| chatbot-langchain | `bedrock-llm` | API_CALL | `https://mock.bedrock.local/invoke` | 900 | 1200 ms | 1 080 000 ms/h |
| chatbot-langchain | `rag-faq` | API_CALL | `internal:rag-faq` | 400 | 350 ms | 140 000 ms/h |
| rag-faq | `embedding-service` | API_CALL | `https://mock.bedrock.local/embeddings` | 600 | 180 ms | 108 000 ms/h |
| rag-faq | `vector-store` | API_CALL | `https://mock.vectorstore.local/search` | 400 | 90 ms | 36 000 ms/h |
| chatbot-langchain | `conversation-history` | DATABASE_QUERY | `jdbc:h2:mem:iadb` | 1800 | 15 ms | 27 000 ms/h |
| rag-faq | `faq-documents` | FILE_IO | `file:/data/faq` | 20 | 40 ms | 800 ms/h |

Contrato del servicio externo que consume la aplicación:

| Método y ruta | Uso |
|---|---|
| `GET /components/{name}/interactions` | Interacciones actuales del componente. |
| `GET /resources/{id}/usage` | Uso actual de un recurso (número). Si el cuerpo viene vacío se lanza `IllegalStateException`. |
| `POST /components/{id}/services/{service}/optimize` | Aplica la optimización de una interacción. |

## 5. Análisis de recursos críticos y su impacto en el rendimiento

1. **`bedrock-llm` es el cuello de botella dominante.** Concentra el 77 % de la carga de latencia total (1 080 000 de 1 391 800 ms/h). Cada respuesta del chatbot espera 1,2 s del LLM. Además es el recurso más caro, porque se paga por token.
2. **Tokens del LLM al 72,5 %.** Con 900 llamadas/h, el presupuesto diario se agota si el tráfico sube un 38 %. Las causas típicas en un chatbot LangChain son historiales completos reenviados en cada turno y prompts de sistema repetidos.
3. **Memoria por encima del 80 % en ambos agentes** (83 % y 85 %). El historial de conversación del chatbot y los embeddings cargados en el RAG son los consumidores probables. Hay poco margen ante picos y riesgo de pausas de GC.
4. **Llamadas de embeddings al 82 %.** Preguntas FAQ repetidas generan el mismo embedding varias veces.
5. **`conversation-history` tiene la mayor frecuencia (1800/h)** aunque su latencia es baja: es candidata a agrupar lecturas, no a reducir latencia.
6. **El propio servicio de identificación es costoso.** Antes de optimizar, una ronda de identificación de los 2 componentes hacía 8 llamadas HTTP en serie, sin reutilizar resultados aunque los datos cambian poco entre consultas.

Conclusión para la Fase 2: priorizar por carga (frecuencia × latencia), reducir llamadas repetidas con caché y no reintentar ni reoptimizar lo que ya se optimizó.
