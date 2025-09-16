// Packaging
package persistance;

// Imports
import java.util.ArrayList;
import model.WorkoutBuilder;

/**
* Holder and string formatter for WorkoutBuilder objects
* @author Rebecca DeCaro
*/
public class WorkoutsList {
    
    private String formattedSTR;    // Formatted version of string
    private String unformattedSTR;  // Unformatted version of string
    ArrayList<WorkoutBuilder> workouts = new ArrayList<WorkoutBuilder>();   // List to hold WorkoutBuilder objects
    
    /**
     * Constructs WorkoutList objects; Call to setStrings
     */
    public WorkoutsList() {
        setStrings();
    }
    
    /**
     * Adds a new WorkoutBuilder to the workouts list and updates the strings
     * @param newWorkout 
     */
    public void addWorkout(WorkoutBuilder newWorkout) {
        workouts.add(newWorkout);
        setStrings();
    }
    
    /**
     * Getter for size of workouts list
     * @return int
     */
    public int getLength() {
        return workouts.size();
    }
    
    /**
     * Clears workouts list and resets strings
     */
    public void clearWorkouts() {
        workouts.clear();
        setStrings();
    }
    
    /**
    * Private method to properly update string fields
    * NOTE: Should be called by constructor and all methods that change workouts!!!
    */
    private void setStrings() {
        
        // Formatting strings based on workouts
        if(workouts.isEmpty()) {
            formattedSTR = "<h1>Your Workouts</h1>\n<p>You currently have no workouts.</p>\n";
            unformattedSTR = "Your Workouts:\n\nYou currently have no workouts.\n";
        } else {
            formattedSTR = "<h1>Your Workouts</h1>\n<p>";   // header
            unformattedSTR = "Your Workouts:\n\n";   // header
            
            for (int i = 0; i < workouts.size(); i++) {
                formattedSTR += "\n----------------------<br>\n~ ~ Workout ~ ~<br>\n----------------------<br><br>\n" + workouts.get(i).toString() + "<br><br>";
                unformattedSTR += "\n\n" + workouts.get(i).toString();
            }
            
            formattedSTR += "</p>\n";  // bottom
            unformattedSTR += "\n";  // bottom
        }
        
    }
    
    /**
     * Getter for formatted string
     * @return String
     */
    public String getFormattedSTR() {
        return formattedSTR;
    }
    
    /**
     * Getter for unformatted string
     * @return String
     */
    public String getUnformattedSTR() {
        return unformattedSTR;
    }
    
    /**
     * Getter for lastest (last) WorkoutBuilder object in workouts
     * @return WorkoutBuilder
     */
    public WorkoutBuilder getLatest() {
        return workouts.get(workouts.size() - 1);
    }
    
}
