// Packaging
package model;

/**
* Template for exercises
* @author Paige Smith, Christopher Watkins
*/
public class Exercise {
    
    // Fields for holding exercise information
    public String name;
    public boolean equipment;
    public boolean isUpper;
    public boolean isLower;
    public boolean isCardio;
    public boolean isIntense;
    public boolean isAdvanced;
    public boolean isIncluded;
    
    
    
    /**
     * Constructs Exercise objects
     * @param name
     * @param equipment
     * @param isUpper
     * @param isLower
     * @param isCardio
     * @param isIntense
     * @param isAdvanced 
     */
    public Exercise(String name, boolean equipment, boolean isUpper, boolean isLower, boolean isCardio,boolean isIntense, boolean isAdvanced){
        
        this.name = name;
        this.equipment = equipment;
        this.isUpper = isUpper;
        this.isLower = isLower;
        this.isCardio = isCardio;
        this.isIntense = isIntense;
        this.isAdvanced = isAdvanced;
        this.isIncluded = true;
        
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
     * Getter for equipment
     * @return boolean
     */
    public boolean getEquipment(){
        return equipment;
    }
    /**
     * Setter for equipment
     * @param equipment
     */
    public void setEquipment(boolean equipment){
        this.equipment = equipment;
    }
    
    /**
     * Getter for isUpper
     * @return boolean
     */
    public boolean getIsUpper(){
        return isUpper;
    }
    /**
     * Setter for isUpper
     * @param isUpper
     */
    public void setIsUpper(boolean isUpper){
         this.isUpper = isUpper;
    }
    
    /**
     * Getter for isLower
     * @return boolean
     */
    public boolean getIsLower(){
        return isLower;
    }
    /**
     * Setter for isLower
     * @param isLower
     */
    public void setIsLower(boolean isLower){
        this.isLower = isLower;
    }
    
    /**
     * Getter for isCardio
     * @return boolean
     */
    public boolean getIsCardio(){
        return isCardio;
    }
    /**
     * Setter for isCardio
     * @param isCardio
     */
    public void setIsCardio(boolean isCardio){
        this.isCardio = isCardio;
    }
    
    
    /**
     * Getter for isIntense
     * @return boolean
     */
    public boolean getIsIntense(){
        return isIntense;
    }
    /**
     * Setter for isIntense
     * @param isIntense
     */
    public void setIsIntense(boolean isIntense){
        this.isIntense = isIntense;
    }
    
    /**
     * Getter for isAdvanced
     * @return boolean
     */
    public boolean getIsAdvanced(){
        return isAdvanced;
    }
    /**
     * Setter for isAdvanced
     * @param isAdvanced
     */
    public void setIsAdvanced(boolean isAdvanced){
        this.isAdvanced = isAdvanced;
    }
    
    /**
     * Getter for isIncluded
     * @return boolean
     */
    public boolean getIsIncluded() {
        return isIncluded;
    }
    /**
     * Setter for isIncluded
     * @param isIncluded
     */
    public void setIsIncluded(boolean isIncluded) {
        this.isIncluded = isIncluded;
    }
    
    /**
     * Overridden toString method to display exercise information
     * @return String
     */
    @Override
    public String toString() {
        // Setting format for exercise string
        String s = "- " + this.getName();
        s += ": ";
        if(this.getIsAdvanced() == true) {
            s += "This exercise is considered more challenging for beginners. ";
        }
        if(this.getIsCardio() == true || this.getIsIntense() == true) {
            s += "It will get your heartrate up! ";
        }
        if(this.getIsLower() == true && this.getIsUpper() == true) {
            s += "This exercise works your whole body. ";
        }
        else if(this.getIsLower() == true) {
            s += "This exercise works your lower body. ";
        }
        else if(this.getIsUpper() == true) {
            s += "This exercise works your upper body. ";
        }
        if(this.getEquipment() == true) {
            s += "You\'ll also need equipment, so be prepared! ";
        }
        
        return s;
    }
       
}