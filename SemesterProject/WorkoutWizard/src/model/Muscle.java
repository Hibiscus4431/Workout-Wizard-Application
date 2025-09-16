// Packaging
package model;

/**
* Template for muscle objects
* @author Christopher Watkins
*/
public class Muscle {

    // Fields for holding muscle information
    private String description;
    private String name;
    private String workout;
    private String image;
    
    /**
     * Constructs Muscle objects
     * @param name
     * @param description
     * @param workout
     * @param image 
     */
    public Muscle(String name, String description, String workout, String image) {
        this.description = description;
        this.name = name;
        this.workout = workout;
        this.image = image;
    }
    
    /**
     * Getter for description
     * @return String
     */
    public String getDescription(){
        return description;
    }
    
    /**
     * Setter for description
     * @param description
     */
    public void setDescription(String description){
        this.description = description;
    }
    
    /**
     * Getter for name
     * @return String
     */
    public String getName(){
        return name;
    }
    
    /**
     * Setter for name
     * @param name
     */
    public void setName(String name){
        this.name = name;
    }
    
    /**
     * Getter for workout
     * @return String
     */
    public String getWorkout(){
        return workout;
    }
    
    /**
     * Setter for workout
     * @param workout
     */
    public void setWorkout(String workout){
        this.workout = workout;
    }
    
    /**
     * Getter for image path
     * @return String
     */
    public String getImage() {
        return image;
    }
    
    /**
     * Setter for image path
     * @param image
     */
    public void setImage(String image){
        this.image = image;
    }
    
}
