package Weather.WeatherAPI.SimpleWeatherAPI.Data;

/**
 * userTaskWeather class represents a user task entity in the SimpleWeatherAPI application.
 * This class is mapped to the "user_tasks_weather" collection in MongoDB and handles user task information.
 * 
 * Attributes:
 * - taskid: Unique identifier for the user task
 * - taskOwner: User who owns the task
 * - title: Title of the user task
 * - description: Description of the user task
 * - category: Category to which the user task belongs
 * - weatherData: HashMap containing weather data related to the user task
 * 
 * This class provides getter and setter methods for all fields to facilitate
 * data access and manipulation within the application.
 * 
 * Thanks for your contributions.
 */

import java.util.HashMap;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "user_tasks_weather")
public class userTaskWeather {

    @Id
    private String taskid;
    private String taskOwner;
    private String title;
    private String description;
    private String category;
    private HashMap<String, ?> weatherData;
    private HashMap<String, ?> weatherInfo;


    public String gettaskOwner() { return taskOwner; }
    public void settaskOwner(String taskOwner) { this.taskOwner = taskOwner; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public HashMap<String, ?> getWeatherData() { return weatherData; }
    public void setWeatherData(HashMap<String, ?> weatherData) { this.weatherData = weatherData; }

    public HashMap<String, ?> getWeatherInfo() { return weatherInfo; }
    public void setWeatherInfo(HashMap<String, ?> weatherInfo) { this.weatherInfo = weatherInfo; }

    
     
}
