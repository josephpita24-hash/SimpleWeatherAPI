package Weather.WeatherAPI.SimpleWeatherAPI.Controllers;


import java.util.Collections;
import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import Weather.WeatherAPI.SimpleWeatherAPI.Request.saveTaskRequest;
import Weather.WeatherAPI.SimpleWeatherAPI.Request.updateTask;
import Weather.WeatherAPI.SimpleWeatherAPI.Services.TaskServices;
import Weather.WeatherAPI.SimpleWeatherAPI.Data.userTaskWeather;

@RestController
@RequestMapping("/tasks")
public class TaskController {

     private final TaskServices taskServices;
    public TaskController(TaskServices taskServices) {
        this.taskServices = taskServices;
     }
    

    // Save a task to the database
    @GetMapping("/save")
    public String saveTask(@RequestBody saveTaskRequest request, Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return "User is not authenticated. Please log in to save a task.";
        }
        // 1. Call save task service
       try {
         String response = taskServices.saveTask(authentication.getName(), request.getTitle(), request.getDescription(), request.getCategory(), request.getLocation());
         return response;
       } catch (Exception e) {
            return "An error occurred while saving the task: " + e.getMessage();
       }
    }
    // get all tasks of a user
    @GetMapping("/allTasks")
    public List<userTaskWeather> getAllTasks(Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return Collections.emptyList();
        }
        try {
          List<userTaskWeather>   response = taskServices.searchTasks(authentication.getName());
            return response;
        } catch (Exception e) {
            return Collections.emptyList();
        }
    }

    // get a specific task of a user by title
    @GetMapping("/searchTask")
    public Object searchTaskByTitle(@RequestParam("title") String title, Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return "User is not authenticated. Please log in to search for a task.";    
        }
        try {
            Object response = taskServices.searchTaskByTitle(authentication.getName(), title);
            return response;
        } catch (Exception e) {
            return "An error occurred while searching for the task: " + e.getMessage();
        }
    }
    
    // update task by title
    @PostMapping("/updateTask")
    public String updateTaskByTitle(@RequestBody updateTask request, Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return "User is not authenticated. Please log in to update a task.";    
        }
        try {
            String response = taskServices.updateTask(authentication.getName(), request.getoldtile(),request.getNewtitle(), request.getNewDescription(), request.getNewCategory(), request.getNewLocation());
            return response;
        } catch (Exception e) {
            return "An error occurred while updating the task: " + e.getMessage();
        }
    }

    // Delete a specific task of a user by title
    @GetMapping("/delete")
    public String deleteTaskByTitle(@RequestParam("title") String title, Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return "User is not authenticated. Please log in to delete a task.";    
        }
        try {
            String response = taskServices.deleteTask(authentication.getName(), title);
            return response;
        } catch (Exception e) {
            return "An error occurred while deleting the task: " + e.getMessage();
        }
    }

    // Total number of tasks for a user
    @GetMapping("/totalTasks")
    public String totalTasks(Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return "User is not authenticated. Please log in to view total tasks."; 
        }
        try {
            String response = taskServices.totalTasks(authentication.getName());
            return response;
        } catch (Exception e) {
            return "An error occurred while retrieving total tasks: " + e.getMessage();
        }

    }
}

