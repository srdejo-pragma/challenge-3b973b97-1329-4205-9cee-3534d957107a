# Plan de estudio: optimización de recursos en componentes y agentes de IA

**Brecha que ataca:** APLICA prácticas y estrategias que optimizan el uso de recursos con agentes IA.

**Duración:** 10 días hábiles, unas 3 horas por día.

**Reglas del plan:**

1. Cada día termina con la **verificación diaria** (sección 2): el proyecto compila, la restricción del reto se cumple y la brecha del día queda cerrada en su documento.
2. Cada día termina con una entrada en la **bitácora de experiencia** (sección final). El reto pide experiencia personal con Skills y Specs, y esa bitácora es la evidencia.
3. Lo aprendido no se queda en la bitácora: se lleva al entregable de la fase que corresponde (`docs/fase-1` a `fase-4`).

## 1. Estado del reto y brechas abiertas

### 1.1 Criterios de evaluación por fase

Estado al inicio del plan. Se actualiza al cerrar cada brecha.

| Fase | Criterio (README) | Documento | Estado inicial | Brecha | Día |
|---|---|---|---|---|---|
| 0 | El proyecto compila con el comando de verificación | — | Cumple | — | Todos |
| 1 | Lista todos los componentes de IA | `fase-1` | Cumple | — | — |
| 1 | Detalla los recursos consumidos por componente | `fase-1` | Parcial: datos del seed, sin consumo medido del agente (tokens, contexto) | B7 | 2 |
| 1 | Describe las interacciones con servicios externos | `fase-1` | Cumple | — | — |
| 1 | Análisis de recursos críticos y su impacto | `fase-1` | Cumple | — | — |
| 2 | Describe las prácticas y estrategias aplicadas | `fase-2` | Parcial: aplicadas al servicio externo; en la capa de IA solo como recomendación | B4 | 6–8 |
| 2 | Detalla los cambios en los componentes | `fase-2` | Parcial: mismo motivo | B4 | 6–8 |
| 2 | Presenta los resultados obtenidos | `fase-2` | Parcial: sin resultados en tokens o costo de IA | B4 | 6–8 |
| 2 | Casos de error o borde | `fase-2` | Cumple | — | — |
| 3 | Evalúa los resultados | `fase-3` | Cumple | — | — |
| 3 | Identifica áreas de mejora | `fase-3` | Cumple, pero ninguna está cerrada | B8 | 9 |
| 3 | Documenta los ajustes realizados | `fase-3` | Cumple | — | — |
| 3 | Casos de error o borde | `fase-3` | Parcial: prueba en vivo con el 9090 caído pendiente | B5 | 5 |
| 3 | Pista: feedback de usuarios y stakeholders | `fase-3` | No cubierto | B11 | 10 |
| 4 | Resume el proceso | `fase-4` | Cumple | — | — |
| 4 | Detalla los resultados | `fase-4` | Cumple; se refuerza con B4 | B4 | 8 |
| 4 | Incluye conclusiones | `fase-4` | Cumple | — | — |
| 4 | Casos de error o borde | `fase-4` | Cumple | — | — |
| 4 | Formato de presentación | `fase-4` | Parcial: Markdown (Marp) sin exportar | B6 | 10 |

### 1.2 Dimensiones, restricción y herramientas

| Elemento | Estado inicial | Brecha | Día |
|---|---|---|---|
| Las 5 dimensiones evaluadas (qué es, para qué sirve, cómo se usa, errores comunes, decisiones) | Respuestas repartidas, sin sección propia | B1 | Cada día aporta; se consolida el 10 |
| Restricción: experiencia personal con Skills y Specs | Sin evidencia personal | B3 | 3, 4, 9 |
| Restricción estática: sin `Skill` ni `Spec` en el código | Cumple | B9 (vigilar) | Todos |
| Herramientas: LangChain, RAGs, Amazon Bedrock | Solo mencionadas | B4 | 6, 7, 8 |
| Herramientas: Steerings, Skills, MCPs | Solo mencionadas | B2 | 3, 4, 5 |
| Herramientas: Mimir, kairos, sopp, Kratos | No aparecen en los entregables | B2 | 4, 9 |

### 1.3 Registro de brechas

Marca cada brecha al cerrarla e indica la evidencia (archivo y sección).

| ID | Brecha | Se cierra en | Evidencia | Cerrada |
|---|---|---|---|---|
| B1 | Las 5 dimensiones sin sección propia | `fase-4`, nueva sección "Dimensiones" | | [ ] |
| B2 | Steerings, Skills, MCP, Mimir, kairos, sopp, Kratos sin uso documentado | `fase-2` sección 5 y `fase-4` | | [ ] |
| B3 | Sin experiencia personal con Skills y Specs | Bitácora + `fase-4` sección "Experiencia personal" | | [ ] |
| B4 | Capa de IA sin optimización aplicada ni resultados medidos | `fase-2` y `fase-3` con datos del sandbox | | [ ] |
| B5 | Prueba en vivo con el 9090 caído pendiente | `fase-3` sección 4 | | [ ] |
| B6 | Presentación sin exportar | `fase-4` exportada a PDF o PPTX | | [ ] |
| B7 | Consumo del agente (tokens, contexto) no medido | `fase-1` sección 3 | | [ ] |
| B8 | Áreas de mejora de la Fase 3 sin cerrar | Código + `fase-3` sección 2 | | [ ] |
| B9 | Restricción estática `Skill`/`Spec` | Chequeo diario | | [ ] |
| B10 | Comando de verificación | Chequeo diario | | [ ] |
| B11 | Sin feedback de stakeholders | `fase-3` nueva sección "Feedback" | | [ ] |

## 2. Verificación diaria

Corre esto en la raíz del repositorio al terminar cada día:

```powershell
# B10: el comando de verificación del reto debe terminar sin errores
mvn -q -B -DskipTests '-Dspring-boot.repackage.skip=true' package

# B9: debe devolver 0
(Get-ChildItem src -Recurse -File | Select-String -CaseSensitive -Pattern 'Skill|Spec' | Measure-Object).Count

# Pruebas unitarias en verde
mvn -q -B test
```

Luego responde:

- [ ] ¿Qué brecha cerré hoy y en qué archivo quedó la evidencia?
- [ ] ¿Actualicé el estado en las tablas 1.1 y 1.3?
- [ ] ¿Escribí la entrada de la bitácora?
- [ ] ¿Qué aporté hoy a alguna de las 5 dimensiones?

## 3. Qué recurso consume un agente de IA

Este mapa guía todo el plan. Cada día ataca uno o más de estos recursos.

| Recurso | Ejemplo en el reto | Qué lo dispara |
|---|---|---|
| Tokens de entrada | `chatbot-tokens` al 72,5 % | Historial completo, prompts de sistema largos, contexto RAG excesivo, steerings y herramientas cargados siempre |
| Tokens de salida | Respuestas del LLM | Respuestas sin límite de longitud, formato verboso |
| Ventana de contexto | Agente que "olvida" o se degrada | Contexto lleno de información irrelevante |
| Llamadas al modelo | `bedrock-llm` 900/h × 1200 ms | Preguntas repetidas, reintentos ciegos, iteraciones de corrección |
| Embeddings | `rag-embedding-calls` al 82 % | Reindexar o recalcular textos ya procesados |
| Llamadas a herramientas (MCP) | Servicio externo del 9090 | Herramientas mal descritas, demasiadas herramientas expuestas |
| Iteraciones humano-agente | Retrabajo del código generado | Requisitos ambiguos, falta de reglas del proyecto |

## 4. Plan por días

### Bloque 1: Fundamentos y medición

#### Día 1: Anatomía del costo de un agente

- **Estudiar:**
  - Cómo se cobra un LLM: tokens de entrada y salida, precio por modelo en Amazon Bedrock.
  - Ventana de contexto: qué entra en cada llamada (sistema, historial, herramientas, documentos).
  - Por qué un agente gasta más que un chat: cada paso del ciclo razonar → usar herramienta → observar es una llamada nueva con todo el contexto.
- **Ejercicio:** toma una conversación real tuya con Kiro en este reto. Estima cuántas llamadas al modelo y cuántas herramientas usó, y en qué momentos se repitió trabajo (por ejemplo, el arranque fallido de Spring o la recuperación del stash).
- **Verificación del reto:** escribe tu respuesta a la dimensión **qué es** en un borrador para B1.
- **Pregunta:** ¿qué parte del contexto de un agente se paga en cada turno aunque no cambie?

#### Día 2: Medir el consumo de un agente

- **Estudiar:**
  - Métricas de un agente: tokens por tarea, llamadas por tarea, latencia por paso, tasa de éxito al primer intento.
  - Trazas de LLM: qué registrar (modelo, tokens de entrada y salida, latencia, herramienta usada) y qué no registrar (datos de clientes).
- **Ejercicio:** arma la línea base de la sección 5 con 3 tareas típicas de este repositorio, por ejemplo "agregar un endpoint" o "escribir una prueba". Anota tiempo, iteraciones y créditos o tokens sin ninguna optimización.
- **Verificación del reto (cierra B7):** agrega a `fase-1`, sección 3, una tabla con el consumo estimado de tokens por turno de `chatbot-langchain` y de `rag-faq`, explicando de dónde sale cada número.
- **Pregunta:** ¿por qué "tasa de éxito al primer intento" es una métrica de recursos y no solo de calidad?

### Bloque 2: Ingeniería de contexto

#### Día 3: Steerings

- **Estudiar:**
  - Steerings de Kiro (`.kiro/steering/*.md`): reglas del proyecto que el agente recibe sin que las repitas en cada prompt.
  - Modos de inclusión: siempre, por patrón de archivo o manual. Un steering que siempre se carga cuesta tokens en cada turno.
- **Ejercicio:** crea un steering para este repositorio con las reglas de arquitectura hexagonal y las trampas del `pom.xml` (de `AGENTS.md`), que se cargue solo cuando se editan archivos Java. Repite una tarea de la línea base y compara.
- **Verificación del reto (avanza B2 y B3):** documenta en `fase-2`, sección 5, el steering creado y la diferencia medida. Primera entrada de experiencia personal en la bitácora.
- **Pregunta:** ¿cuándo conviene un steering que se carga siempre y cuándo uno condicional?

#### Día 4: Skills y Mimir

- **Estudiar:**
  - Skills: instrucciones especializadas que el agente carga solo cuando la tarea las necesita (carga progresiva). Ahorran contexto frente a meter todo en el prompt de sistema.
  - Mimir: repositorio de skills y workflows de Pragma. El chapter de arquitectura publica, entre otros, *Architecture to Backend Skill*, *Generación Tácticas Arquitectónicas*, *Generación de ASRs Skill*, *AS Validación DoD/DoR* y los workflows *High Level Design* y *Low Level Design*.
- **Ejercicio:**
  - Lee una skill de Mimir (por ejemplo *Architecture to Backend Skill*) y analiza cómo está escrita: descripción, cuándo aplica, pasos y salida esperada.
  - Escribe una skill propia para "optimizar un servicio externo con caché y reintentos" basada en lo que hiciste en la Fase 2.
  - Guárdala fuera de `src/` (por ejemplo en `.kiro/skills/`). El chequeo estático del reto prohíbe las palabras `Skill` y `Spec` en el código.
- **Verificación del reto (avanza B2 y B3):** documenta en `fase-2` la skill creada y cómo la usaste. Comprueba que B9 sigue en 0.
- **Pregunta:** ¿qué hace que un agente cargue una skill en el momento correcto? (pista: la descripción)

#### Día 5: MCP y herramientas

- **Estudiar:**
  - MCP: cómo un agente obtiene datos bajo demanda en lugar de que se los pegues en el prompt.
  - El costo oculto: cada herramienta expuesta agrega su descripción al contexto. Muchas herramientas o descripciones ambiguas causan llamadas equivocadas.
  - Respuestas de herramientas: devolver solo lo necesario, paginar y no volcar archivos completos.
- **Ejercicio:**
  - Diseña (en papel o código) un servidor MCP que exponga el servicio del 9090 como herramientas: `listar_interacciones`, `uso_recurso`, `optimizar_interaccion`. Escribe descripciones precisas y decide qué respuesta resumida devuelve cada una.
  - Prueba qué pasa cuando la herramienta falla: detén el mock del 9090 y ejecuta la identificación y la optimización de la app.
- **Verificación del reto (cierra B5, avanza B2):** registra en `fase-3`, sección 4, el resultado de la prueba con el 9090 caído (respuesta HTTP, log, contadores de caché) y cambia su estado de "Pendiente" a "Correcto" o anota el defecto encontrado.
- **Pregunta:** ¿por qué una herramienta que devuelve 5 000 líneas es un problema de recursos aunque sea rápida?

### Bloque 3: Optimización en el componente de IA

Hazlo en un proyecto aparte (sandbox) para no romper el reto. Si no tienes acceso a Bedrock, usa un modelo local; las técnicas son las mismas. Lo que se lleva al reto son las mediciones y conclusiones.

#### Día 6: LangChain y memoria conversacional

- **Estudiar:**
  - LangChain4j (versión Java de LangChain): `ChatModel`, `AiServices`, `ChatMemory`.
  - Estrategias de memoria: ventana de los últimos N mensajes, ventana por tokens, resumen de turnos viejos.
- **Ejercicio:** construye un chatbot mínimo como `chatbot-langchain`. Compara los tokens de entrada por turno con historial completo, con ventana de 10 mensajes y con resumen, a lo largo de 20 turnos.
- **Verificación del reto (avanza B4):** agrega a `fase-2` la estrategia de memoria aplicada y la tabla de tokens por turno.
- **Pregunta:** ¿qué información se pierde al resumir y cómo lo detectas?

#### Día 7: RAG eficiente

- **Estudiar:**
  - Pipeline RAG: chunking, embeddings, búsqueda vectorial, `top-k`, umbral de similitud, reranking.
  - Caché de embeddings por hash del texto; no recalcular documentos sin cambios.
  - Más contexto no es mejor: fragmentos irrelevantes gastan tokens y empeoran la respuesta.
- **Ejercicio:** arma un RAG de FAQ como `rag-faq` con 20 documentos. Mide tokens y calidad con `top-k` 2, 5 y 10, y con chunks de 200 y 800 tokens. Agrega una caché de embeddings y cuenta las llamadas evitadas.
- **Verificación del reto (avanza B4):** agrega a `fase-2` la configuración elegida con su evidencia, y a `fase-3` la evaluación (qué combinación descartaste y por qué).
- **Pregunta:** ¿qué combinación de `top-k` y tamaño de chunk elegiste y con qué evidencia?

#### Día 8: Amazon Bedrock

- **Estudiar:**
  - Elección de modelo por tarea: modelo pequeño para clasificar o enrutar, grande para razonar.
  - Prompt caching de Bedrock para el prompt de sistema y el contexto fijo.
  - Caché semántica de respuestas y sus riesgos con datos de clientes.
  - Inferencia por lotes para trabajo que no es interactivo; límite de tokens de salida.
- **Ejercicio:** agrega al chatbot del día 6 un enrutador: preguntas FAQ van al RAG o a la caché, el resto al modelo grande. Activa prompt caching si usas Bedrock. Compara costo estimado por 100 preguntas con y sin enrutador.
- **Verificación del reto (cierra B4):** completa en `fase-2` los resultados de la capa de IA y súmalos a la diapositiva de resultados de `fase-4`. Revisa la tabla 1.1: los criterios de la Fase 2 deben pasar a "Cumple".
- **Pregunta:** en una fintech, ¿qué respuestas nunca deben salir de una caché semántica?

### Bloque 4: Optimización del trabajo con agentes y cierre

#### Día 9: Specs, Kairos y sopp

- **Estudiar:**
  - Specs de Kiro: requisitos → diseño → tareas antes de generar código. Ahorran recursos porque reducen iteraciones de corrección.
  - sopp: flujo de Pragma de intención → plan → ejecución por bloques ("bolts"), con reportes de DevSecOps.
  - Kairos: entrega artefactos que se bajan como línea base (`pragma-ai kayros pull`). `pragma-ai gap-report` compara esa línea base con tu versión final y mide cuánto tuviste que cambiar del código entregado. Esa diferencia es una métrica directa de retrabajo.
  - Kratos: no encontré información en las herramientas disponibles. Pide la guía en tu chapter.
- **Ejercicio:**
  - Toma una mejora pendiente de la Fase 3 (por ejemplo, invalidación de caché por componente) y resuélvela con una Spec de Kiro.
  - Resuelve otra de tamaño parecido (por ejemplo, persistir `optimizationStatus`) con un prompt directo, sin Spec.
  - Compara iteraciones, tiempo y retrabajo de las dos.
- **Verificación del reto (cierra B8, avanza B2 y B3):**
  - Marca en `fase-3`, sección 3, las áreas de mejora cerradas y pásalas a la sección 2 como ajustes.
  - Documenta en `fase-2`, sección 5, el uso de Specs, Kairos y sopp con la comparación medida.
  - Corre la verificación diaria completa: el código nuevo debe compilar, pasar pruebas y no contener `Skill` ni `Spec`.
- **Pregunta:** ¿para qué tamaño de tarea una Spec cuesta más de lo que ahorra?

#### Día 10: Orquestación multiagente y cierre del reto

- **Estudiar:**
  - Orquestador y subagentes: el orquestador mantiene un contexto pequeño y delega la lectura y escritura de código a agentes con contexto propio.
  - Errores comunes: optimizar sin medir, cargar todo el contexto "por si acaso", exponer demasiadas herramientas, cachear datos sensibles, reintentar sin límite y no revisar lo que el agente generó.
- **Ejercicio:** repite las 3 tareas de la línea base del día 2 usando steering, skill y spec. Llena la tabla comparativa de la sección 5.
- **Verificación del reto (cierra B1, B3, B6, B11, B2):**
  - **B1:** agrega a `fase-4` una sección "Dimensiones evaluadas" con las 5 respuestas, cada una con un ejemplo de tu bitácora:
    1. ¿Qué son las prácticas y estrategias de optimización de recursos en componentes de IA?
    2. ¿Para qué sirven en una fintech?
    3. ¿Cómo se aplican en los componentes de IA?
    4. ¿Cuáles son los errores comunes?
    5. ¿Qué decisiones implican? Por ejemplo, costo vs. calidad, contexto completo vs. resumido, modelo grande vs. pequeño, Spec vs. prompt directo.
  - **B3:** agrega a `fase-4` una sección "Experiencia personal con Skills y Specs" con lo más relevante de la bitácora y la tabla comparativa.
  - **B11:** presenta los resultados a un compañero o a tu líder, anota sus preguntas y observaciones en `fase-3`, sección "Feedback", y ajusta lo que corresponda.
  - **B6:** exporta `fase-4` a PDF o PPTX (por ejemplo con la extensión Marp).
  - **B2:** revisa que cada herramienta del stack aparezca en los entregables con su uso real o, si no se usó, con la razón.
  - Revisión final: todas las filas de 1.1 en "Cumple", todas las brechas de 1.3 cerradas, verificación diaria en verde.
- **Prueba final:** explica el reto en 10 minutos con la presentación y responde las preguntas sin notas.

## 5. Tabla comparativa (días 2 y 10)

| Tarea | Línea base: tiempo / iteraciones / créditos | Optimizado: tiempo / iteraciones / créditos | Qué lo explica |
|---|---|---|---|
| 1. | | | |
| 2. | | | |
| 3. | | | |

## 6. Bitácora de experiencia

Una entrada por día:

```
### Día N - fecha
- Herramienta usada (Steering, Skill, Spec, MCP, Mimir, Kairos, sopp, LangChain, Bedrock):
- Qué hice:
- Recurso que intenté optimizar:
- Medición antes / después:
- Brecha cerrada o avanzada (ID y archivo):
- Qué funcionó:
- Qué no funcionó y por qué:
- Qué haría distinto en un proyecto de Pragma:
```

## 7. Seguimiento

| Día | Tema | Brechas | Verificación diaria | Hecho |
|---|---|---|---|---|
| 1 | Anatomía del costo de un agente | B1 (borrador) | [ ] | [ ] |
| 2 | Medir el consumo de un agente | B7 | [ ] | [ ] |
| 3 | Steerings | B2, B3 | [ ] | [ ] |
| 4 | Skills y Mimir | B2, B3, B9 | [ ] | [ ] |
| 5 | MCP y herramientas | B5, B2 | [ ] | [ ] |
| 6 | LangChain y memoria conversacional | B4 | [ ] | [ ] |
| 7 | RAG eficiente | B4 | [ ] | [ ] |
| 8 | Amazon Bedrock | B4 | [ ] | [ ] |
| 9 | Specs, Kairos y sopp | B8, B2, B3 | [ ] | [ ] |
| 10 | Orquestación multiagente y cierre | B1, B2, B3, B6, B11 | [ ] | [ ] |
