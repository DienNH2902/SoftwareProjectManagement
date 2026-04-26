package model;

import java.util.ArrayList;
import java.util.List;

public class Developer {
    private String devId;
    private String fullName;
    private List<String> programmingLanguages;
    private int salary;
    
    public Developer() {
        this.devId = "";
        this.fullName = "";
        this.programmingLanguages = new ArrayList<>();
        this.salary = 0;
    }
    
    public Developer(String devId, String fullName, List<String> programmingLanguages, int salary) {
        this.devId = devId;
        this.fullName = fullName;
        this.programmingLanguages = programmingLanguages;
        this.salary = salary;
    }
    
    public String getDevId() {
        return devId;
    }
    
    public String getFullName() {
        return fullName;
    }
    
    public List<String> getProgrammingLanguages() {
        return programmingLanguages;
    }
    
    public int getSalary() {
        return salary;
    }
    
    public void setDevId(String devId) {
        this.devId = devId;
    }
    
    public void setFullName(String fullName) {
        this.fullName = fullName;
    }
    
    public void setProgrammingLanguages(List<String> programmingLanguages) {
        this.programmingLanguages = programmingLanguages;
    }
    
    public void setSalary(int salary) {
        this.salary = salary;
    }
    
    @Override
    public String toString() {
        return String.format("%-10s %-25s %-30s %10d", 
            devId, fullName, programmingLanguages.toString(), salary);
    }
    
//    @Override
//    public boolean equals(Object obj) {
//        if (this == obj) return true;
//        if (obj == null || getClass() != obj.getClass()) return false;
//        Developer dev = (Developer) obj;
//        return devId.equals(dev.devId);
//    }
}
