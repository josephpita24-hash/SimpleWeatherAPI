package Weather.WeatherAPI.SimpleWeatherAPI.Request;

public class saveTaskRequest {
    
    private String title;
    private String description;
    private String category;
    private String location;

    public String getTitle(){return title;}
    public String getDescription(){return description;}
    public String getCategory(){return category;}
    public String getLocation(){return location;}

    public void setTitle(String title){this.title = title;}
    public void setDescription(String description){this.description = description;}
    public void setCategory(String category){this.category = category;}
    public void setLocation(String location){this.location = location;}
}
