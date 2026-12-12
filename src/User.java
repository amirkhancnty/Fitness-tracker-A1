import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class User {
    private String username;
    private int age;
    private double weightKg;
    private List<WorkoutRoutine> routines;

    public User() {
        this.username = "Guest";
        this.age = 18;
        this.weightKg = 70.0;
        this.routines = new ArrayList<>();
    }

    public User(String username, int age, double weightKg) {
        this.username = username;
        this.age = age;
        this.weightKg = weightKg;
        this.routines = new ArrayList<>();
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public double getWeightKg() {
        return weightKg;
    }

    public void setWeightKg(double weightKg) {
        this.weightKg = weightKg;
    }

    public List<WorkoutRoutine> getRoutines() {
        return routines;
    }

    public void addRoutine(WorkoutRoutine routine) {
        routines.add(routine);
    }

    public int getTotalCaloriesBurned() {
        int total = 0;
        for (WorkoutRoutine r : routines) {
            total += r.getCaloriesBurned();
        }
        return total;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof User user)) return false;
        return age == user.age
                && Double.compare(user.weightKg, weightKg) == 0
                && Objects.equals(username, user.username);
    }

    @Override
    public int hashCode() {
        return Objects.hash(username, age, weightKg);
    }

    @Override
    public String toString() {
        return "User{username='" + username + "', age=" + age
                + ", weightKg=" + weightKg + ", routinesCount=" + routines.size() + "}";
    }
}
