// Packaging
package persistance;

// Imports
import gui_and_survey.GuiFrame;
import java.io.FileReader;
import java.io.IOException;

/**
* Reading in file manager
* @author Rebecca DeCaro
*/
public class SaveFile_In {
    
    private int[] blank = new int[11];  // Array to be set to blank values to serve as a parameter later
    private SavedReadHolder holder;     // Object holder of SavedReadHolder to contain file information
        
    /**
     * Constructs SaveFile_In objects
     */
    public SaveFile_In() {
        // Setting all blank[] to 0
        for(int i = 0; i < 11; i++) {
            blank[i] = 0;
        }
        // Creating a new blank object to work with in construction items from a file
        holder = new SavedReadHolder("", blank);
    }
    
    /**
     * Handles reading in from a file and setting the savedWorkouts list to the contents as its first element
     * @throws IOException 
     */
    public void constructFromFile() throws IOException {
        GuiFrame.savedWorkouts.clearWorkouts(); // Clearing saved workouts list
        FileReader reader = new FileReader(System.getProperty("user.dir") + "\\workouts.txt"); // Creating a new reader for the holding file
        
        // Reading contents from file into the holder if there is any valid contents and adding it to saved workouts
        int i;
        if ((i = reader.read()) != -1){
            reader.close();
            holder.setString();
            if(!(holder.toString()).equals("")) {
                GuiFrame.savedWorkouts.addWorkout(holder);
            }
        } else {
            reader.close();
        }
    }
    
}
