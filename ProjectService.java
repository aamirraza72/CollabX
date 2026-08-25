import java.sql.*;
import java.util.Scanner;

public class ProjectService {

    private Scanner sc;

    private String userEmail;

    public ProjectService(String userEmail, Scanner sc) {
        this.userEmail = userEmail;
        this.sc = sc;
    }


    // =========================================
    // CREATE PROJECT
    // =========================================

    public void createProject() {

        System.out.println("\n===== CREATE PROJECT =====");

        System.out.print("Enter Project Name: ");
        String projectName = sc.nextLine().trim();

        if (projectName.isEmpty()) {
            System.out.println("Project name cannot be empty!");
            return;
        }

        System.out.print("Enter Project Description: ");
        String description = sc.nextLine().trim();


        // CREATE PROJECT
        String query =
                "INSERT INTO projects " +
                "(project_name, description, created_by) " +
                "VALUES (?, ?, ?)";

        try (Connection con = databaseMangament.getConnection();
             PreparedStatement ps =
                     con.prepareStatement(query,
                             Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, projectName);
            ps.setString(2, description);
            ps.setString(3, userEmail);

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();

            int projectId = 0;

            if (rs.next()) {
                projectId = rs.getInt(1);
            }

            System.out.println("Project created successfully!");

            // ADD REQUIRED SKILLS
            System.out.println("\nEnter required skills.");
            System.out.println("Type 'done' when finished.");

            while (true) {

                System.out.print("Required Skill: ");

                String skill = sc.nextLine().trim();

                if (skill.equalsIgnoreCase("done")) {
                    break;
                }

                if (skill.isEmpty()) {
                    System.out.println("Skill cannot be empty!");
                    continue;
                }

                String skillQuery =
                        "INSERT INTO project_skills " +
                        "(project_id, skill_name) VALUES (?, ?)";

                try (PreparedStatement skillPs =
                             con.prepareStatement(skillQuery)) {

                    skillPs.setInt(1, projectId);
                    skillPs.setString(2, skill);

                    skillPs.executeUpdate();

                    System.out.println(
                            "Skill added: " + skill);
                }
            }

        } catch (SQLException e) {

            e.printStackTrace();
        }
    }


    // =========================================
    // VIEW ALL PROJECTS
    // =========================================

    public void viewProjects() {

        System.out.println("\n===== ALL PROJECTS =====");

        String query = "SELECT * FROM projects";

        try (Connection con = databaseMangament.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            boolean found = false;

            while (rs.next()) {

                found = true;

                int projectId = rs.getInt("id");

                System.out.println("\n----------------------------");

                System.out.println(
                        "Project ID   : " + projectId);

                System.out.println(
                        "Project Name : " +
                        rs.getString("project_name"));

                System.out.println(
                        "Description  : " +
                        rs.getString("description"));

                System.out.println(
                        "Created By   : " +
                        rs.getString("created_by"));

                showRequiredSkills(projectId);
            }

            if (!found) {
                System.out.println("No projects found.");
            }

        } catch (SQLException e) {

            e.printStackTrace();
        }
    }


    // =========================================
    // SHOW REQUIRED SKILLS
    // =========================================

    private void showRequiredSkills(int projectId)
            throws SQLException {

        String query =
                "SELECT skill_name FROM project_skills " +
                "WHERE project_id = ?";

        try (Connection con = databaseMangament.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, projectId);

            ResultSet rs = ps.executeQuery();

            System.out.print("Required Skills: ");

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.print(
                        rs.getString("skill_name") + " ");
            }

            if (!found) {
                System.out.print("Not specified");
            }

            System.out.println();
        }
    }


    // =========================================
    // SEARCH PROJECTS
    // =========================================

    public void searchProjects() {

        System.out.println("\n===== SEARCH PROJECT =====");

        System.out.print("Enter project name: ");

        String name = sc.nextLine();

        String query =
                "SELECT * FROM projects " +
                "WHERE project_name LIKE ?";

        try (Connection con = databaseMangament.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, "%" + name + "%");

            ResultSet rs = ps.executeQuery();

            boolean found = false;

            while (rs.next()) {

                found = true;

                int projectId = rs.getInt("id");

                System.out.println("\n----------------------------");

                System.out.println(
                        "Project ID   : " + projectId);

                System.out.println(
                        "Project Name : " +
                        rs.getString("project_name"));

                System.out.println(
                        "Description  : " +
                        rs.getString("description"));

                System.out.println(
                        "Created By   : " +
                        rs.getString("created_by"));

                showRequiredSkills(projectId);
            }

            if (!found) {
                System.out.println("No project found.");
            }

        } catch (SQLException e) {

            e.printStackTrace();
        }
    }


    // =========================================
    // JOIN PROJECT
    // =========================================

    public void joinProject() {

        System.out.println("\n===== JOIN PROJECT =====");

        System.out.print("Enter Project ID: ");

        if (!sc.hasNextInt()) {

            System.out.println("Invalid Project ID!");

            sc.nextLine();

            return;
        }

        int projectId = sc.nextInt();
        sc.nextLine();


        // CHECK PROJECT
        String checkQuery =
                "SELECT * FROM projects WHERE id = ?";

        try (Connection con = databaseMangament.getConnection();
             PreparedStatement ps =
                     con.prepareStatement(checkQuery)) {

            ps.setInt(1, projectId);

            ResultSet rs = ps.executeQuery();

            if (!rs.next()) {

                System.out.println(
                        "Project does not exist.");

                return;
            }

        } catch (SQLException e) {

            e.printStackTrace();

            return;
        }


        // CHECK ALREADY JOINED
        String memberCheck =
                "SELECT * FROM project_members " +
                "WHERE project_id = ? AND user_email = ?";

        try (Connection con = databaseMangament.getConnection();
             PreparedStatement ps =
                     con.prepareStatement(memberCheck)) {

            ps.setInt(1, projectId);
            ps.setString(2, userEmail);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println(
                        "You already joined this project.");

                return;
            }

        } catch (SQLException e) {

            e.printStackTrace();

            return;
        }


        // JOIN
        String query =
                "INSERT INTO project_members " +
                "(project_id, user_email) VALUES (?, ?)";

        try (Connection con = databaseMangament.getConnection();
             PreparedStatement ps =
                     con.prepareStatement(query)) {

            ps.setInt(1, projectId);
            ps.setString(2, userEmail);

            ps.executeUpdate();

            System.out.println(
                    "Successfully joined project!");

        } catch (SQLException e) {

            e.printStackTrace();
        }
    }


    // =========================================
    // MY PROJECTS
    // =========================================

    public void myProjects() {

        System.out.println("\n===== MY PROJECTS =====");

        String query =
                "SELECT DISTINCT p.* " +
                "FROM projects p " +
                "LEFT JOIN project_members pm " +
                "ON p.id = pm.project_id " +
                "WHERE p.created_by = ? " +
                "OR pm.user_email = ?";

        try (Connection con = databaseMangament.getConnection();
             PreparedStatement ps =
                     con.prepareStatement(query)) {

            ps.setString(1, userEmail);
            ps.setString(2, userEmail);

            ResultSet rs = ps.executeQuery();

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("\n----------------------------");

                System.out.println(
                        "Project ID   : " +
                        rs.getInt("id"));

                System.out.println(
                        "Project Name : " +
                        rs.getString("project_name"));

                System.out.println(
                        "Description  : " +
                        rs.getString("description"));

                System.out.println(
                        "Created By   : " +
                        rs.getString("created_by"));
            }

            if (!found) {

                System.out.println(
                        "You have no projects.");
            }

        } catch (SQLException e) {

            e.printStackTrace();
        }
    }


    // =========================================
    // RECOMMENDED PROJECTS
    // =========================================

    public void recommendedProjects() {

        System.out.println(
                "\n===== RECOMMENDED PROJECTS =====");

        String query =
                "SELECT p.id, p.project_name, " +
                "p.description, p.created_by, " +
                "COUNT(DISTINCT ps.skill_name) AS matched_skills " +
                "FROM projects p " +
                "JOIN project_skills ps " +
                "ON p.id = ps.project_id " +
                "JOIN user_skills us " +
                "ON LOWER(ps.skill_name) = LOWER(us.skill_name) " +
                "WHERE us.user_email = ? " +
                "GROUP BY p.id, p.project_name, " +
                "p.description, p.created_by " +
                "ORDER BY matched_skills DESC";

        try (Connection con = databaseMangament.getConnection();
             PreparedStatement ps =
                     con.prepareStatement(query)) {

            ps.setString(1, userEmail);

            ResultSet rs = ps.executeQuery();

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println(
                        "\n🔥 Recommended Project");

                System.out.println(
                        "----------------------------");

                System.out.println(
                        "Project ID   : " +
                        rs.getInt("id"));

                System.out.println(
                        "Project Name : " +
                        rs.getString("project_name"));

                System.out.println(
                        "Description  : " +
                        rs.getString("description"));

                System.out.println(
                        "Created By   : " +
                        rs.getString("created_by"));

                System.out.println(
                        "Matched Skills : " +
                        rs.getInt("matched_skills"));
            }

            if (!found) {

                System.out.println(
                        "No projects match your skills yet.");
            }

        } catch (SQLException e) {

            e.printStackTrace();
        }
    }
}