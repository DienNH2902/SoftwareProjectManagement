package business;

public interface Workable {
    
    //Load data from file
    void loadFromFile(String filename);
    
    //Save data to file
    void saveToFile(String filename);
    
    //Display all data
    void displayAll();
    
    //Check if data changes
    boolean hasChanges();
}
