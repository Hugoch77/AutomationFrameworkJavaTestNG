# AutomFrame

Framework de automatización de UI en Java para practicar buenas prácticas de QA automation.

- **App bajo prueba:** [SauceDemo](https://www.saucedemo.com/)
- **Stack:** Java 21, Maven, Selenium 4, TestNG, Page Object Model

## Requisitos

- JDK 21 (Temurin)
- Maven 3.9+
- Google Chrome, Firefox o Edge instalado

## Estructura

```
src/main/java/com/hugo/framework/
├── config/   # Lectura de configuración (config.properties y -D)
├── driver/   # Creación y ciclo de vida del WebDriver
├── pages/    # Page Objects
└── utils/    # Utilidades transversales
src/main/resources/          # Recursos del framework
src/test/java/com/hugo/framework/
├── base/     # Clases base de tests (setup/teardown)
└── tests/    # Tests
src/test/resources/
├── suites/   # Suites TestNG (smoke.xml, regression.xml)
└── testdata/ # Datos de prueba
docs/         # Progreso del proyecto y decisiones de diseño
```

## Comandos

```bash
# Compilar el proyecto
mvn clean compile
```

## Progreso

Ver [docs/progreso.md](docs/progreso.md) para el roadmap y el estado de cada tarea.
