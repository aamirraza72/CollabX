import java.sql.*;
import java.util.Scanner;

public class ProjectDAO {

    private Scanner sc;

    public ProjectDAO(Scanner sc) {
        this.sc = sc;
    }

    public void createProject() {

        System.out.println("Enter project name: ");
        String projectName = sc.nextLine();

        System.out.println("Enter description: ");
        String description = sc.nextLine();

        System.out.println("Enter user ID: ");
        int createdBy = sc.nextInt();

    Project project = new Project(0, projectName, description, createdBy);
        String sql = "INSERT INTO projects (project_name, description, created_by) VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, project.getProjectName());
            ps.setString(2, project.getDescription());
            ps.setInt(3, project.getCreatedBy());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Project created successfully!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    
    }

    public void viewProjects() {
        
    }

    public void searchProjects() {
        
    }
}