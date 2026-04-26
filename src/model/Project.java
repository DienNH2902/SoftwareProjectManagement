package model;

import java.text.SimpleDateFormat;
import java.util.Date;

public class Project {
    private String projectId;
    private String devId;
    private String projectName;
    private int duration;
    private Date startDate;
    
    public Project() {
        this.projectId = "";
        this.devId = "";
        this.projectName = "";
        this.duration = 0;
        this.startDate = new Date();
    }
    
    public Project(String projectId, String devId, String projectName, int duration, Date startDate) {
        this.projectId = projectId;
        this.devId = devId;
        this.projectName = projectName;
        this.duration = duration;
        this.startDate = startDate;
    }
    
    public String getProjectId() {
        return projectId;
    }
    
    public String getDevId() {
        return devId;
    }
    
    public String getProjectName() {
        return projectName;
    }
    
    public int getDuration() {
        return duration;
    }
    
    public Date getStartDate() {
        return startDate;
    }

    public void setProjectId(String projectId) {
        this.projectId = projectId;
    }
    
    public void setDevId(String devId) {
        this.devId = devId;
    }
    
    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }
    
    public void setDuration(int duration) {
        this.duration = duration;
    }
    
    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }
    
    @Override
    public String toString() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        return String.format("%-10s %-10s %-30s %10d %15s", 
            projectId, devId, projectName, duration, sdf.format(startDate));
    }
    
//    @Override
//    public boolean equals(Object obj) {
//        if (this == obj) return true;
//        if (obj == null || getClass() != obj.getClass()) return false;
//        Project proj = (Project) obj;
//        return projectId.equals(proj.projectId);
//    }
}
