# Проект автоматизированного тестирования

Проект содержит автоматизированные тесты для веб-приложения (Wikipedia) и мобильного Android-приложения (Wikipedia) с использованием Selenium WebDriver, Appium и TestNG.

## Структура проекта

```
testing/
├── pom.xml                          # Конфигурация Maven с зависимостями
├── README.md                        # Документация проекта
├── src/
│   ├── main/
│   │   └── java/
│   │       └── org/example/
│   │           └── Main.java
│   └── test/
│       ├── java/
│       │   └── org/example/
│       │       ├── pages/
│       │       │   ├── web/         # Page Objects для веб-тестов
│       │       │   │   ├── BasePage.java
│       │       │   │   ├── HomePage.java
│       │       │   │   ├── SearchResultsPage.java
│       │       │   │   └── ArticlePage.java
│       │       │   └── mobile/      # Page Objects для мобильных тестов
│       │       │       ├── BaseMobilePage.java
│       │       │       ├── MainPage.java
│       │       │       ├── SearchResultsPage.java
│       │       │       └── ArticlePage.java
│       │       ├── tests/
│       │       │   ├── web/         # Веб-тесты
│       │       │   │   ├── WebTestBase.java
│       │       │   │   └── WikipediaWebTests.java
│       │       │   └── mobile/      # Мобильные тесты
│       │       │       ├── MobileTestBase.java
│       │       │       └── WikipediaMobileTests.java
│       │       └── utils/           # Утилиты
│       │           ├── WebDriverManagerUtil.java
│       │           └── AppiumDriverManager.java
│       └── resources/
│           ├── config.properties     # Конфигурационные параметры
│           ├── testng.xml           # Конфигурация TestNG (все тесты)
│           ├── testng-web.xml       # Конфигурация TestNG (только веб)
│           └── testng-mobile.xml    # Конфигурация TestNG (только мобильные)
└── target/                          # Скомпилированные классы и отчеты
```

## Технологический стек

- **Язык**: Java 17
- **Сборка**: Maven
- **Веб-тестирование**: 
  - Selenium WebDriver 4.15.0
  - TestNG 7.8.0
  - WebDriverManager 5.9.2 (обновлено для исправления уязвимостей)
- **Мобильное тестирование**:
  - Appium Java Client 9.0.0
  - TestNG 7.8.0

## Требования к окружению

### Общие требования
- JDK 17
- Maven 3.6 или выше

### Для веб-тестов
- Браузер Chrome, Firefox или Edge (WebDriverManager автоматически загрузит драйверы)

### Для мобильных тестов
- Appium Server (версия 2.x) или Appium Desktop
- Android SDK
- Android эмулятор или реальное Android устройство
- Установленное приложение Wikipedia на устройстве/эмуляторе

## Установка и настройка

### 1. Клонирование репозитория

```bash
git clone <repository-url> .
```

### 2. Установка зависимостей

Maven автоматически загрузит все необходимые зависимости при первой сборке:

```bash
mvn clean install
```

### 3. Настройка для мобильных тестов

#### Установка Appium Server

**Вариант 1: Через npm**
```bash
npm install -g appium
npm install -g appium-doctor
appium-doctor --android
```

**Вариант 2: Appium Desktop**
Скачайте и установите Appium Desktop с [официального сайта](https://github.com/appium/appium-desktop/releases)

#### Настройка Android эмулятора

1. Установите Android Studio
2. Создайте Android Virtual Device (AVD) через AVD Manager
3. Запустите эмулятор

#### Установка Wikipedia приложения

**Вариант 1: Через Google Play на эмуляторе**
- Откройте Google Play на эмуляторе
- Найдите и установите "Wikipedia"

**Вариант 2: Через APK**
```bash
# Скачайте APK с официального источника
adb install wikipedia.apk
```

#### Настройка capabilities

Откройте файл `src/test/java/org/example/utils/AppiumDriverManager.java` и при необходимости измените:
- `deviceName` - имя вашего устройства/эмулятора (можно узнать через `adb devices`)
- `appPackage` и `appActivity` - если используете другой способ запуска приложения

## Запуск тестов

### Запуск веб-тестов

**Через Maven (все веб-тесты):**
```bash
mvn test -DsuiteXmlFile=src/test/resources/testng-web.xml
```

**Через Maven (конкретный класс):**
```bash
mvn test -Dtest=WikipediaWebTests
```

**Через Maven с указанием браузера:**
```bash
mvn test -Dtest=WikipediaWebTests -Dbrowser=chrome
mvn test -Dtest=WikipediaWebTests -Dbrowser=firefox
mvn test -Dtest=WikipediaWebTests -Dbrowser=edge
```

**Через IDE:**
- Откройте файл `src/test/resources/testng-web.xml`
- Запустите как TestNG Suite

### Запуск мобильных тестов

**Важно:** Перед запуском мобильных тестов убедитесь, что:
1. Appium Server запущен (`appium` в терминале или через Appium Desktop)
2. Android эмулятор запущен или устройство подключено
3. Приложение Wikipedia установлено

**Проверка подключения устройства:**
```bash
adb devices
```

**Запуск Appium Server:**
```bash
appium
```

**Через Maven:**
```bash
mvn test -DsuiteXmlFile=src/test/resources/testng-mobile.xml
```

**Через IDE:**
- Откройте файл `src/test/resources/testng-mobile.xml`
- Запустите как TestNG Suite

### Запуск всех тестов

```bash
mvn test
```

Или используйте `src/test/resources/testng.xml` (по умолчанию мобильные тесты закомментированы)

## Описание тестов

### Веб-тесты (6 сценариев)

1. **testHomePageOpens** - Проверка открытия главной страницы Wikipedia
   - Проверяет отображение поля поиска
   - Проверяет отображение секции языков

2. **testSearchArticle** - Проверка поиска статьи по ключевому слову
   - Выполняет поиск по запросу "Java"
   - Проверяет отображение результатов поиска

3. **testArticleContentDisplay** - Проверка открытия статьи и отображения контента
   - Открывает статью "Selenium"
   - Проверяет наличие заголовка и первого абзаца

4. **testInternalLinkNavigation** - Проверка навигации по внутренним ссылкам
   - Открывает статью "TestNG"
   - Переходит по внутренней ссылке
   - Проверяет, что открылась другая статья

5. **testSearchFromArticlePage** - Проверка поиска с разных страниц
   - Выполняет поиск "Maven", затем "Gradle"
   - Проверяет корректность переключения между статьями

6. **testPageTitleCorrectness** - Проверка корректности заголовка страницы
   - Проверяет соответствие заголовка статьи и заголовка страницы браузера

### Мобильные тесты (5 сценариев)

1. **testMainScreenDisplay** - Проверка отображения главного экрана приложения
   - Проверяет наличие основных элементов интерфейса

2. **testSearchArticle** - Проверка поиска статьи по ключевому слову
   - Выполняет поиск "Java"
   - Проверяет наличие результатов поиска

3. **testOpenArticleAndCheckTitle** - Проверка открытия статьи и отображения заголовка
   - Выполняет поиск "Selenium"
   - Открывает первую статью из результатов
   - Проверяет корректность заголовка

4. **testScrollArticleAndCheckContent** - Проверка прокрутки статьи и отображения контента
   - Открывает статью "TestNG"
   - Выполняет прокрутку вниз
   - Проверяет, что контент остается видимым

5. **testMultipleSearches** - Проверка поиска нескольких статей подряд
   - Выполняет поиск "Maven", затем "Gradle"
   - Проверяет, что результаты отличаются

## Архитектура проекта

### Page Object Model (POM)

Проект использует паттерн Page Object Model для улучшения поддерживаемости кода:

- **BasePage / BaseMobilePage** - базовые классы с общими методами
- **Page Objects** - классы, описывающие страницы/экраны приложения
- **Tests** - тестовые классы, использующие Page Objects

### Утилиты

- **WebDriverManagerUtil** - управление WebDriver для веб-тестов
- **AppiumDriverManager** - управление AppiumDriver для мобильных тестов

## Конфигурация

### config.properties

Файл содержит настройки для тестов:
- URL веб-сайта
- Таймауты
- Настройки Appium
- Параметры Android устройства

### TestNG конфигурации

- `testng.xml` - все тесты (мобильные закомментированы по умолчанию)
- `testng-web.xml` - только веб-тесты
- `testng-mobile.xml` - только мобильные тесты

## Устранение неполадок

### Веб-тесты не запускаются

1. Проверьте версию Java: `java -version`
2. Проверьте версию Maven: `mvn -version`
3. Убедитесь, что браузер установлен
4. Проверьте интернет-соединение (для загрузки драйверов)

### Мобильные тесты не запускаются

1. **Appium Server не запущен:**
   ```bash
   appium
   ```

2. **Устройство не подключено:**
   ```bash
   adb devices
   ```
   Если устройство не отображается, проверьте USB-отладку на устройстве

3. **Неправильное имя устройства:**
   - Узнайте имя через `adb devices`
   - Обновите `deviceName` в `AppiumDriverManager.java`

4. **Приложение не установлено:**
   ```bash
   adb install wikipedia.apk
   ```

5. **Неправильные capabilities:**
   - Проверьте `appPackage` и `appActivity`
   - Можно узнать через: `adb shell dumpsys window | grep -E 'mCurrentFocus'`

### Тесты падают из-за таймаутов

Увеличьте таймауты в:
- `WebDriverManagerUtil.java` (implicitlyWait)
- `BasePage.java` и `BaseMobilePage.java` (WebDriverWait)
- `AppiumDriverManager.java` (implicitlyWait)

## Отчеты

После запуска тестов отчеты TestNG находятся в:
```
target/surefire-reports/
```

## Дополнительная информация

### Поддержка браузеров

По умолчанию используется Chrome. Для использования другого браузера:
```bash
mvn test -Dbrowser=firefox
mvn test -Dbrowser=edge
```

### Параллельный запуск

Для параллельного запуска тестов измените `parallel="false"` на `parallel="tests"` в файлах testng.xml
