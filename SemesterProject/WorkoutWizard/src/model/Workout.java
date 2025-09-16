// Packaging
package model;

// Imports
import java.util.ArrayList;
import java.util.List;

/**
* Workouts set interactor with Exercise
* @author Paige Smith, Christopher Watkins
*/
public class Workout {
    
    // List for holding exercises
    private List<Exercise> exercises = new ArrayList<>();

    /**
     * Constructs workout objects
     */
    public Workout() {
        // Initializes exercises
        initializeExercises();
    }

    /**
     * Initializes possible exercises
     */
    private void initializeExercises() {
        //(Name, equipment?, upper?, lower?, cardio?, intense?, advanced?)
        // Add upper body exercises
        exercises.add(new Exercise("Dumbbell Bench Press", true, true, false, false, true, false));
        exercises.add(new Exercise("Inclined Dumbbell Fly", true, true, false, false, true, true));
        exercises.add(new Exercise("Cable Chest Fly", true, true, false, false, false, true));
        exercises.add(new Exercise("Arnold Press", true, true, false, false, false, true));
        exercises.add(new Exercise("Lateral Raise", true, true, false, false, true, false));
        exercises.add(new Exercise("Dumbbell Shoulder Press", true, true, false, false, false, false));
        exercises.add(new Exercise("Cable Tricep Pushdown", true, true, false, false, false, false));
        exercises.add(new Exercise("Barbell Skull Crusher", true, true, false, false, true, true));
        exercises.add(new Exercise("Dumbbell Seated Overhead Tricep Extension", true, true, false, false, false, false));
        exercises.add(new Exercise("Cable Row", true, true, false, false, false, false));
        exercises.add(new Exercise("Inclined Barbell Row", true, true, false, false, true, true));
        exercises.add(new Exercise("Cable Lateral Pulldown, Close Grip", true, true, false, false, true, false));
        exercises.add(new Exercise("Cable Lateral Pulldown", true, true, false, false, false, false));
        exercises.add(new Exercise("Barbell Row", true, true, false, false, true, true));
        exercises.add(new Exercise("Single Arm Dumbbell Row", true, true, false, false, false, true));
        exercises.add(new Exercise("Bicep Curl", true, true, false, false, false, false));
        exercises.add(new Exercise("Hammer Curl", true, true, false, false, false, false));
        exercises.add(new Exercise("Preacher Curl", true, true, false, false, false, true));
        exercises.add(new Exercise("Banded Reverse Fly", true, true, false, false, false, false));
        exercises.add(new Exercise("Reverse Fly", true, true, false, false, false, true));
        exercises.add(new Exercise("Reverse Butterfly", true, true, false, false, false, false));
        exercises.add(new Exercise("Dumbbell Shrugs", true, true, false, false, false, false));
        exercises.add(new Exercise("Barbell Shrugs", true, true, false, false, true, false));
        exercises.add(new Exercise("Resistance Band Shrugs", true, true, false, false, false, false));
        exercises.add(new Exercise("Push Up", false, true, false, false, true, false));
        exercises.add(new Exercise("Archer Push Up", false, true, false, false, true, true));
        exercises.add(new Exercise("Pike Push Up", false, true, false, false, true, true));
        exercises.add(new Exercise("Lateral Raise with Towel", false, true, false, false, false, true));
        exercises.add(new Exercise("Close Grip Push Up", false, true, false, false, true, false));
        exercises.add(new Exercise("Diamond Push Up", false, true, false, false, true, false));
        exercises.add(new Exercise("Reverse Snow Angels", false, true, false, false, false, false));
        exercises.add(new Exercise("Superman Rows", false, true, false, false, false, true));
        exercises.add(new Exercise("Doorway Rows", false, true, false, false, false, false));
        exercises.add(new Exercise("Single Arm Row With Household Object", false, true, false, false, false, false));
        exercises.add(new Exercise("Bicep Curl With Household Object", false, true, false, false, false, false));
        exercises.add(new Exercise("Reverse Push Up", false, true, false, false, true, false));
        exercises.add(new Exercise("Standing Reverse Fly", false, true, false, false, false, false));
        exercises.add(new Exercise("YTWL Exercise", false, true, false, false, false, false));
        exercises.add(new Exercise("Shoulder Shrugs", false, true, false, false, false, false));
        exercises.add(new Exercise("Handstand Hold On A Wall", false, true, false, false, true, true));  
        exercises.add(new Exercise("Burpees With A Push Up", false, true, false, true, true, false));
        exercises.add(new Exercise("Jumping Jacks", false, true, false, true, false, false));
        exercises.add(new Exercise("Mountain Climbers", false, true, false, true, true, false));
        exercises.add(new Exercise("Pull Ups", true, true, false, true, true, true));
        exercises.add(new Exercise("Wide Grip Pull Ups", true, true, false, true, true, true));
        exercises.add(new Exercise("Chin Ups", true, true, false, true, true, true));
        exercises.add(new Exercise("High Pull Ups With A Jump", true, true, false, true, true, true));
                
        // Add lower body exercises
        exercises.add(new Exercise("Barbell Squats", true, false, true, false, true, true));
        exercises.add(new Exercise("Dumbbell Lunges", true, false, true, false, false, false));
        exercises.add(new Exercise("Leg Extensions", true, false, true, false, false, false));
        exercises.add(new Exercise("Romanian Deadlift", true, false, true, false, true, true));
        exercises.add(new Exercise("Lying Leg Curl", true, false, true, false, false, false));
        exercises.add(new Exercise("Dumbbell Romanian Deadlift", true, false, true, false, false, true));
        exercises.add(new Exercise("Sumo Deadlift", true, false, true, false, true, true));
        exercises.add(new Exercise("Dumbbell Hip Thrusts", true, false, true, false, false, true));
        exercises.add(new Exercise("Standing Barbell Calf Raise", true, false, true, false, true, false));
        exercises.add(new Exercise("Banded Calf Raise", true, false, true, false, false, false));
        exercises.add(new Exercise("Stand Calf Raise", true, false, true, false, true, false));
        exercises.add(new Exercise("Lunges", false, false, true, false, true, false));
        exercises.add(new Exercise("Bodyweight Squats", false, false, true, false, false, false));
        exercises.add(new Exercise("Nordic Hamstring Curl", false, false, true, false, true, true));
        exercises.add(new Exercise("Good Mornings", false, false, true, false, false, true));
        exercises.add(new Exercise("Donkey Kick", false, false, true, false, true, false));
        exercises.add(new Exercise("Bodyweight Calf Raises", false, false, true, false, false, false));
        exercises.add(new Exercise("One Leg Calf Raises", false, false, true, false, true, false));
        exercises.add(new Exercise("Frog Jumps", false, false, true, true, true, false));
        exercises.add(new Exercise("Butt Kicks", false, false, true, true, false, false));
        exercises.add(new Exercise("Skaters", false, false, true, true, false, true));
        exercises.add(new Exercise("Sprinting", false, false, true, true, true, false));

        // Add core trait exercises
        exercises.add(new Exercise("Back Extensions", true, true, true, false, false, true));
        exercises.add(new Exercise("Seated Back Extensions", true, true, true, false, false, false));
        exercises.add(new Exercise("Barbell Deadlift", true, true, true, false, true, true));
        exercises.add(new Exercise("Supermans", false, true, true, false, false, false));
        exercises.add(new Exercise("Floor Hyperextensions", false, true, true, false, false, false));
        exercises.add(new Exercise("Superman Bananas", false, true, true, true, true, false));
        exercises.add(new Exercise("Ab Wheel Rollout", true, true, true, false, true, true));
        exercises.add(new Exercise("Abdominal Crunch Machine", true, true, true, false, true, false));
        exercises.add(new Exercise("Hanging Knee Raise", true, true, true, false, true, true));
        exercises.add(new Exercise("Sit Ups", false, true, true, false, false, false));
        exercises.add(new Exercise("Scissor Kicks", false, true, true, true, true, false));
        exercises.add(new Exercise("Bicycle Crunches", false, true, true, true, false, false));
        
    }

    /**
     * Helper method to exclude exercises based on a specific field
     * @param valueToExclude
     * @param fieldName 
     */
    public void excludeExercisesByField(boolean valueToExclude, String fieldName) {
        // Iterate through each exercise in the list
        for (Exercise exercise : exercises) {
            // Perform exclusion based on the specified field name
            switch (fieldName) {
                case "equipment":
                    if (exercise.getEquipment() == valueToExclude) {
                        exercise.setIsIncluded(false);
                    }
                    break;
                case "isUpper":
                    if (exercise.getIsUpper() == valueToExclude) {
                        exercise.setIsIncluded(false);
                    }
                    break;
                case "isLower":
                    if (exercise.getIsLower() == valueToExclude) {
                        exercise.setIsIncluded(false);
                    }
                    break;
                case "isCardio":
                    if (exercise.getIsCardio() == valueToExclude) {
                        exercise.setIsIncluded(false);
                    }
                    break;
                case "isIntense":
                    if (exercise.getIsIntense() == valueToExclude) {
                        exercise.setIsIncluded(false);
                    }
                    break;
                case "isAdvanced":
                    if (exercise.getIsAdvanced() == valueToExclude) {
                        exercise.setIsIncluded(false);
                    }
                    break;
                default:
                    System.out.println("Invalid field name: " + fieldName);
                    break;
            }
        }
    }

    /**
     * Overrides toString method to print out exercises in workout in a formatted way
     */
    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Workout Exercises:<br>\n");

        // Append details of each exercise in the list
        for (Exercise exercise : exercises) {
            if (exercise.getIsIncluded()) {
                stringBuilder.append(exercise.toString()).append("<br>\n");
            }
        }
        
        // No exercise condition
        if((stringBuilder.toString()).equals("Workout Exercises:<br>\n")) {
            stringBuilder.append("""
                                 There are no workouts available that match your specifications. <br>
                                 The following timing information may still be useful to you for workouts of your own finding! <br>
                                 """);
        }

        return stringBuilder.toString();
    }

}
