// Packaging
package persistance;

// Imports
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import gui_and_survey.GuiFrame;

/**
* Writing out file manager
* @author Rebecca DeCaro
*/
public class SaveFile_Out {
    
    // Print writer object to write to file
    PrintWriter writer;
    
    /**
     * Empty constructor
     */
    public SaveFile_Out() { }
    
    /**
     * Method for use when clearing workouts to clear the file as well
     * @throws FileNotFoundException 
     */
    public void clearWorkouts() throws FileNotFoundException {
        writer = new PrintWriter(System.getProperty("user.dir") + "\\workouts.txt");
        writer.print("");
        writer.close();
    }
    
    /**
     * Method to write to file from saved workouts
     * @throws FileNotFoundException 
     */
    public void writeToFile() throws FileNotFoundException {
        writer = new PrintWriter(System.getProperty("user.dir") + "\\workouts.txt");
        writer.print(GuiFrame.savedWorkouts.getFormattedSTR());
        writer.close();
    }
    
}
