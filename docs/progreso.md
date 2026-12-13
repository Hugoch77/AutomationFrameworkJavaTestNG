# Progreso del framework

Roadmap de tareas. Se marca `[x]` cuando la tarea está revisada y commiteada.

## Fase 0 — Estructura inicial

- [x] Estructura de carpetas y paquetes
- [x] `pom.xml` con dependencias y plugins estables
- [x] `.gitignore` (Maven + IntelliJ) y `README.md`
- [x] `mvn clean compile` funciona con la estructura vacía

## Fase 1 — Núcleo

- [ ] 1. `config.properties` y `ConfigReader` (los `-D` tienen prioridad sobre el archivo)
- [ ] 2. Enum `BrowserType`
- [ ] 3. `DriverFactory` con `ThreadLocal` (Chrome, Firefox, Edge; headless configurable)
- [ ] 4. `BasePage` con waits explícitos (click, type, getText, isDisplayed)
- [ ] 5. `LoginPage` e `InventoryPage` con fluent API
- [ ] 6. `BaseTest` con `@BeforeMethod` / `@AfterMethod`
- [ ] 7. `LoginTest` (login válido, usuario bloqueado, contraseña incorrecta) con grupos `smoke` / `regression`
- [ ] 8. Suites `smoke.xml` y `regression.xml`, y ejecución con `-Dsuite`

## Fase 2 — Robustez y reportes

- [ ] DataProvider con JSON
- [ ] Screenshots en fallos con `ITestListener`
- [ ] Log4j2
- [ ] Allure
- [ ] `IRetryAnalyzer` aplicado con `IAnnotationTransformer`
- [ ] Flujo de carrito y checkout

## Fase 3 — Escalar

- [ ] Ejecución en paralelo
- [ ] Capa de API con RestAssured (restful-booker)
- [ ] Builder para datos de prueba

## Fase 4 — CI/CD

- [ ] GitHub Actions en headless
- [ ] Selenium Grid con docker-compose y RemoteWebDriver
- [ ] Reporte de Allure en GitHub Pages
