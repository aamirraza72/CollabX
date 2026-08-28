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
        sc.nextLine();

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

        String query = "SELECT id, project_name, description, created_by FROM projects";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            boolean found = false;

            while (rs.next()) {
                found = true;

                System.out.println("Project ID: " + rs.getInt("id"));
                System.out.println("Project Name: " + rs.getString("project_name"));
                System.out.println("Description: " + rs.getString("description"));
                System.out.println("Created By: " + rs.getInt("created_by"));
                System.out.println("-----------------------------");
            }

            if (!found) {
                System.out.println("No projects found.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void searchProjects() {

        System.out.print("Enter keyword: ");
        String keywordToSearch = sc.nextLine();

        String query = "SELECT project_name, description FROM projects " +
                       "WHERE project_name LIKE ? OR description LIKE ?";

        boolean found = false;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, "%" + keywordToSearch + "%");
            ps.setString(2, "%" + keywordToSearch + "%");

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    found = true;

                    System.out.println("Project Name: " + rs.getString("project_name"));
                    System.out.println("Description: " + rs.getString("description"));
                    System.out.println("-----------------------------");
                }

                if (!found) {
                    System.out.println("No project found.");
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}