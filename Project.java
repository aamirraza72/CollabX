public class Project {

    private int id;
    private String projectName;
    private String description;
    private int createdBy;

    // Constructor
    public Project(int id, String projectName, String description, int createdBy) {
        this.id = id;
        this.projectName = projectName;
        this.description = description;
        this.createdBy = createdBy;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getProjectName() {
        return projectName;
    }

    public String getDescription() {
        return description;
    }

    public int getCreatedBy() {
        return createdBy;
    }

    // setters method
    public void setId(int id) {
        this.id = id;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setCreatedBy(int createdBy) {
        this.createdBy = createdBy;
    }
}