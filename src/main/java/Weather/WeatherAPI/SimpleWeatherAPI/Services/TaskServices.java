package Weather.WeatherAPI.SimpleWeatherAPI.Services;

import java.util.List;

import org.springframework.stereotype.Service;

import Weather.WeatherAPI.SimpleWeatherAPI.WeatherAlogarithm.GetWhetherPoints;
import Weather.WeatherAPI.SimpleWeatherAPI.Data.userTaskWeather;
import Weather.WeatherAPI.SimpleWeatherAPI.Repository.userTaskRepository;
import Weather.WeatherAPI.SimpleWeatherAPI.WeatherAlogarithm.GetWetherInfo;

@Service
public class TaskServices {

    private GetWhetherPoints getWhetherPoints;
    private GetWetherInfo getWetherInfo;
    private userTaskRepository userTaskRepository;

    public double getlatitude(String location) {
        return (double) getWhetherPoints.getcity(getWhetherPoints.getWhetherPoints(location)).get("latitude");
    }

    public double getlongitude(String location) {
        return (double) getWhetherPoints.getcity(getWhetherPoints.getWhetherPoints(location)).get("longitude");
    }

    public TaskServices(GetWhetherPoints getWhetherPoints, userTaskRepository userTaskRepostory, GetWetherInfo getWetherInfo) {
        this.getWhetherPoints = getWhetherPoints;
        this.userTaskRepository = userTaskRepostory;
        this.getWetherInfo = getWetherInfo;
     }

    //Save a task to the database
    public String saveTask(String taskOwner , String title, String taskDescription ,String taskCategorty,String taskLocation) {

        // 1.Check any null value
        if (taskOwner == null || title == null || taskDescription ==  null || taskCategorty == null || taskLocation == null ) {
            return "Error: All fields are required";
        }

        // 2. Check if the task title already exists for the user
        if (userTaskRepository.existsBytaskTitleAndtaskOwner(title, taskOwner).isPresent()) {
            return "Error: Task title already exists for this user";
        }

        // 3. Save task
        userTaskWeather newTask = new userTaskWeather();
        newTask.settaskOwner(taskOwner);
        newTask.setTitle(title);
        newTask.setDescription(taskDescription);
        newTask.setCategory(taskCategorty);    
        newTask.setWeatherData(getWhetherPoints.getcity(getWhetherPoints.getWhetherPoints(taskLocation)));
        newTask.setWeatherInfo(getWetherInfo.arrangeWhetherInfo(getWetherInfo.getWhetherInfo(getlatitude(taskLocation), getlongitude(taskLocation))));

        userTaskRepository.save(newTask);

        return "Task saved successfully";
    }

    // search for all tasks of a user
    public List<userTaskWeather> searchTasks(String taskOwner) {
        return userTaskRepository.findByTaskOwner(taskOwner);
    }

    // Search for a specific task of a user by title
    public Object searchTaskByTitle(String taskOwner, String title) {
        return userTaskRepository.existsBytaskTitleAndtaskOwner(title, taskOwner)
            .map(t -> (Object) t)
            .orElse("Error: Task not found for this user");

}

    // Update a specific task of a user by title
    public String updateTask(String taskOwner, String oldtitle ,String newtitle, String newDescription, String newCategory, String newLocation) {
        
        // 1. check if the task exists
         userTaskWeather userTaskWeather = userTaskRepository.existsBytaskTitleAndtaskOwner(oldtitle, taskOwner).orElseThrow(() -> new RuntimeException("Error: Task not found for this user: "+ taskOwner));
        if ( userTaskWeather == null) {
            return "Error: Task not found for this user: " + taskOwner;
        } 
        
        // 2. Update the task
        userTaskWeather taskToUpdate = userTaskWeather;
        taskToUpdate.setDescription(newDescription);
        taskToUpdate.setCategory(newCategory);
        taskToUpdate.setTitle(newtitle);
        taskToUpdate.setWeatherData(getWhetherPoints.getcity(getWhetherPoints.getWhetherPoints(newLocation)));  
        taskToUpdate.setWeatherInfo(getWetherInfo.arrangeWhetherInfo(getWetherInfo.getWhetherInfo(getlatitude(newLocation), getlongitude(newLocation))));


        userTaskRepository.save(taskToUpdate);

        return "Task updated successfully";

    }

    // Delete a specific task of a user by title
    public String deleteTask(String taskOwner, String title) {
        // 1. check if the task exists
        userTaskWeather userTaskWeather = userTaskRepository.existsBytaskTitleAndtaskOwner(title, taskOwner).orElseThrow(() -> new RuntimeException("Error: Task not found for this user"));
        if ( userTaskWeather == null) {
            return "Error: Task not found for this user";
        }

        userTaskRepository.delete(userTaskWeather);
        return "Task deleted successfully";
    }

    // Total number of tasks for a user
    public String totalTasks(String taskOwner) {
        Long totalTasks = userTaskRepository.findTotalTaskOfUser(taskOwner);
        return "Total number of tasks for user " + taskOwner + ": " + totalTasks;
    }



}
