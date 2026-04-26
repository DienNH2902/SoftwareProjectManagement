package business;

import model.Developer;
import tools.Acceptable;
import tools.Inputter;
import tools.FileUtils;
import java.util.*;
import model.Project;

public class DeveloperManager implements Workable {

    private List<Developer> developers;
    private ProjectManager projManager;
    private boolean hasChanges;

    public DeveloperManager() {
        this.developers = new ArrayList<>();
        this.hasChanges = false;
    }

    public void setProjectManager(ProjectManager projManager) {
        this.projManager = projManager;
    }

    //Load data from developers.txt
    @Override
    public void loadFromFile(String filename) {
        List<String> lines = FileUtils.readLinesFromFile(filename);

        for (String line : lines) {
            try {
                // Tim vi tri cua dau [ va ]
                int bracketStart = line.indexOf('[');
                int bracketEnd = line.indexOf(']');

                if (bracketStart == -1 || bracketEnd == -1 || bracketEnd < bracketStart) {
                    System.out.println("Invalid format: " + line);
                    continue;
                }

                // Tach phan truoc dau [
                String beforeBracket = line.substring(0, bracketStart);
                String[] firstParts = beforeBracket.split(",");

                if (firstParts.length < 2) {
                    System.out.println("Invalid format: " + line);
                    continue;
                }

                String devId = firstParts[0].trim();
                String fullName = firstParts[1].trim();

                // Lay phan trong dau []
                String langStr = line.substring(bracketStart + 1, bracketEnd).trim();
                List<String> languages = new ArrayList<>();
                if (!langStr.isEmpty()) {
                    String[] langs = langStr.split(",");
                    for (String lang : langs) {
                        String trimmed = lang.trim();
                        if (!trimmed.isEmpty()) {
                            languages.add(trimmed);
                        }
                    }
                }

                // Lay phan sau dau ]
                String afterBracket = line.substring(bracketEnd + 1).trim();
                if (afterBracket.startsWith(",")) {
                    afterBracket = afterBracket.substring(1).trim();
                }

                int salary = Integer.parseInt(afterBracket);

                Developer dev = new Developer(devId, fullName, languages, salary);
                developers.add(dev);

            } catch (NumberFormatException | StringIndexOutOfBoundsException e) {
                System.out.println("Error parsing line: " + line);
            }
        }
        System.out.println("Loaded " + developers.size() + " developers from file.");
    }

    //Save data to file developers.txt
    @Override
    public void saveToFile(String filename) {
        List<String> lines = new ArrayList<>();
        for (Developer dev : developers) {
            lines.add(dev.getDevId() + ", " + dev.getFullName() + ", "
                    + dev.getProgrammingLanguages().toString() + ", " + dev.getSalary());
        }

        if (FileUtils.writeLinesToFile(filename, lines)) {
            hasChanges = false;
            System.out.println("Data saved successfully to " + filename);
        }
    }

    //1. Display all Developers
    @Override
    public void displayAll() {
        if (developers.isEmpty()) {
            System.out.println("No developers found!");
            return;
        }

//        developers.sort((d1, d2) -> Integer.compare(d1.getSalary(), d2.getSalary()));
        developers.sort((d1, d2) -> d1.getFullName().compareTo(d2.getFullName()));
        System.out.println("\n=============================== LIST OF DEVELOPERS ===============================");
        System.out.printf("%-10s %-25s %-30s %10s\n", "ID", "Name", "Languages", "Salary");
        System.out.println("--------------------------------------------------------------------------------");
        for (Developer dev : developers) {
            System.out.println(dev);
        }
        System.out.println("\nTotal: " + developers.size() + " developers");
    }

    //2. Add new Developer
    public void addDeveloper() {
        System.out.println("\n============================== ADD NEW DEVELOPER ==============================");

        //Check ID exist
        String devId;
        do {
            devId = Inputter.getString("Enter DEV ID: ", Acceptable.DEV_ID_VALID);

            if (findById(devId) != null) {
                System.out.println("This ID is already existed");
            } else {
                break;
            }
        } while (true);

        //fullName
        String fullName;

        do {
            fullName = Inputter.getString("Enter Dev full name (at least 2 words): ");

            String[] words = fullName.trim().split("\\s+");
            if (words.length < 2) {
                System.out.println("Full name must at least 2 words");
            } else {
                fullName = String.join(" ", words);
                break;
            }
        } while (true);
        
        //Languages
        List<String> languages = new ArrayList<>();
        
        String langInput;
        langInput = Inputter.getString("Enter languages split by comma: ");
        String[] langs = langInput.split(",");
        for (String lang : langs) {
            String trimmed = lang.trim();
            if (!trimmed.isEmpty()) {
                languages.add(trimmed);
            }
        }

        if (languages.isEmpty()) {
            System.out.println("Programming Languages cannot be empty! Adding failed.");
            return;
        }
        //Salary (>= 1000)
        int salary = Inputter.getAnInteger("Enter Salary (>= 1000 USD): ", 1000, Integer.MAX_VALUE);

        Developer newDev = new Developer(devId, fullName, languages, salary);
        developers.add(newDev);
        hasChanges = true;
        System.out.println("New developer added successfully!");
    }

    //Find Developer by ID
    public Developer findById(String devId) {
        for (Developer dev : developers) {
            if (dev.getDevId().equalsIgnoreCase(devId)) {
                return dev;
            }
        }
        return null;
    }

    //3. Search Developer by ID
    public void searchById() {
        System.out.println("\n========== SEARCH DEVELOPER BY ID ==========");
        String devId = Inputter.getString("\nEnter Developer ID: ", Acceptable.DEV_ID_VALID);
        Developer dev = findById(devId);

        if (dev == null) {
            System.out.println("\nDeveloper ID does not exist!");
        } else {
            System.out.printf("%-10s %-25s %-30s %10s\n", "ID", "Name", "Languages", "Salary");
            System.out.println("--------------------------------------------------------------------------------");
            System.out.println(dev);
        }
    }

    //4. Update a Developer's salary by ID
    public void updateSalary() {
        System.out.println("\n========== UPDATE DEVELOPER SALARY ==========");
        String devId = Inputter.getString("Enter Developer ID: ", Acceptable.DEV_ID_VALID);
        Developer dev = findById(devId);

        if (dev == null) {
            System.out.println("Developer ID does not exist!");
        } else {
            System.out.println("Current salary: " + dev.getSalary() + " USD");
            int newSalary = Inputter.getAnInteger("Enter new Salary (>= 1000 USD): ", 1000, Integer.MAX_VALUE);
            dev.setSalary(newSalary);
            hasChanges = true;
            System.out.println("Salary updated successfully!");
        }
    }

    //5. List all Developers by Languge
    public void listByLanguage() {
        System.out.println("\n========== LIST DEVELOPERS BY LANGUAGE ==========");
        String language = Inputter.getString("Enter Programming Language: ");

        List<Developer> result = new ArrayList<>();
        for (Developer dev : developers) {
            for (String lang : dev.getProgrammingLanguages()) {
                if (lang.toLowerCase().contains(language.toLowerCase())) {
                    result.add(dev);
                    break;
                }
            }
        }

        if (result.isEmpty()) {
            System.out.println("No developers found with language: " + language);
        } else {
            result.sort((d1, d2) -> Integer.compare(d1.getSalary(), d2.getSalary()));
            System.out.printf("%-10s %-25s %-30s %10s\n", "ID", "Name", "Languages", "Salary");
            System.out.println("--------------------------------------------------------------------------------");
            for (Developer dev : result) {
                System.out.println(dev);
            }
            System.out.println("Total: " + result.size() + " developers");
        }
    }

    //9. Remove a Developer by ID
    public void removeDeveloper() {
        System.out.println("\n========== REMOVE DEVELOPER ==========");
        String devId = Inputter.getString("Enter Developer ID: ", Acceptable.DEV_ID_VALID);

        if (findById(devId) == null) {
            System.out.println("Developer ID does not exist!");
            return;
        }

        Developer dev = findById(devId);
        List<Project> devProjects = projManager.getProjects();

        for (Project proj : devProjects) {
            if (proj.getDevId().equalsIgnoreCase(devId)) {
                System.out.println("Cannot delete: This developer is currently assigned to projects '"
                        + proj.getProjectName() + "'!");
                return;
            }
        }

        developers.remove(dev);
        hasChanges = true;
        System.out.println("Developer removed successfully!");
    }

    //Sort Developer by Salary
    public void sortBySalary() {
        if (developers.isEmpty()) {
            System.out.println("No developers found to sort!");
            return;
        }

        System.out.println("\n========== SORT DEVELOPERS BY SALARY (ASCENDING) ==========");

        developers.sort((d1, d2) -> Integer.compare(d1.getSalary(), d2.getSalary()));

        System.out.printf("%-10s %-25s %-30s %10s\n", "ID", "Name", "Languages", "Salary");
        System.out.println("--------------------------------------------------------------------------------");

        for (Developer dev : developers) {
            System.out.println(dev);
        }

        System.out.println("\nTotal: " + developers.size() + " developers");
    }

    //Check has changed info
    @Override
    public boolean hasChanges() {
        return hasChanges;
    }

    //Get all Developers
    public List<Developer> getDevelopers() {
        return developers;
    }
}
