import java.util.Objects;

public class WorkoutRoutine {
    private String name;
    private int durationMinutes;
    private int caloriesBurned;

    public WorkoutRoutine() {
        this.name = "General Workout";
        this.durationMinutes = 30;
        this.caloriesBurned = 200;
    }

    public WorkoutRoutine(String name, int durationMinutes, int caloriesBurned) {
        this.name = name;
        this.durationMinutes = durationMinutes;
        this.caloriesBurned = caloriesBurned;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public int getCaloriesBurned() {
        return caloriesBurned;
    }

    public void setCaloriesBurned(int caloriesBurned) {
        this.caloriesBurned = caloriesBurned;
    }

    public double getCaloriesPerMinute() {
        if (durationMinutes <= 0) {
            return 0;
        }
        return (double) caloriesBurned / durationMinutes;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof WorkoutRoutine that)) return false;
        return durationMinutes == that.durationMinutes
                && caloriesBurned == that.caloriesBurned
                && Objects.equals(name, that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, durationMinutes, caloriesBurned);
    }

    @Override
    public String toString() {
        return "WorkoutRoutine{name='" + name + "', durationMinutes=" + durationMinutes
                + ", caloriesBurned=" + caloriesBurned + "}";
    }
}
