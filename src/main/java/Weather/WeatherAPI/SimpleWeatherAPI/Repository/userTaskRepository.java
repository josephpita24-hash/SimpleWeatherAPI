package Weather.WeatherAPI.SimpleWeatherAPI.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import Weather.WeatherAPI.SimpleWeatherAPI.Data.userTaskWeather;

@Repository
public interface userTaskRepository  extends MongoRepository<userTaskWeather, String> {
    /**
     * Repository interface for userTaskWeather documents.
     *
     * Provides CRUD operations via MongoRepository and declares custom
     * query methods used by the application to retrieve and inspect
     * tasks belonging to a specific user.
     */

    /**
     * Find all user tasks for the given task owner (typically the owner's email).
     *
     * @param taskOwner the identifier of the task owner
     * @return list of userTaskWeather documents owned by the specified user
     */
    List<userTaskWeather> findByTaskOwner(String taskOwner);

    /**
     * Check if a task with the given title exists for the specified owner.
     * Uses a custom MongoDB query to match title and taskOwner fields.
     *
     * @param title the title of the task
     * @param taskOwner the owner of the task
     * @return an Optional containing the matching userTaskWeather if found
     */
    @Query("{'title': ?0, 'taskOwner': ?1}")
    Optional<userTaskWeather>  existsBytaskTitleAndtaskOwner(String title, String taskOwner);

    /**
     * Count the total number of tasks for a specific user.
     *
     * @param taskOwner the identifier of the task owner
     * @return the total number of tasks owned by the specified user
     */
    @Query(value = "{ 'taskOwner' : ?0 }", count = true)
    Long findTotalTaskOfUser(String taskOwner);

}
