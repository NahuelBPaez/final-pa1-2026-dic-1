# Examen Final / TPI - Programación Avanzada I
## Ing. y Lic. en Sistemas
### Universidad Nacional de Chilecito
#### Asignatura: Programación Avanzada I — Turno Diciembre 2026

# Módulo Flota de Vehículos: Microservicio de Gestión

## Objetivo

Diseñar e implementar un microservicio completo para la gestión de una flota de vehículos aplicando **Clean Architecture (Hexagonal)**, **Principios SOLID** y **Test-Driven Development (TDD)** en todas sus capas (`core` y `adapter`).

- **Tiempo de resolución**: **2 horas reloj**.

---

## Punto de Partida (Base Provista y Fase RED de TDD)

El proyecto cuenta con la estructura completa de carpetas Maven (`core` y `adapter`), las clases base de infraestructura y **tests unitarios precargados**:

- **Infraestructura resuelta (~15%)**:
  - `pom.xml` multi-módulo (Java 21, Spring Boot 3.2.5, JUnit Jupiter 5, Mockito 5).
  - `AdapterApplication`, `ServletInitializer`, `application.properties` (H2 en memoria por defecto y configuración comentada para PostgreSQL).
  - `GeneralExceptionHandler` base, `DataBaseException`, `FailedMapperException` y `.gitignore`.
- **Tests precargados con error de compilación intencional (Fase RED)**:
  - `core/src/test/java/model/VehiculoUnitTest.java`
  - `core/src/test/java/usecase/RegistrarVehiculoUseCaseTest.java`
  - `adapter/src/test/java/ar/edu/undec/adapter/factory/FactoryVehiculoAdapter.java`
  - `adapter/src/test/java/ar/edu/undec/adapter/data/vehiculo/RegistrarVehiculoDataTest.java`
  - `adapter/src/test/java/ar/edu/undec/adapter/service/vehiculo/RegistrarVehiculoControllerTest.java`

> ⚠️ **IMPORTANTE**:
> 1. **Las clases de dominio, casos de uso, repositorios, entidades JPA, DTOs, mappers y controllers NO existen aún.** Los tests precargados provocan un **error de compilación intencional** para que construyas las clases partiendo desde los tests (ciclo **Red -> Green -> Refactor**).
> 2. **Los tests precargados NO cubren todos los escenarios del enunciado.** Deberás diseñar y agregar los tests unitarios faltantes tanto en `core` como en `adapter` antes de implementar cada nueva funcionalidad.

---

## Consigna

### 1. Dominio y Reglas de Negocio (`core`)

Implementar la entidad `Vehiculo` y el enum `TipoVehiculo` (`AUTO`, `CAMIONETA`, `UTILITARIO`) con los siguientes atributos:

- `id`: identificador único de tipo `UUID`, generado por la lógica de dominio en `Vehiculo.factory(...)` (no por base de datos). Obligatorio en `Vehiculo.reconstruir(...)`.
- `patente`: código de identificación del vehículo (`String`).
- `marca`: marca del vehículo (`String`).
- `fechaIngreso`: fecha de incorporación a la flota (`LocalDate`).
- `tipo`: categoría del vehículo (`TipoVehiculo`).
- `tarifaDiaria`: valor del alquiler diario (`double`).

Restricciones de negocio a validar mediante excepciones personalizadas:

- Todos los atributos son obligatorios (no nulos; las cadenas no pueden estar vacías o en blanco).
- La `patente` debe respetar el formato: 2 letras mayúsculas, 3 dígitos y 2 letras mayúsculas (ej. `AB123CD`).
- La `fechaIngreso` no puede ser posterior a la fecha actual (`LocalDate.now()`).
- La `tarifaDiaria` debe ser mayor a `0` y respetar los mínimos según el tipo:
  - `AUTO`: mínimo \$30.000
  - `UTILITARIO`: mínimo \$45.000
  - `CAMIONETA`: mínimo \$55.000

---

### 2. Casos de Uso (`core`)

1. **Registrar Vehículo** (`RegistrarVehiculoUseCase`):
   - Verifica mediante el puerto `RegistrarVehiculoRepository` que no exista otro vehículo con la misma patente. Si ya existe, lanza `VehiculoDuplicadoException`.
   - Persiste el vehículo y lo retorna.

2. **Listar Vehículos** (`ListarVehiculosUseCase`):
   - Retorna el listado de vehículos registrados a través de su puerto de salida.

3. **Buscar Vehículo por Patente** (`BuscarVehiculoPorPatenteUseCase`):
   - Consulta al repositorio por la patente solicitada.
   - Si no existe, lanza una excepción personalizada (`VehiculoNoEncontradoException`).

---

### 3. Adaptadores de Infraestructura (`adapter`)

1. **Adaptador de Persistencia (`data/vehiculo`)**:
   - Modelar `VehiculoEntity` (JPA) separada de `Vehiculo` (dominio), `VehiculoRepositoryJpa` (`CrudRepository`) y `VehiculoDataMapper`.
   - Implementar los puertos de salida en `repoimplementacion` capturando fallas de acceso a datos mediante `DataBaseException`.

2. **Adaptador Web y Configuración (`service/vehiculo` y `handler`)**:
   - Configurar `BeanConfig` (`@Configuration`) exponiendo cada caso de uso mediante `@Bean` retornando su interfaz de entrada (`Input`).
   - Implementar `VehiculoDTO`, `VehiculoServiceMapper` y los endpoints REST:
     - `POST /vehiculos` -> código `201 Created` con el vehículo creado.
     - `GET /vehiculos` -> código `200 OK` (o `204 No Content` si no hay registros).
     - `GET /vehiculos/{patente}` -> código `200 OK` con el vehículo encontrado.
   - Completar `GeneralExceptionHandler` (`@ControllerAdvice`) mapeando excepciones de dominio (`400 Bad Request`), duplicado (`409 Conflict` o `400 Bad Request`) y recurso no encontrado (`404 Not Found`).

---

## Arquitectura

```text
final-dic-2026-1/
├── core/
│   └── src/main/java/vehiculo/
│       ├── exception/
│       ├── input/
│       ├── modelo/
│       ├── output/
│       └── usecase/
└── adapter/
    └── src/main/java/ar/edu/undec/adapter/
        ├── handler/
        ├── data/
        │   ├── exception/
        │   └── vehiculo/ (crud, mapper, model, repoimplementacion)
        └── service/
            └── vehiculo/ (beanconfig, controller, mapper, model)
```

**Regla de oro**: El módulo `core` debe mantenerse 100% libre de dependencias de Spring o JPA.

---

## Proceso Obligatorio de TDD y Entrega

- Trabajar aplicando el ciclo **Red -> Green -> Refactor**: primero hacer compilar y pasar los tests precargados; luego escribir tests nuevos (`test: ...`) para los escenarios faltantes antes de implementar su código productivo (`feat: ...`).
- Trabajar en una rama `feature/final-dic-2026`.
- Abrir un único **Pull Request** desde `feature/final-dic-2026` hacia `main`.
- **Higiene del Repositorio y `.gitignore`**: Está prohibido subir archivos de IDE (`.idea/`, `.vscode/`, `*.iml`), compilados (`target/`, `*.class`) o temporales. Todo debe quedar filtrado por `.gitignore`.

> ⚠️ **ATENCIÓN - REGLA OBLIGATORIA SOBRE EL PULL REQUEST:**
> **BAJO NINGÚN CONCEPTO DEBEN MERGEAR NI CERRAR EL PULL REQUEST HACIA `main`.**
> El Pull Request debe permanecer **ABIERTO** hasta que el equipo docente finalice la evaluación.

---

## Criterios de Evaluación

1. **Metodología TDD (Eliminatorio)**: construcción desde los tests precargados y commits de nuevos tests previos a cada implementación faltante.
2. **Clean Architecture y SOLID**: aislamiento total del módulo `core`, uso de `BeanConfig` devolviendo interfaces `Input` e inversión de dependencias.
3. **Cobertura de Pruebas**: tests unitarios completos en `core` (entidad y 3 casos de uso) y en `adapter` (controladores y persistencia).
4. **Manejo de Excepciones**: excepciones semánticas en dominio y correcta traducción HTTP en `GeneralExceptionHandler`.
5. **Higiene de Repositorio (`.gitignore`)**: ausencia absoluta de `target/`, `.idea/`, `.vscode/`, `*.iml`, etc.
6. **Compilación y Tests**: al finalizar el examen, el proyecto debe compilar sin errores y superar el 100% de los tests con `mvn test`.
