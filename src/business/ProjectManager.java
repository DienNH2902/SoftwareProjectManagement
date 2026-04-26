package business;

import model.Developer;
import model.Project;
import tools.Acceptable;
import tools.Inputter;
import tools.FileUtils;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

public class ProjectManager implements Workable {

    private List<Project> projects;
    private DeveloperManager devManager;
    private boolean hasChanges;

    public ProjectManager(DeveloperManager devManager) {
        this.projects = new ArrayList<>();
        this.devManager = devManager;
        this.hasChanges = false;
    }

    //Load data from project.txt
    @Override
    public void loadFromFile(String filename) {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        sdf.setLenient(false);

        List<String> lines = FileUtils.readLinesFromFile(filename);

        try {
            for (String line : lines) {
                String[] parts = line.split(",");
                if (parts.length >= 5) {
                    String projectId = parts[0].trim();
                    String devId = parts[1].trim();
                    String projectName = parts[2].trim();
                    int duration = Integer.parseInt(parts[3].trim());
                    Date startDate = sdf.parse(parts[4].trim());

                    Project proj = new Project(projectId, devId, projectName, duration, startDate);
                    projects.add(proj);
                }
            }
            System.out.println("Loaded " + projects.size() + " projects from file.");
        } catch (ParseException | NumberFormatException e) {
            System.out.println("Error parsing data from file.");
        }
    }

    //Save data to project.txt
    @Override
    public void saveToFile(String filename) {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        List<String> lines = new ArrayList<>();

        for (Project proj : projects) {
            lines.add(proj.getProjectId() + ", " + proj.getDevId() + ", "
                    + proj.getProjectName() + ", " + proj.getDuration() + ", "
                    + sdf.format(proj.getStartDate()));
        }

        if (FileUtils.writeLinesToFile(filename, lines)) {
            hasChanges = false;
            System.out.println("Data saved successfully to " + filename);
        }
    }

    //List all projects
    @Override
    public void displayAll() {
        if (projects.isEmpty()) {
            System.out.println("No projects found!");
            return;
        }
        System.out.println("\n========== LIST OF PROJECTS ==========");
        System.out.printf("%-10s %-10s %-30s %10s %15s\n", "Proj ID", "Dev ID", "Project Name", "Duration", "Start Date");
        System.out.println("--------------------------------------------------------------------------------");
        for (Project proj : projects) {
            System.out.println(proj);
        }
        System.out.println("Total: " + projects.size() + " projects");
    }

    //6. Add a new Project
    public void addProject() {
        System.out.println("\n========== ADD NEW PROJECT ==========");

        //Enter project ID
        String projectId;
        do {
            projectId = Inputter.getString("Enter Project ID (PROJxx): ", Acceptable.PROJECT_ID_VALID);
            if (findById(projectId) != null) {
                System.out.println("Project ID already exists! Please try another ID.");
            } else {
                break;
            }
        } while (true);

        //Choose a Developer from Developers list
        List<Developer> devList = devManager.getDevelopers();
        if (devList.isEmpty()) {
            System.out.println("No developers available! Please add developers first.");
            return;
        }

        System.out.println("\nSelect Developer:");
        for (int i = 0; i < devList.size(); i++) {
            System.out.println((i + 1) + ". " + devList.get(i).getDevId() + " - " + devList.get(i).getFullName());
        }
        int choice = Inputter.getAnInteger("Enter choice: ", 1, devList.size());
        String devId = devList.get(choice - 1).getDevId();

        //Enter Project Name
        String projectName = Inputter.getString("Enter Project Name: ");

        //Enter Duration (>= 1)
        int duration = Inputter.getAnInteger("Enter Duration (months, >= 1): ", 1, Integer.MAX_VALUE);

        //Enter Start Date (at least tomorrow)
        Date startDate;
        do {
            startDate = Inputter.getDate("Enter Start Date (dd/MM/yyyy): ");

            Calendar cal = Calendar.getInstance();
            cal.set(Calendar.HOUR_OF_DAY, 23);
            cal.set(Calendar.MINUTE, 59);
            cal.set(Calendar.SECOND, 59);
            cal.set(Calendar.MILLISECOND, 999);
            Date endOfToday = cal.getTime();

            if (!startDate.after(endOfToday)) {
                System.out.println("Start date must be in the future (at least from tomorrow)!");
            } else {
                break;
            }
        } while (true);

        Project newProj = new Project(projectId, devId, projectName, duration, startDate);
        projects.add(newProj);
        hasChanges = true;
        System.out.println("Project added successfully!");
    }
    
    //Find project by ID
    public Project findById(String projectId) {
        for (Project proj : projects) {
            if (proj.getProjectId().equalsIgnoreCase(projectId)) {
                return proj;
            }
        }
        return null;
    }

    //7. List all Project of a Developer
    public void listProjectsByDeveloper() {
        System.out.println("\n========== LIST PROJECTS BY DEVELOPER ==========");

        List<Developer> devList = devManager.getDevelopers();
        if (devList.isEmpty()) {
            System.out.println("No developers found!");
            return;
        }

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        boolean hasAnyProject = false;

        for (Developer dev : devList) {
            List<Project> devProjects = new ArrayList<>();
            for (Project proj : projects) {
                if (proj.getDevId().equalsIgnoreCase(dev.getDevId())) {
                    devProjects.add(proj);
                }
            }

            if (!devProjects.isEmpty()) {
                hasAnyProject = true;
                System.out.println("\nDeveloper: " + dev.getDevId() + " - " + dev.getFullName());
                System.out.printf("  %-10s %-30s %10s %15s\n", "Proj ID", "Project Name", "Duration", "Start Date");
                System.out.println("  ------------------------------------------------------------------------");
                for (Project proj : devProjects) {
                    System.out.printf("  %-10s %-30s %10d %15s\n",
                            proj.getProjectId(), proj.getProjectName(),
                            proj.getDuration(), sdf.format(proj.getStartDate()));
                }
            }
        }

        if (!hasAnyProject) {
            System.out.println("No projects assigned to any developer!");
        }
    }

    //8. Calculate total Experience
    public void calculateTotalExperience() {
        System.out.println("\n========== CALCULATE TOTAL EXPERIENCE ==========");
        String devId = Inputter.getString("Enter Developer ID: ", Acceptable.DEV_ID_VALID);

        Developer dev = devManager.findById(devId);
        if (dev == null) {
            System.out.println("Developer ID does not exist!");
            return;
        }

        int totalMonths = 0;
        List<Project> devProjects = new ArrayList<>();
        for (Project proj : projects) {
            if (proj.getDevId().equalsIgnoreCase(devId)) {
                totalMonths = totalMonths + proj.getDuration();
                devProjects.add(proj);
            }
        }

        System.out.println("\nDeveloper: " + dev.getDevId() + " - " + dev.getFullName());
        System.out.println("Number of projects: " + devProjects.size());
        System.out.println("Total experience: " + totalMonths + " months");
    }

    //Check if Developer has assigned to any Project
    public boolean hasProjects(String devId) {
        for (Project proj : projects) {
            if (proj.getDevId().equalsIgnoreCase(devId)) {
                return true;
            }
        }
        return false;
    }

    //Check has changed info
    @Override
    public boolean hasChanges() {
        return hasChanges;
    }

    //Get Project list
    public List<Project> getProjects() {
        return projects;
    }
}
