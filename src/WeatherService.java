import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
// Импорты для Gson (библиотека для парсинга JSON)
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class WeatherService {

    // ВСТАВЬТЕ СЮДА ВАШ КЛЮЧ
    private static final String API_KEY = "ВАШ_API_КЛЮЧ_ЯНДЕКС_ПОГОДЫ";

    private static final String API_URL = "https://api.weather.yandex.ru/v2/forecast";

    // Координаты (по умолчанию Москва)
    private static final double LAT = 55.75;
    private static final double LON = 37.62;
    private static final int LIMIT = 3; // Количество суток для прогноза

    public static void main(String[] args) {
        // 1. Формируем URL с параметрами
        String urlString = String.format("%s?lat=%s&lon=%s&limit=%d", API_URL, LAT, LON, LIMIT);
        System.out.println("Запрос к API: " + urlString);

        // 2. Создаем HTTP-клиент и запрос
        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(urlString))
                .header("X-Yandex-Weather-Key", API_KEY)
                .GET()
                .build();

        try {
            // 3. Отправляем запрос
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            // Проверяем статус ответа
            if (response.statusCode() != 200) {
                System.out.println("Ошибка API. Код ответа: " + response.statusCode());
                System.out.println("Ответ сервера: " + response.body());
                return;
            }

            String jsonResponse = response.body();

            // 4. Вывод полного JSON-ответа «как есть»
            System.out.println("\n=== ПОЛНЫЙ ОТВЕТ ОТ API ===");
            Gson gson = new GsonBuilder().setPrettyPrinting().create();
            JsonElement jsonElement = JsonParser.parseString(jsonResponse);
            String prettyJson = gson.toJson(jsonElement);

            System.out.println(prettyJson);

            // 5. Парсинг и извлечение данных с помощью Gson
            parseAndPrintWeatherData(jsonResponse);

        } catch (Exception e) {
            System.err.println("Произошла ошибка при выполнении запроса: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static void parseAndPrintWeatherData(String jsonString) {
        // Парсим всю строку в JsonObject
        JsonObject root = JsonParser.parseString(jsonString).getAsJsonObject();

        // Извлекаем текущую температуру (fact -> temp)
        JsonObject fact = root.getAsJsonObject("fact");
        if (fact != null && fact.has("temp")) {
            int currentTemp = fact.get("temp").getAsInt();
            System.out.println("\n=== ТЕКУЩАЯ ТЕМПЕРАТУРА ===");
            System.out.println("Температура сейчас: " + currentTemp + "°C");
        }

        // Извлекаем среднюю температуру по прогнозу (forecasts -> parts -> day ->
        // temp_avg)
        JsonArray forecasts = root.getAsJsonArray("forecasts");
        if (forecasts != null) {
            List<Double> avgTemps = new ArrayList<>();

            // Берем первые LIMIT элементов (или меньше, если API вернул меньше)
            int daysToProcess = Math.min(LIMIT, forecasts.size());

            for (int i = 0; i < daysToProcess; i++) {
                JsonObject forecastDay = forecasts.get(i).getAsJsonObject();
                JsonObject parts = forecastDay.getAsJsonObject("parts");
                if (parts != null && parts.has("day")) {
                    JsonObject day = parts.getAsJsonObject("day");
                    if (day != null && day.has("temp_avg")) {
                        double tempAvg = day.get("temp_avg").getAsDouble();
                        avgTemps.add(tempAvg);
                    }
                }
            }

            // Считаем среднее арифметическое
            if (!avgTemps.isEmpty()) {
                double sum = 0;
                for (Double temp : avgTemps) {
                    sum += temp;
                }
                double average = sum / avgTemps.size();

                System.out.println("\n=== СРЕДНЯЯ ТЕМПЕРАТУРА ПО ПРОГНОЗУ ===");
                System.out.printf(Locale.US, "Средняя температура за %d дн.: %.2f°C%n", avgTemps.size(), average);
            }
        }
    }
}