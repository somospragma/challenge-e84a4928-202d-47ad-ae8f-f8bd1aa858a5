# Desarrollo de servicios webflux robustos y escalables

La empresa financiera requiere un servicio que maneje múltiples flujos de entrada desde varias ramas sin saturaciones. El servicio debe ser capaz de procesar transacciones en tiempo real, asegurando una latencia menor a 100ms y una capacidad de 10,000 transacciones por segundo. El servicio recibirá datos de tres fuentes: Sucursal A, Sucursal B y Sucursal C. Cada sucursal enviará transacciones con atributos específicos como ID, monto, tipo y fecha. El servicio debe validar que los montos no sean negativos y que los IDs sean únicos. En caso de errores, el servicio debe implementar una estrategia de reintento con backoff exponencial.

## Informacion General

| Campo | Valor |
|-------|-------|
| **Tema** | servicios robustos y escalables en webflux |
| **Nivel** | master-l1 |
| **Tipo** | practical |
| **Tiempo estimado** | 8 horas |

## Fases del Reto

### Fase 0: Configuración del Proyecto

**Objetivo:** Obtener el proyecto base funcional enviando el Código Base a un asistente de IA, que lo analizará, corregirá errores y generará un ZIP listo para usar.

**Tiempo estimado:** 15-30 minutos

**Instrucciones:**

- Asegúrate de tener instalado para ejecutar el proyecto: Un IDE o editor de código.
- Copia todo el contenido del campo **Código Base** de este reto — incluyendo el texto de instrucciones que aparece al inicio.
- Abre un asistente de IA (Claude en claude.ai, ChatGPT o Gemini — se recomienda Claude), pega el contenido copiado en el chat y envíalo.
- El asistente analizará los archivos, corregirá errores y generará un archivo ZIP descargable. Descárgalo y extráelo en la carpeta donde quieras trabajar.
- Verifica que el proyecto arranca sin errores.

**Entregable:** El proyecto compila/arranca sin errores.

<details>
<summary>Pistas de conocimiento</summary>

- Copia el Código Base completo incluyendo el texto de instrucciones al inicio — esas instrucciones le indican al asistente exactamente qué hacer con los archivos.
- Si el asistente no genera el ZIP automáticamente al terminar el análisis, escríbele: "genera el ZIP ahora".
- Si el proyecto tiene errores al arrancar, comparte el mensaje de error con el mismo asistente para que lo corrija.

</details>

### Fase 1: Exploración del dominio y requisitos

**Objetivo:** Identificar y documentar los requisitos del dominio y las restricciones operativas.

**Tiempo estimado:** 2 horas

**Instrucciones:**

- Analiza las fuentes de entrada y sus características.
- Documenta las restricciones de latencia y capacidad.
- Identifica las validaciones necesarias para los datos recibidos.

**Entregable:** Documentación de requisitos y restricciones.

<details>
<summary>Pistas de conocimiento</summary>

- Considera las implicaciones de la latencia en la experiencia del usuario.
- Piensa en cómo manejarías la unicidad de IDs en un entorno distribuido.

</details>

### Fase 2: Diseño del servicio

**Objetivo:** Diseñar la estructura del servicio para manejar múltiples flujos de entrada y asegurar la escalabilidad y robustez.

**Tiempo estimado:** 3 horas

**Instrucciones:**

- Diseña la arquitectura del servicio considerando las fuentes de entrada y las validaciones necesarias.
- Propon una estrategia para manejar la latencia y la capacidad de transacciones.
- Considera cómo implementarías la validación de montos y IDs únicos.

**Entregable:** Diagrama de la arquitectura del servicio y descripción de la estrategia de validación.

<details>
<summary>Pistas de conocimiento</summary>

- Piensa en cómo distribuirías la carga entre las diferentes sucursales.
- Considera el uso de patrones de diseño para asegurar la escalabilidad.

</details>

### Fase 3: Implementación y optimización

**Objetivo:** Implementar el servicio y optimizar su rendimiento y robustez.

**Tiempo estimado:** 3 horas

**Instrucciones:**

- Implementa el servicio siguiendo el diseño propuesto.
- Optimiza el rendimiento asegurando una latencia menor a 100ms y una capacidad de 10,000 transacciones por segundo.
- Implementa la estrategia de reintento con backoff exponencial en caso de errores.

**Entregable:** Código implementado y documentado del servicio.

<details>
<summary>Pistas de conocimiento</summary>

- Considera el uso de técnicas de caching para mejorar el rendimiento.
- Piensa en cómo manejarías los edge cases y los errores de validación.

</details>

## Dimensiones Evaluadas

- **queEs**: ¿Qué es un servicio webflux y cómo se diferencia de otros tipos de servicios?
- **paraQueSirve**: ¿Para qué sirve la validación de datos en un servicio webflux?
- **comoSeUsa**: ¿Cómo se usa la estrategia de reintento con backoff exponencial en un servicio webflux?
- **erroresComunes**: ¿Cuáles son los errores comunes al desarrollar un servicio webflux robusto y escalable?
- **queDecisionesImplica**: ¿Qué decisiones implica el diseño de un servicio webflux que maneje múltiples flujos de entrada?

## Criterios de Evaluacion

- Identificación y documentación de requisitos y restricciones del dominio.
- Diseño de la arquitectura del servicio considerando las fuentes de entrada y las validaciones necesarias.
- Implementación del servicio asegurando una latencia menor a 100ms y una capacidad de 10,000 transacciones por segundo.
- Implementación de la estrategia de reintento con backoff exponencial en caso de errores.

---

*Reto generado automaticamente por Challenge Generator - Pragma*
