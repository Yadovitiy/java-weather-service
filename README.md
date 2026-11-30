# 🌤️ Сервис по получению метеорологических данных

![Java](https://img.shields.io/badge/Java-21-orange?logo=openjdk)
![Gson](https://img.shields.io/badge/Gson-2.10.1-blue)
![License](https://img.shields.io/badge/License-MIT-green)

Данный проект выполнен в рамках дисциплины «Основы программирования на Java» (НИЯУ МИФИ). 
Это консольное приложение, которое взаимодействует с API Яндекс Погоды для получения текущей погоды и прогноза.

## 📋 Функционал

Приложение выполняет следующие задачи:
*   **HTTP-запрос:** Отправляет GET-запрос к `https://api.weather.yandex.ru/v2/forecast` с параметрами широты (`lat`), долготы (`lon`) и количества дней прогноза (`limit`).
*   **Авторизация:** Передает API-ключ в заголовке `X-Yandex-Weather-Key`.
*   **Вывод данных:** Выводит в консоль полный JSON-ответ от сервиса в отформатированном виде (pretty-print).
*   **Анализ текущей погоды:** Извлекает и выводит текущую температуру из поля `fact.temp`.
*   **Анализ прогноза:** Вычисляет среднюю арифметическую температуру за указанное количество дней, используя поля `forecasts[*].parts.day.temp_avg`.

## 🛠 Технологии

*   **Java (OpenJDK 21)**
*   **Gson 2.10.1** — библиотека для парсинга JSON.
*   **java.net.http.HttpClient** — встроенный HTTP-клиент Java (Java 11+).
*   **VS Code** — среда разработки.

## 🚀 Инструкция по запуску

### 1. Клонирование репозитория
```bash
git clone https://github.com/Yadovitiy/java-weather-service.git
cd java-weather-service
```

### 2. Настройка API-ключа
Для работы сервиса необходим действующий API-ключ от Яндекс Погоды.
1. Получите ключ в [консоли разработчика](https://yandex.ru/pogoda/b2b/console/home).
2. Откройте файл `src/WeatherService.java`.
3. Найдите константу `API_KEY` и замените её значение на ваш реальный ключ:   `private static final String API_KEY = "ВАШ_API_КЛЮЧ_ЯНДЕКС_ПОГОДЫ";`

### 3. Подготовка зависимостей
Убедитесь, что библиотека `gson-2.10.1.jar` находится в папке `lib/`.
Если вы используете VS Code, добавьте её в `Referenced Libraries`:
*   Откройте панель `JAVA PROJECTS`.
*   Найдите раздел `Referenced Libraries`.
*   Нажмите `+` и выберите файл `lib/gson-2.10.1.jar`.

### 4. Компиляция и запуск
Скомпилируйте проект в папку `bin` (с учетом библиотеки в `lib`):
*   **Для Windows:** `javac -cp "lib/gson-2.10.1.jar" -d bin src/WeatherService.java`
*   **Для Linux/Mac:** `javac -cp "lib/gson-2.10.1.jar" -d bin src/WeatherService.java`

Запустите приложение:
*   **Для Windows:** `java -cp "bin;lib/gson-2.10.1.jar" WeatherService`
*   **Для Linux/Mac:** `java -cp "bin:lib/gson-2.10.1.jar" WeatherService`

## 📊 Пример вывода

В консоль будет выведен отформатированный JSON-ответ, а затем результаты анализа:
**Полный ответ от API:** (выводится большой JSON)
**Текущая температура:** `Температура сейчас: -6°C`
**Средняя температура по прогнозу:** `Средняя температура за 3 дн.: -5.00°C`

