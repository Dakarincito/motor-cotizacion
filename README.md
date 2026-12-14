# Motor de cotización de pólizas

Servicio para cotizar seguros de Auto, Hogar y Vida.

**Stack:** Java 25, Quarkus 4, Gradle.

## Cómo correrlo

```shell
./gradlew quarkusDev
```

En Windows: `.\gradlew.bat quarkusDev`. La aplicación queda en `http://localhost:8080`.

## Cómo correr las pruebas

```shell
./gradlew test
```

En Windows: `.\gradlew.bat test`.

Pruebas unitarias con JUnit 5.

**Cálculo de primas (pedidas en el desafío):**

- `AutoPricerTest`: prima base de 3 % y recargo de 20 % para conductores menores de 25 años (22, 24 y 25 años).
- `HomePricerTest`: prima base de 0,15 % del valor asegurado, sin recargos.
- `LifePricerTest`: prima base por tramo de edad y recargo de 50 % para fumadores.

**Adicionales (no las pide el desafío, pero considero importante agregarlas porque cubren la emisión y consulta de pólizas):**

- `LifeQuoteDataTest`: regla de emisión de Vida (se emite hasta los 70 años y se rechaza desde los 71).
- `PolicyServiceTest`: emisión y consulta de una póliza.

## Endpoint

`POST /quotes`: calcula la prima base y la prima convenida, con su desglose.

```json
{ "product": "AUTO", "vehicleValue": 20000, "driverAge": 22 }
{ "product": "HOME", "insuredValue": 100000 }
{ "product": "LIFE", "age": 40, "smoker": true }
```

Respuesta (Auto):

```json
{
  "quoteId": "…",
  "product": "AUTO",
  "basePremium": 600.00,
  "surcharges": [{ "description": "Recargo conductor menor de 25 años", "amount": 120.00 }],
  "discounts": [],
  "agreedPremium": 720.00
}
```

Respuestas: `201` si se crea la cotización, `400` si faltan datos o no son válidos.

## Endpoints de pólizas

`POST /policies`: emite una póliza a partir de una cotización. Como requisito se necesita el id (quoteId) de la cotizacion creada anteriormente y guardada en memoria.


En el Body Json
```json
{ "quoteId": "…" }
```

Respuesta:

```json
{
  "policyId": "…",
  "quoteId": "…",
  "product": "AUTO",
  "basePremium": 600.00,
  "agreedPremium": 720.00
}
```
En este ejemplo, el policyId es el registro identificador de la póliza creada.

`GET /policies/{id}`: consulta una póliza devolviendo el mismo formato, al igual que el anterior, se necesita el id como requisito, en este caso, en la url el policyId.

Respuestas:

| Código | Cuándo |
|---|---|
| `201` | Se emitió la póliza (`POST`) |
| `200` | Se encontró la póliza (`GET`) |
| `400` | Falta el `quoteId` |
| `404` | No existe la cotización o la póliza |
| `422` | La cotización ya fue emitida, o la regla de negocio rechaza la emisión (Vida con más de 70 años) |

## Estructura (arquitectura hexagonal)

```
domain/                 Reglas de negocio. Sin lógica de framework.
  auto/ home/ life/     Datos y reglas de cada producto
application/            Caso de uso (QuoteService, PolicyService) y puerto (QuoteRepository, PolicyRepository)
infrastructure/
  rest/                 Endpoint, JSON de entrada y de salida
  persistence/          Repositorio en memoria
```

Las pólizas siguen la misma estructura: `Policy` (dominio), `PolicyService` y `PolicyRepository` (aplicación), `PolicyResource` e `InMemoryPolicyRepository` (infraestructura).

## Decisiones de diseño

- **Un pricer por producto** (`AutoPricer`, `HomePricer`, `LifePricer`): cada producto tiene sus reglas en su propia clase. Hace extensible el agregar un producto nuevo. El servicio y la fórmula no se modificarian.
- **Una sola fórmula** en `Premium`: `prima convenida = prima base + recargos − descuentos`. Los productos solo entregan la base y sus listas de recargos y descuentos. Mantengo formula general, a menos que se cambie la logica de negocio, modifico solo esta clase
- **El dominio no conoce JSON:** la capa REST traduce de JSON a dominio a la entrada (`toDomain()`) y de dominio a JSON a la salida (`QuoteResponse`).
- **Repositorio como puerto:** la aplicación depende de la interfaz `QuoteRepository`. Cambiar la memoria por una base de datos no tocaria ni el dominio ni la aplicación.
- **`BigDecimal` para montos:** Por lo general es lo que usan para estos casos, es exacto, a diferencia de `double`.
- **Validaciones en la entrada:** solo en los request REST, para no duplicarlas.
- **Excepciones propias en la aplicación:** Cree excepciones por si no encuentra cotización o póliza (`ResourceNotFoundException`) y `PolicyRejectedException` para cuando se rechaza la emision por la regla de los 70 años.
- **La póliza copia la prima de la cotización:** el cliente paga lo que se le cotizó, es decir, la cotización es una oferta, una propuesta y la póliza es el contrato creado,
- **Una cotización se emite una sola vez:** Agregue una funcionalidad que me parecia logico, si ya tiene póliza, se responde `422`. El servicio pregunta al repositorio (`existsByQuoteId`); con una base de datos solo cambiaría su implementación.


## Patrones de diseño y principios SOLID aplicados

- **Strategy:** `ProductPricer` es la estrategia de cálculo; cada producto tiene la suya (`AutoPricer`, `HomePricer`, `LifePricer`). `QuoteService` elige la estrategia según el producto, sin `if` ni `switch`.
- **Repository:** `QuoteRepository` y `PolicyRepository` ocultan cómo y dónde se guardan los datos.
- **DTO:** los request y response REST separan el formato JSON del dominio.
- **SOLID:**
  - *Responsabilidad única:* cada clase hace una sola cosa (el pricer calcula, `Premium` aplica la fórmula, el resource solo traduce HTTP, el repositorio guarda).
  - *Abierto/cerrado:* agregar un producto o una regla de emisión no modifica el servicio ni la fórmula.
  - *Inversión de dependencias:* los servicios dependen de interfaces de repositorio, no de la implementación en memoria.
- **KISS, YAGNI y DRY:** solo se implementó lo que pide el enunciado, y la fórmula y las validaciones están en un solo lugar. Sin agregar nuevas funcionalidades innecesarias, lo de evitar que se generen nuevas polizas lo agregué solo porque me parece una regla de negocio consistente y queda a modo de evaluación.
- **Static Factory Method:** Quote.create(...) y Policy.emitFrom(...) crean el objeto con su id, sin exponer el constructor al resto del código.
- **Value Object:** `Premium` y `PremiumAdjustment` son `record` inmutables: se definen por sus valores y no cambian una vez creados.

## Supuestos

- **Tramos de Vida:** el enunciado no los define, así que yo los defini como montos fijos:

  | Edad | Prima base |
  |---|---|
  | 18 a 30 | 100 |
  | 31 a 50 | 200 |
  | 51 o más | 400 |

- **Edad mínima en Vida:** 18 años, porque el primer tramo parte ahí.
- **Datos obligatorios:** todos los campos de cada producto. Si falta uno, se responde `400`.
- **Redondeo:** los cálculos son exactos y la respuesta muestra los montos con 2 decimales.
- **Moneda:** el enunciado no la define; los montos son números sin unidad.
- **JUnit:** las pruebas usan la API JUnit Jupiter (JUnit 5)
- **Vida y los 70 años:** se puede cotizar a cualquier edad; la regla se aplica solo al emitir, como indica el enunciado.

## Mejoras futuras

Las mejoras que podrían quedar a futuro son:

- Posible duplicación de pólizas por concurrencia. Uso ConcurrentHashMap y se podría duplicar si llegan 2 peticiones al mismo tiempo. Mi recomendación sería encapsular ambas operaciones en el repositorio mediante una operación atómica, por ejemplo saveIfAbsent, con quoteId como filtro.
- Persistencia en una base de datos (por ejemplo, Hibernate ORM Panache), ya que hoy los datos se pierden al reiniciar la aplicación. Gracias a la arquitectura hexagonal, solo habría que crear nuevas implementaciones de QuoteRepository y PolicyRepository en infrastructure, sin modificar el dominio ni los casos de uso.
- OpenAPI / Swagger: sería útil para documentar. (quarkus-smallrye-openapi)
- Agregaría seguridad, métricas y logs, que hoy están fuera del alcance del desafío (quarkus-smallrye-jwt,quarkus-micrometer y quarkus-logging-json)
- Uso @ApplicationScoped en los pricers del dominio. En una arquitectura hexagonal estricta, el dominio debería ser independiente del framework. Podría quitar las anotaciones del dominio y registrar los pricers desde una clase de configuración en infrastructure, con métodos @Produces.
- Casts explícitos en los Pricer. Se podrían reemplazar por pattern matching con instanceof (por ejemplo, `if (data instanceof AutoQuoteData auto)`), que valida el tipo y lo convierte en un solo paso, o por una solución con genéricos para mejorar la seguridad de tipos. Lo dejé así por simplicidad (KISS).
- Agregaría una prueba de integración con @QuarkusTest para los 3 endpoints.
- Si se cotiza un producto que no existe (ejemplo: "product": "AHORRO"), responde 400 sin mensaje. Se podría agregar un mapper con un mensaje claro.

Siguiendo los principios KISS y YAGNI, estos puntos fueron identificados, pero **decidí no implementarlos** para evitar agregar funcionalidad innecesaria que luego pueda generar costo de mantenimiento, ya que el desafío evalúa la calidad del diseño y no la cantidad de funcionalidades. El diseño actual permite incorporarlos más adelante sin reestructurar el código, porque es extensible y escalable.

## Glosario

| Español | Código |
|---|---|
| Cotización | Quote |
| Póliza | Policy |
| Emitir | emit |
| Prima | Premium |
| Prima base | basePremium |
| Prima convenida | agreedPremium |
| Recargo | Surcharge |
| Descuento | Discount |
| Ajuste de prima (recargo o descuento) | PremiumAdjustment |
