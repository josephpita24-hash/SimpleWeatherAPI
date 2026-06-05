package Weather.WeatherAPI.SimpleWeatherAPI.Controllers;

import java.util.HashMap;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import Weather.WeatherAPI.SimpleWeatherAPI.WeatherAlogarithm.GetWetherInfo;
import Weather.WeatherAPI.SimpleWeatherAPI.WeatherAlogarithm.GetWhetherPoints;

@RestController
@RequestMapping("/weather")
public class WeatherController {

    private GetWhetherPoints getWhetherPoints;
    private GetWetherInfo getWetherInfo;

    public WeatherController(GetWhetherPoints getWhetherPoints, GetWetherInfo getWetherInfo) {
        this.getWhetherPoints = getWhetherPoints;
        this.getWetherInfo = getWetherInfo;
    }

    public double getlatitude(String location) {
        return (double) getWhetherPoints.getcity(getWhetherPoints.getWhetherPoints(location)).get("latitude");
    }

    public double getlongitude(String location) {
        return (double) getWhetherPoints.getcity(getWhetherPoints.getWhetherPoints(location)).get("longitude");
    }

    // Search for weather information based on location
    @GetMapping("/searchWeather")
    public HashMap<String, Object> searchWeatherByLocation(@RequestParam("location") String location) {

        HashMap<String, Object> response = new HashMap<>();
        try {
            String whetherPointsInfo = getWhetherPoints.getWhetherPoints(location);
            HashMap<String, ?> cityInfo = getWhetherPoints.getcity(whetherPointsInfo);
            HashMap<String, String> whetherInfo = getWetherInfo.arrangeWhetherInfo(getWetherInfo.getWhetherInfo(getlatitude(location), getlongitude(location)));

            response.put("cityInfo", cityInfo);
            response.put("whetherInfo", whetherInfo);
        } catch (Exception e) {
            response.put("error", "An error occurred while fetching weather information: " + e.getMessage());
        }

        return response;
    }
}
