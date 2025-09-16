// Packaging
package persistance;

// Imports
import java.io.FileReader;
import java.io.IOException;
import model.WorkoutBuilder;

/**
* Acts in place of WorkoutBuilder object for the purpose of lists; Used in reading in from files
* @author Rebecca DeCaro
*/
public class SavedReadHolder extends WorkoutBuilder{
    
    private String holderStr = "";  // Holds the string for holding file information and printing
    
    /**
     * Constructs objects; Hold over information to make subclass only
     * @param text
     * @param props 
     */
    public SavedReadHolder(String text, int[] props) {
        super(text, props); // hold over from extension   
    }
    
    /**
     * Method to set the information in the string from a file
     */
    public void setString() {
        
        // Empty holder string
        holderStr = "";
        
        // Reading in from file
        try {       
            FileReader reader = new FileReader(System.getProperty("user.dir") + "\\workouts.txt");
            
            int i;
            while ((i = reader.read()) != -1) {
                holderStr += (char)i;
            }
            
            
            if(holderStr.equals("<h1>Your Workouts</h1>\n" + "<p>You currently have no workouts.</p>" + "\n")) {    // No workouts, leave string blank
                holderStr = "";
            }  else  {  // Condition for workouts present
                try {
                    holderStr = holderStr.substring(holderStr.indexOf("<br><br>") + 9, holderStr.length() - 13);
                } catch (StringIndexOutOfBoundsException e) {
                    System.out.println("Exception caught: " + e.getMessage());  // Error message for exceptions
                }
            }
            
            
        } catch (IOException ex) {
            System.out.print("workouts.txt - File Not Found");  // Error message for file not found
        }
        
    }
    
    /**
     * Overrides toString method to return holderStr
     * @return String
     */
    @Override
    public String toString() {
        return holderStr;
    }
    
}
