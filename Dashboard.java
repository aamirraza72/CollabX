import java.util.Scanner;

public class Dashboard {

    private final Scanner sc;
    private final ProjectDAO projectDAO;

    public Dashboard(Scanner sc) {
        this.sc = sc;
        this.projectDAO = new ProjectDAO(sc);
    }

    public void show(int userId) {
        int choice;
        do {
            System.out.println();
            System.out.println("=========CollabX Dashboard====");
            System.out.println("1. Create Project");
            System.out.println("2. View Project");
            System.out.println("3. Search Project");
            System.out.println("4. Join project");
            System.out.println("5. My Projects");
            System.out.println("6. Logout");
            System.out.println();
            System.out.print("Enter Choice: ");
            choice = sc.nextInt();
            sc.nextLine();   // leftover Enter consume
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
                    projectDAO.joinProject(userId);
                    break;
                case 5:
                    projectDAO.myProject(userId);
                    break;
                case 6:
                    System.out.println("Logging out...");
                    break;

                default:
                    System.out.println("Invalid choice!");
                    break;
            }
        } while (choice != 6);
    }
  
}

