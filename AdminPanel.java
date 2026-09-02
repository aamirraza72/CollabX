import java.util.Scanner;

public class AdminPanel {

    private final Scanner sc;
    private final ProjectDAO projectDAO;
    private final int adminId;

    public AdminPanel(Scanner sc, int adminId) {
        this.sc = sc;
        this.adminId = adminId;
        this.projectDAO = new ProjectDAO(sc);
    }

    public void show() {
        int choice;
        do {
            System.out.println();
            System.out.println("========== ADMIN PANEL ==========");
            System.out.println("1. Create Project");
            System.out.println("2. View All Projects");
            System.out.println("3. Search Project");
            System.out.println("4. Manage Join Requests");
            System.out.println("5. View My Created Projects");
            System.out.println("6. Logout");
            System.out.println("================================");
            System.out.print("Enter Choice: ");
            choice = sc.nextInt();
            sc.nextLine();
            System.out.println("-----------------------------------------------");

            switch (choice) {
                case 1:
                    projectDAO.createProject();
                    break;
                case 2:
                    projectDAO.viewProjects();
                    break;
                case 3:
                    projectDAO.searchProjects();
                    break;
                case 4:
                    projectDAO.myProject(adminId);
                    break;
                case 5:
                    projectDAO.viewMyProjects(adminId);
                    break;
                case 6:
                    System.out.println("Admin Logging out...");
                    break;

                default:
                    System.out.println("Invalid choice!");
                    break;
            }
        } while (choice != 6);
    }
}
