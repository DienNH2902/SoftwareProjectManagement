package dispatcher;

import business.DeveloperManager;
import business.ProjectManager;
import tools.Inputter;

public class Main {
    private static DeveloperManager devManager;
    private static ProjectManager projManager;
    private static final String DEV_FILE = "developers.txt";
    private static final String PROJ_FILE = "projects.txt";
    
    public static void main(String[] args) {
        devManager = new DeveloperManager();
        projManager = new ProjectManager(devManager);
        
        devManager.setProjectManager(projManager);
        
        // Load data from file
        System.out.println("========== LOADING DATA ==========");
        devManager.loadFromFile(DEV_FILE);
        projManager.loadFromFile(PROJ_FILE);
        
        int choice;
        do {
            displayMenu();
            choice = Inputter.getAnInteger("Enter your choice: ", 1, 12);
            
            switch (choice) {
                case 1:
                    devManager.displayAll();
                    break;
                case 2:
                    devManager.addDeveloper();
                    break;
                case 3:
                    devManager.searchById();
                    break;
                case 4:
                    devManager.updateSalary();
                    break;
                case 5:
                    devManager.listByLanguage();
                    break;
                case 6:
                    projManager.addProject();
                    break;
                case 7:
                    projManager.listProjectsByDeveloper();
                    break;
                case 8:
                    projManager.calculateTotalExperience();
                    break;
                case 9:
                    devManager.removeDeveloper();
                    break;
                case 10:
                    devManager.sortBySalary();
                    break;
                case 11:
                    saveData();
                    break;
                case 12:
                    quitProgram();
                    break;
            }
        } while (choice != 12);
    }
    
    //Show menu
    private static void displayMenu() {
        System.out.println("\n========================================");
        System.out.println("   SOFTWARE DEVELOPER MANAGEMENT");
        System.out.println("========================================");
        System.out.println("1. List all Developers");
        System.out.println("2. Add a new Developer");
        System.out.println("3. Search for a Developer by ID");
        System.out.println("4. Update a Developer's salary by ID");
        System.out.println("5. List all Developers by Language");
        System.out.println("6. Add a new Project");
        System.out.println("7. List all Projects by Developer (Grouped)");
        System.out.println("8. Calculate Total Experience by Dev ID");
        System.out.println("9. Remove a Developer by ID");
        System.out.println("10. Sort Developers by Salary");
        System.out.println("11. Save data to files");
        System.out.println("12. Quit program");
        System.out.println("========================================");
    }
    
    //11. Save to file
    private static void saveData() {
        System.out.println("\n========== SAVE DATA ==========");
        devManager.saveToFile(DEV_FILE);
        projManager.saveToFile(PROJ_FILE);
    }
    
    //12. Exit program
    private static void quitProgram() {
        System.out.println("\n========== QUIT PROGRAM ==========");
        
        if (devManager.hasChanges() || projManager.hasChanges()) {
            boolean save = Inputter.getYesNo("Do you want to save the changes before exiting? (Y/N): ");
            if (save) {
                saveData();
            }
        }
        
        System.out.println("Thank you for using the program. Goodbye!");
        System.exit(0);
    }
}
