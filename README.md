# AutomFrame

[![Tests](https://github.com/Hugoch77/AutomationFrameworkJavaTestNG/actions/workflows/test.yml/badge.svg)](https://github.com/Hugoch77/AutomationFrameworkJavaTestNG/actions/workflows/test.yml)

Framework de automatización de UI y API en Java para practicar buenas prácticas de QA automation.

- **App bajo prueba (UI):** [SauceDemo](https://www.saucedemo.com/)
- **API bajo prueba:** [Restful-booker](https://restful-booker.herokuapp.com/)
- **Stack:** Java 21, Maven, Selenium 4, TestNG, RestAssured, Allure 3, Log4j2, Docker (Selenium Grid), GitHub Actions
- **Último reporte de Allure:** https://hugoch77.github.io/AutomationFrameworkJavaTestNG/

## Características

- Page Object Model con fluent API y waits explícitos (sin `Thread.sleep` ni implicit waits).
- `WebDriver` por hilo con `ThreadLocal`: ejecución en paralelo de métodos y de filas de DataProvider.
- Chrome, Firefox y Edge, en local o en Selenium Grid (`RemoteWebDriver`).
- Capa de API con RestAssured: cliente por recurso, modelos como records y Test Data Builder.
- Datos de prueba en JSON con `@DataProvider`.
- Reintento de tests fallidos (`IRetryAnalyzer` aplicado con `IAnnotationTransformer`).
- Captura de pantalla en fallos, adjunta al reporte de Allure con los pasos (`@Step`).
- Configuración en `config.properties`, sobrescribible con `-D`.
- CI en GitHub Actions y reporte publicado en GitHub Pages.

## Requisitos

- JDK 21 (Temurin)
- Maven 3.9+
- Google Chrome, Firefox o Edge instalado (para ejecución local)
- Docker (solo para Selenium Grid)

## Estructura

```
src/main/java/com/hugo/framework/
├── api/          # Clientes de API (RestAssured)
│   └── models/   # Modelos del JSON (records)
├── config/       # Lectura de configuración (config.properties y -D)
├── driver/       # Creación y ciclo de vida del WebDriver (local y remoto)
├── pages/        # Page Objects
└── utils/        # Utilidades transversales (JSON, capturas)
src/main/resources/          # config.properties y log4j2.xml
src/test/java/com/hugo/framework/
├── base/         # Clase base de los tests de UI (setup/teardown)
├── data/         # Modelos de datos de prueba y builders
├── listeners/    # Listeners de TestNG (logs, capturas, reintentos)
└── tests/        # Tests de UI y API
src/test/resources/
├── suites/       # Suites TestNG (smoke.xml, regression.xml)
└── testdata/     # Datos de prueba en JSON
.github/workflows/  # Pipeline de CI
docker-compose.yml  # Selenium Grid (hub + Chrome, Firefox, Edge)
```

## Configuración

Valores por defecto en `src/main/resources/config.properties`. Cualquier clave se puede sobrescribir con `-D<clave>=<valor>`.

| Clave | Por defecto | Descripción |
|---|---|---|
| `browser` | `chrome` | `chrome`, `firefox` o `edge` |
| `headless` | `false` | Navegador sin ventana |
| `remote` | `false` | Ejecutar en Selenium Grid |
| `grid.url` | `http://localhost:4444` | Dirección del hub del Grid |
| `base.url` | `https://www.saucedemo.com/` | URL de la app de UI |
| `api.base.url` | `https://restful-booker.herokuapp.com` | URL base de la API |
| `explicit.wait.seconds` | `10` | Tiempo máximo de los waits explícitos |
| `retry.count` | `1` | Reintentos de un test fallido |

Opciones de ejecución de Maven/TestNG:

| Propiedad | Por defecto | Descripción |
|---|---|---|
| `suite` | `regression` | Suite a ejecutar: `regression` o `smoke` |
| `threadCount` | `3` (en la suite) | Hilos para los métodos de test |

## Comandos

```bash
# Compilar el proyecto
mvn clean compile

# Ejecutar la suite de regresión (por defecto)
mvn clean test

# Ejecutar la suite smoke, sin ventana
mvn clean test -Dsuite=smoke -Dheadless=true

# Elegir navegador y número de hilos
mvn clean test -Dbrowser=firefox -DthreadCount=2
```

### Selenium Grid

```bash
# Levantar el Grid (hub + Chrome, Firefox y Edge)
docker compose up -d

# Ejecutar en el Grid
mvn clean test -Dremote=true -Dbrowser=chrome

# Apagar el Grid
docker compose down
```

- Panel del Grid: http://localhost:4444/ui
- Escritorio del nodo de Chrome (noVNC): http://localhost:7900 (contraseña: `secret`)

### Reporte de Allure

```bash
# Generar el reporte en target/site/allure-maven-plugin
mvn allure:report

# Generar el reporte y abrirlo en el navegador
mvn allure:serve
```

Los resultados se escriben en `target/allure-results`, las capturas de fallos en `target/screenshots` y los logs en `target/logs/automation.log`.

## CI/CD

El workflow `.github/workflows/test.yml` se ejecuta en cada push y pull request a `master`, y a mano desde la pestaña Actions:

1. Ejecuta la suite de regresión en headless en `ubuntu-latest`.
2. Sube `allure-results`, capturas y logs como artifact, aunque fallen los tests.
3. En los push a `master`, genera el reporte de Allure y lo publica en [GitHub Pages](https://hugoch77.github.io/AutomationFrameworkJavaTestNG/).
