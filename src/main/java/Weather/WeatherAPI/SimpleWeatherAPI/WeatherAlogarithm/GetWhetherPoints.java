package Weather.WeatherAPI.SimpleWeatherAPI.WeatherAlogarithm;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

import org.springframework.stereotype.Service;
@Service
public class GetWhetherPoints {
    
    //Fetch the weather information from the API 
    public String getWhetherPoints(String location) {
                    String res = null;
        try {
            String encodedWord = URLEncoder.encode(location, StandardCharsets.UTF_8);
            URI uri = new URI( "https://geocoding-api.open-meteo.com/v1/search?name=" + encodedWord + "&count=1&language=en&format=json");

            
            HttpURLConnection connection = (HttpURLConnection) uri.toURL().openConnection();
            connection.setRequestMethod("GET");
            connection.setRequestProperty("User-Agent", "Mozilla/5.0");

            if (connection.getResponseCode() == HttpURLConnection.HTTP_OK) {
                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(connection.getInputStream()));

                StringBuilder response = new StringBuilder();
                String line;

                while ((line = reader.readLine()) != null) {
                    response.append(line);
                }
                reader.close();
                res = response.toString();
            } else {
                // Ignore
               return res;
            }

        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Error fetching word: " + e.getMessage());
        }
        
        return res;

    }

    // Get city name
    public HashMap<String, ?> getcity(String WhetherInfo){
        JSONParser parser = new JSONParser();
        try {
            Object obj = parser.parse(WhetherInfo);
            JSONArray results = (JSONArray) ((JSONObject) obj).get("results");
            if (results != null && !results.isEmpty()) {
               JSONObject cityInfo = (JSONObject) results.get(0);
               HashMap<String, Object> InfoWeatherCity = new HashMap<>();
               InfoWeatherCity.put("name", (String) cityInfo.get("name"));
               InfoWeatherCity.put("latitude", cityInfo.get("latitude"));
               InfoWeatherCity.put("longitude", cityInfo.get("longitude"));
               InfoWeatherCity.put("population", String.valueOf(cityInfo.get("population")));
               InfoWeatherCity.put("country", String.valueOf(cityInfo.get("country")));
               return InfoWeatherCity;
            }
        } catch (org.json.simple.parser.ParseException e) {
            e.printStackTrace();
        }
        return null;
    }
}
