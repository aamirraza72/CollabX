import java.sql.*;
import java.util.Scanner;

public class ProjectDAO {

    private Scanner sc;

    public ProjectDAO(Scanner sc) {
        this.sc = sc;
    }

    private boolean userExists(int userId) {
        String query = "SELECT id FROM registration WHERE id = ?";
        
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {
            
            ps.setInt(1, userId);
            
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    private boolean projectExists(int projectId) {
        String query = "SELECT id FROM projects WHERE id = ?";
        
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {
            
            ps.setInt(1, projectId);
            
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public void createProject() {
        System.out.println("Enter project name: ");
        String projectName = sc.nextLine();

        System.out.println("Enter description: ");
        String description = sc.nextLine();

        System.out.println("Enter user ID: ");
        int createdBy = sc.nextInt();
        sc.nextLine();

        if (!userExists(createdBy)) {
            System.out.println("Error: User ID " + createdBy + " does not exist!");
            return;
        }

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
            System.out.println("Error creating project: " + e.getMessage());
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

    public void joinProject(int userId) {
        System.out.print("Enter Project ID: ");
        int projectId = sc.nextInt(); 
        sc.nextLine();

        if (!projectExists(projectId)) {
            System.out.println("Error: Project ID " + projectId + " does not exist!");
            return;
        }

        String query = "INSERT INTO project_join_requests (project_id, user_id) VALUES (?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, projectId);
            ps.setInt(2, userId);

            ps.executeUpdate();

            System.out.println("Join request sent.\n Pending from project admin.");

        } catch (SQLException e) {
            System.out.println("Error sending join request: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void myProject(int userId) {
        String query = "SELECT project_join_requests.id AS request_id, " +
                       "project_join_requests.user_id, " +
                       "projects.id AS project_id, " +
                       "projects.project_name, " +
                       "project_join_requests.status " +
                       "FROM project_join_requests " +
                       "JOIN projects " +
                       "ON project_join_requests.project_id = projects.id " +
                       "WHERE projects.created_by = ? " +
                       "AND project_join_requests.status = 'PENDING'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, userId);

            try (ResultSet rs = ps.executeQuery()) {

                boolean found = false;

                while (rs.next()) {
                    found = true;

                    System.out.println("Request ID: " + rs.getInt("request_id"));
                    System.out.println("User ID: " + rs.getInt("user_id"));
                    System.out.println("Project ID: " + rs.getInt("project_id"));
                    System.out.println("Project Name: " + rs.getString("project_name"));
                    System.out.println("Status: " + rs.getString("status"));
                }

                if (!found) {
                    System.out.println("No pending requests.");
                    return;
                }
            }

            System.out.print("Enter Request ID: ");
            int requestId = sc.nextInt();

            System.out.println("1. Approve");
            System.out.println("2. Reject");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            if (choice == 1) {

                String memberQuery =
                        "INSERT INTO project_members (project_id, user_id) " +
                        "SELECT project_id, user_id FROM project_join_requests WHERE id = ?";

                String updateQuery =
                        "UPDATE project_join_requests SET status = 'APPROVED' WHERE id = ?";

                try (PreparedStatement ps1 = con.prepareStatement(memberQuery)) {
                    ps1.setInt(1, requestId);
                    ps1.executeUpdate();
                }

                try (PreparedStatement ps2 = con.prepareStatement(updateQuery)) {
                    ps2.setInt(1, requestId);
                    ps2.executeUpdate();
                }

                System.out.println("Request Approved!");

            } else if (choice == 2) {

                String query2 =
                        "UPDATE project_join_requests SET status = 'REJECTED' WHERE id = ?";

                try (PreparedStatement ps2 = con.prepareStatement(query2)) {
                    ps2.setInt(1, requestId);
                    ps2.executeUpdate();

                    System.out.println("Request Rejected!");
                }

            } else {
                System.out.println("Invalid choice!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void viewMyProjects(int adminId) {
        String query = "SELECT id, project_name, description, created_by FROM projects WHERE created_by = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, adminId);

            try (ResultSet rs = ps.executeQuery()) {

                boolean found = false;

                System.out.println("\n===== Your Created Projects =====");
                while (rs.next()) {
                    found = true;

                    System.out.println("Project ID: " + rs.getInt("id"));
                    System.out.println("Project Name: " + rs.getString("project_name"));
                    System.out.println("Description: " + rs.getString("description"));
                    System.out.println("-----------------------------");
                }

                if (!found) {
                    System.out.println("You have not created any projects yet.");
                }

            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}