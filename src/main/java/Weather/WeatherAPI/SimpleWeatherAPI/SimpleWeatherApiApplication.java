package Weather.WeatherAPI.SimpleWeatherAPI;

import java.util.HashMap;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.system.SystemProperties;

import Weather.WeatherAPI.SimpleWeatherAPI.WeatherAlogarithm.GetWetherInfo;
import Weather.WeatherAPI.SimpleWeatherAPI.WeatherAlogarithm.GetWhetherPoints;

@SpringBootApplication
public class SimpleWeatherApiApplication {

	private GetWhetherPoints getWhetherPoints;
    private GetWetherInfo getWetherInfo;

    public SimpleWeatherApiApplication(GetWhetherPoints getWhetherPoints, GetWetherInfo getWetherInfo) {
        this.getWhetherPoints = getWhetherPoints;
        this.getWetherInfo = getWetherInfo;
    }

    public double getlatitude(String location) {
        return (double) getWhetherPoints.getcity(getWhetherPoints.getWhetherPoints(location)).get("latitude");
    }

    public double getlongitude(String location) {
        return (double) getWhetherPoints.getcity(getWhetherPoints.getWhetherPoints(location)).get("longitude");
    }


	public static void main(String[] args) {
		SpringApplication.run(SimpleWeatherApiApplication.class, args);

}
}
