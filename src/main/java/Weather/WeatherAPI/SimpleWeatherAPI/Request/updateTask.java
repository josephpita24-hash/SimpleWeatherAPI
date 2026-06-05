package Weather.WeatherAPI.SimpleWeatherAPI.Request;

public class updateTask {
    
    private String oldtile;
    private String newtitle;
    private String newDescription;
    private String newCategory;
    private String newLocation;

    public String getoldtile(){return oldtile;}
    public String getNewtitle(){return newtitle;}
    public String getNewDescription(){return newDescription;}
    public String getNewCategory(){return newCategory;}
    public String getNewLocation(){return newLocation;}

    public void setoldtile(String oldtile){this.oldtile = oldtile;}
    public void setNewtitle(String newtitle){this.newtitle = newtitle;}
    public void setNewDescription(String newDescription){this.newDescription = newDescription;}
    public void setNewCategory(String newCategory){this.newCategory = newCategory;}
    public void setNewLocation(String newLocation){this.newLocation = newLocation;}
}
