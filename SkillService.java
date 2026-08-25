import java.sql.*;
import java.util.Scanner;

public class SkillService {

    private Scanner sc;

    private String userEmail;

    public SkillService(String userEmail, Scanner sc) {
        this.userEmail = userEmail;
        this.sc = sc;
    }


    // ADD SKILL
    public void addSkill() {

        System.out.println("\n===== ADD SKILL =====");

        System.out.print("Enter Skill: ");

        String skill = sc.nextLine().trim();

        if (skill.isEmpty()) {
            System.out.println("Skill cannot be empty!");
            return;
        }

        String query =
                "INSERT INTO user_skills (user_email, skill_name) VALUES (?, ?)";

        try (Connection con = databaseMangament.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, userEmail);
            ps.setString(2, skill);

            ps.executeUpdate();

            System.out.println("Skill added successfully!");

        } catch (SQLIntegrityConstraintViolationException e) {

            System.out.println("You already have this skill!");

        } catch (SQLException e) {

            e.printStackTrace();
        }
    }


    // VIEW MY SKILLS
    public void viewMySkills() {

        System.out.println("\n===== MY SKILLS =====");

        String query =
                "SELECT skill_name FROM user_skills WHERE user_email = ?";

        try (Connection con = databaseMangament.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, userEmail);

            ResultSet rs = ps.executeQuery();

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("- " +
                        rs.getString("skill_name"));
            }

            if (!found) {
                System.out.println("You have not added any skills.");
            }

        } catch (SQLException e) {

            e.printStackTrace();
        }
    }
}