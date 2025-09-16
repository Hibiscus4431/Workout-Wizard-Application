// Packaging
package model;

/**
* Makes and holds built workouts
* @author Rebecca DeCaro (dummy test version), Emily Moody (updated version)
*/
public class WorkoutBuilder {
    
    // Fields for storing workout information
    private String workoutText;
    // properties holds the results from the survey
        // [0] = Style of workout; [1] = goals; [2] = equipment
        // [3] muscle group; [4] = times per week; [5] = time per day
        // [6] = break frequency; [7] break length; [8] = advanced workouts comfort
        // [9] = muscle gain vs weight loss; [10] = workout intensity
    private int[] properties = new int[11];
    Workout w = new Workout();
    private int days;
    private int minutes;
    private int break_seconds;
    private int interval_exercises;
    
    /**
     * Constructs WorkoutBuilder objects
     * @param text
     * @param props 
     */
    public WorkoutBuilder(String text, int[] props) {
        // Receive results
        workoutText = text;
        for(int i = 0; i < 11; i++) {
            properties[i] = props[i];
        }
        
        // Setting workout based on properties
        if(properties[0] == 1) { // going for bodybuilding -- no cardio
            w.excludeExercisesByField(true, "isCardio");
        }
        else if(properties[0] == 2) { // going for calisthenics -- yes cardio
            w.excludeExercisesByField(false, "isCardio");
        }
        if(properties[2] == 2) { // no gym
            w.excludeExercisesByField(true, "equipment");
        }
        if(properties[3]==1) { // targeting upper body
            w.excludeExercisesByField(true, "isLower");
        }
        else if(properties[3] == 2) { // targeting lower body
            w.excludeExercisesByField(true, "isUpper");
        }
        if(properties[8] <= 3) { // not comfy with advanced workouts
            w.excludeExercisesByField(true, "isAdvanced");
        }
        if(properties[10] <= 3) { // not comfy with intense workouts
            w.excludeExercisesByField(true, "isIntense");
        }
        this.days = properties[4];
        this.minutes = (properties[5]*15);
        this.break_seconds = properties[7];
        this.interval_exercises = properties[6];
        if(properties[6] == 4) {
            this.interval_exercises = 0;
        }
        if(properties[5] == 5) {
            this.minutes = 90;
        }
    }
    
    /**
     * Overridden toString method to return a properly formatted string displaying the workout 
     * @return String
     */
    @Override
    public String toString() {
        String s = "";
        s += w.toString();
        
        s += "<br>\n\nThis may be a lot of exercises: pick and choose what\'s best for you!";
        s += "<br>\n\nBe sure to set time aside " + String.valueOf(this.days) + " day(s) per week, " + String.valueOf(this.minutes) + " minute(s) per day. ";
        s += "<br>\n\nYou said that you need a " + String.valueOf(this.break_seconds) + "-second break every " + String.valueOf(this.interval_exercises) + " exercise(s).";
        s += " Keep in mind that if your selected exercises are cardio-intensive or more advanced, then you may need longer breaks.";
        s += "<br>\n\n Do 3-4 sets of 4-10 depending on if you are building muscle or losing weight.<br>\n - Building muscle: low repetitions, higher weights<br>\n - Losing weight: high repetitions, lower weights";
        return s;
        
    }
    
}