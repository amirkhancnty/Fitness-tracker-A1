public class Main {
    public static void main(String[] args) {
        FitnessApp app = new FitnessApp("PulseTracker");

        WorkoutRoutine strength = new WorkoutRoutine("Upper Body Strength", 50, 420);
        WorkoutRoutine cardio = new WorkoutRoutine("Elliptical Session", 40, 480);
        WorkoutRoutine duplicateCardio = new WorkoutRoutine("Elliptical Session", 40, 480);

        // Using a setter to update a value
        strength.setDurationMinutes(55);

        User user1 = new User("Sophie", 19, 72.5);
        user1.addRoutine(strength);
        user1.addRoutine(cardio);

        User user2 = new User("Charli", 20, 68.0);
        user2.addRoutine(new WorkoutRoutine("Core & Mobility", 30, 210));

        app.registerUser(user1);
        app.registerUser(user2);

        // Output instances to console
        System.out.println(app);
        System.out.println(user1);
        System.out.println(user2);
        System.out.println(strength);
        System.out.println(cardio);
        System.out.println(user1.getUsername() + " total calories: " + user1.getTotalCaloriesBurned());
        System.out.println(user2.getUsername() + " total calories: " + user2.getTotalCaloriesBurned());

        // Compare multiple objects
        System.out.println("Cardio equals duplicateCardio: " + cardio.equals(duplicateCardio));
        System.out.println("User1 equals User2: " + user1.equals(user2));

        User topBurner = app.findTopCalorieBurner();
        if (topBurner != null) {
            System.out.println("Top calorie burner: " + topBurner.getUsername()
                    + " (" + topBurner.getTotalCaloriesBurned() + " kcal)");
        }
    }
}
