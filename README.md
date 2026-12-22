# QA Java

Учебный проект с модульными тестами для классов `Animal`, `Feline`, `Cat` и `Lion`.
Тесты написаны на JUnit 5 (JUnit Jupiter) с использованием Mockito и оформлены для Allure Report.

## Стек

- Java 11
- Maven 3.6.3+
- JUnit Jupiter 5.11.4 (`junit-jupiter`)
- Mockito 5.20.0 (`mockito-core`, `mockito-junit-jupiter`)
- Allure Java 2.29.0 (`allure-junit5`, `aspectjweaver`)

## Структура

- `src/main/java/com/example` — тестируемый код.
- `src/test/java/com/example` — тесты в пакете, повторяющем пакет продакшн-кода:
  - `AnimalTest` — рацион и семейства базового класса `Animal`;
  - `CatTest` — звук и делегирование рациона в `Feline` (через мок);
  - `FelineTest` — рацион хищника, семейство и котята по умолчанию;
  - `FelineGetKittensParameterizedTest` — параметризованная проверка `getKittens(int)`;
  - `LionTest` — делегирование получения котят и рациона в `Feline`, проброс исключений;
  - `LionManeParameterizedTest` — зависимость наличия гривы от пола льва;
  - `LionInvalidSexParameterizedTest` — отклонение недопустимых значений пола;
- `src/test/resources` — ресурсы тестов:
  - `categories.json` — категории дефектов отчёта;
  - `META-INF/aop.xml` — регистрация `StepsAspects` для шагов `@Step`.

## Конфигурация запуска

- В `maven-surefire-plugin` (файл `pom.xml`) заданы каталог результатов Allure (`allure.results.directory`) и автоподключение расширений JUnit 5 (`junit.jupiter.extensions.autodetection.enabled=true`), которое передаёт аргументы parameterized-тестов в отчёт.

## Allure-оформление

- Иерархия поведения: `@Epic("Животные")` → `@Feature` по тестируемому классу → `@Story` по методу или сценарию.
- `@DisplayName` (JUnit Jupiter) и `@Description` (Allure) описывают проверяемое поведение на русском языке.
- `@Severity` расставляет приоритеты: `CRITICAL` у критичной бизнес-логики (рацион), `NORMAL` у валидации и делегирования, `MINOR` у простых свойств. Метку `severity` штатно формирует адаптер `allure-junit5`; собственное правило для этого не нужно.
- `@Tag("unit")` (JUnit Jupiter) помечает все тесты как модульные.
- Действия вынесены в шаги `@Step` с параметрами в названии.
- Параметризованные тесты построены на `@ParameterizedTest` и `@MethodSource`. Аргументы автоматически попадают в отчёт как параметры; русские имена параметров задаются аннотацией `@Param`.
- Моки создаются через `@ExtendWith(MockitoExtension.class)`, подготовка данных — через `@BeforeEach`.
- Негативные сценарии проверяют тип исключения и текст сообщения через `assertThrows`.

## Запуск

```bash
mvn clean test
mvn allure:report
```

Готовый HTML-отчёт открывается по пути:

```text
target/site/allure-maven-plugin/index.html
```

Для просмотра отчёта во встроенном веб-сервере можно выполнить:

```bash
mvn allure:serve
```

`mvn allure:report` скачивает локальный дистрибутив Allure CLI в `.allure/allure-2.29.0` (эта папка не коммитится). После первого запуска его можно использовать напрямую:

```powershell
.\.allure\allure-2.29.0\bin\allure.bat serve target\allure-results
```

## Требования

- JDK 11+
- Maven 3.6.3+
- При первом запуске нужен доступ к Maven Central для загрузки зависимостей.
