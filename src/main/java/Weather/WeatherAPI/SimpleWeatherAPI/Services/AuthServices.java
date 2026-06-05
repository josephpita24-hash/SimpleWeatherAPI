package Weather.WeatherAPI.SimpleWeatherAPI.Services;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import Weather.WeatherAPI.SimpleWeatherAPI.Data.userData;
import Weather.WeatherAPI.SimpleWeatherAPI.Data.userTaskWeather;
import Weather.WeatherAPI.SimpleWeatherAPI.Repository.userDataRepository;
import Weather.WeatherAPI.SimpleWeatherAPI.Repository.userTaskRepository;

@Service
public class AuthServices {

    private final userDataRepository userDataRepository;
    private final userTaskRepository userTaskRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthServices(userDataRepository userDataRepository, PasswordEncoder passwordEncoder, userTaskRepository userTaskRepository) {
        this.userDataRepository = userDataRepository;
        this.userTaskRepository = userTaskRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // User Registration
    public String register(String useremail, String password, String role) {
        // 0. Check for any null value
        if (useremail == null || password == null || role == null) {
            return "useremail,password and role are requered";
        }
        // 1. Check user if already exists
        userData user = userDataRepository.findByUseremail(useremail);
        if (user != null) {
            return "Hi " + useremail + " You already in , Please log in ";
        }

        // 2. Register user if not exist yet
        userData userData = new userData();
        userData.setUseremail(useremail);
        userData.setPassword(passwordEncoder.encode(password));
        userData.setRole(role);

        userDataRepository.save(userData);

        return "user: " + useremail + "Succsessfully Register";
    }

    // user Change Password
    public String ChangePassword(String useremail, String currentPassword, String newPassword) {

        // 0. Check for any null value
        if (useremail == null || currentPassword == null || newPassword == null) {
            return "useremail,currentPassword and newPassword are requered to change password";
        }

        // 1. Check if user exist in database
        userData user = userDataRepository.findByUseremail(useremail);
        if (user == null) {
            return "Hi " + useremail + " Does not Exist yet ! ";
        }

        // 2. Check if current password match with user password in database
        if (!passwordEncoder.matches(currentPassword, user.getPassword())) {
            return "Hi " + useremail + " you Current Passoword does not matches ! ";
        }

        // 3. Change password
        user.setPassword(passwordEncoder.encode(newPassword));
        userDataRepository.save(user);

        return "Hi " + useremail + " You Password Changed successfully ";

    }

    // User Delete Account
    public String DeleteAccount(String useremail) {

        // 1. Check if user Exist
        userData user = userDataRepository.findByUseremail(useremail);
        if (user == null) {
            return "Hi " + useremail + " Does not Exist yet ! ";
        }

        // 2. delete Account
        userDataRepository.delete(user);

        // 3. Delete user information
       List<userTaskWeather> userTasks = userTaskRepository.findByTaskOwner(useremail);
       if (userTasks == null) {
         // Do nothing !
       }
       userTaskRepository.deleteAll(userTasks);

        return "Hi " + useremail + " Deleted  successfully ";

    }
}
