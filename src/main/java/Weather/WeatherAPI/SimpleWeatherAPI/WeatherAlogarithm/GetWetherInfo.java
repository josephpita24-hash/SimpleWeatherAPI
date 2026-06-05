package Weather.WeatherAPI.SimpleWeatherAPI.WeatherAlogarithm;

import java.util.HashMap;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.springframework.stereotype.Service;

@Service
public class GetWetherInfo {

    // https://api.open-meteo.com/v1/forecast?latitude=52.52&longitude=13.41&current=temperature_2m&timezone=auto&forecast_days=1
    public String getWhetherInfo(Double latitude, Double longitude) {
        String apiUrl = "https://api.open-meteo.com/v1/forecast?latitude=" + latitude + "&longitude=" + longitude
                + "&current=temperature_2m,relative_humidity_2m,apparent_temperature,is_day,wind_speed_10m,wind_direction_10m,wind_gusts_10m,precipitation,rain,showers,snowfall&timezone=auto&forecast_days=1";
        String responseString = null;

        try {
            java.net.URL url = new java.net.URL(apiUrl);
            java.net.HttpURLConnection connection = (java.net.HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");
            connection.setRequestProperty("User-Agent", "Mozilla/5.0");

            if (connection.getResponseCode() == java.net.HttpURLConnection.HTTP_OK) {
                java.io.BufferedReader reader = new java.io.BufferedReader(
                        new java.io.InputStreamReader(connection.getInputStream()));

                StringBuilder response = new StringBuilder();
                String line;

                while ((line = reader.readLine()) != null) {
                    response.append(line);
                }
                reader.close();
                responseString = response.toString();

            } else {
                return responseString;
            }

        } catch (Exception e) {
            e.printStackTrace();
            return e.getMessage();
        }
        return responseString;

    }

    // Get wether info in a more readable way
    public HashMap<String, String> arrangeWhetherInfo(String WhetherInfo) {
        JSONParser parser = new JSONParser();
        HashMap<String, String> InfoWeather = new HashMap<>();
        try {
            Object obj = parser.parse(WhetherInfo);
            JSONObject current = (JSONObject) ((JSONObject) obj).get("current");

            String temperature = safeGetString(current, "temperature_2m", "N/A");
            String humidity = safeGetString(current, "relative_humidity_2m", "N/A");
            String windSpeed = safeGetString(current, "wind_speed_10m", "N/A");
            String precipitation = safeGetString(current, "precipitation", "0");
            String weatherCode = safeGetString(current, "weather_code", "N/A");
            String rain = safeGetString(current, "rain", "0");
            String showers = safeGetString(current, "showers", "0");
            String snowfall = safeGetString(current, "snowfall", "0");

            int is_day = Integer.parseInt(safeGetString(current, "is_day", "0"));

            InfoWeather.put("temperature", temperature + "°C");
            InfoWeather.put("humidity", humidity + "%");
            InfoWeather.put("windSpeed", windSpeed + " km/h");
            InfoWeather.put("precipitation", precipitation.equals("0") ? "no ,precipitation" : "yes ,precipitation");
            InfoWeather.put("is_day", is_day == 1 ? " day " : " night ");
            InfoWeather.put("weatherCode", weatherCode);
            InfoWeather.put("rain", rain.equals("0") ? "no ,rain" : "yes ,rain");
            InfoWeather.put("showers", showers.equals("0") ? "no ,showers" : "yes ,showers");
            InfoWeather.put("snowfall", snowfall.equals("0") ? "no ,snowfall" : "yes ,snowfall");
            return InfoWeather;
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Error parsing weather info: " + e.getMessage());
            return InfoWeather;
        }
    }

    private String safeGetString(JSONObject obj, String key, String defaultValue) {
        Object value = obj.get(key);
        return value != null ? value.toString() : defaultValue;
    }

    // test

}
