import java.util.Scanner;

public class Dashboard {

    private Scanner sc;

    private ProjectService projectService;
    private SkillService skillService;

        public Dashboard(String userEmail, Scanner sc) {

        this.sc = sc;

        projectService =
            new ProjectService(userEmail, sc);

        skillService =
            new SkillService(userEmail, sc);
    }


    public void showDashboard() {

        while (true) {

            System.out.println("\n=================================");
            System.out.println("        COLLABX DASHBOARD");
            System.out.println("=================================");

            System.out.println("1. Add Skills");
            System.out.println("2. View My Skills");
            System.out.println("3. Recommended Projects");
            System.out.println("4. Create Project");
            System.out.println("5. View Projects");
            System.out.println("6. Search Projects");
            System.out.println("7. Join Project");
            System.out.println("8. My Projects");
            System.out.println("9. Logout");

            System.out.println("=================================");

            System.out.print("Enter Choice: ");

            if (!sc.hasNextInt()) {

                System.out.println(
                        "Please enter a valid number!");

                sc.nextLine();

                continue;
            }

            int choice = sc.nextInt();

            sc.nextLine();


            switch (choice) {

                case 1:

                    skillService.addSkill();

                    break;


                case 2:

                    skillService.viewMySkills();

                    break;


                case 3:

                    projectService.recommendedProjects();

                    break;


                case 4:

                    projectService.createProject();

                    break;


                case 5:

                    projectService.viewProjects();

                    break;


                case 6:

                    projectService.searchProjects();

                    break;


                case 7:

                    projectService.joinProject();

                    break;


                case 8:

                    projectService.myProjects();

                    break;


                case 9:

                    System.out.println(
                            "Logging out...");

                    return;


                default:

                    System.out.println(
                            "Invalid Choice!");
            }
        }
    }
}