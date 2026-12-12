import java.util.ArrayList;
import java.util.List;

public class FitnessApp {
    private String appName;
    private List<User> users;

    public FitnessApp() {
        this.appName = "FitTrack";
        this.users = new ArrayList<>();
    }

    public FitnessApp(String appName) {
        this.appName = appName;
        this.users = new ArrayList<>();
    }

    public String getAppName() {
        return appName;
    }

    public void setAppName(String appName) {
        this.appName = appName;
    }

    public List<User> getUsers() {
        return users;
    }

    public void registerUser(User user) {
        users.add(user);
    }

    public User findTopCalorieBurner() {
        if (users.isEmpty()) {
            return null;
        }
        User topUser = users.get(0);
        for (User u : users) {
            if (u.getTotalCaloriesBurned() > topUser.getTotalCaloriesBurned()) {
                topUser = u;
            }
        }
        return topUser;
    }

    @Override
    public String toString() {
        return "FitnessApp{appName='" + appName + "', registeredUsers=" + users.size() + "}";
    }
}
