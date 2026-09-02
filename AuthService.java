import java.util.Scanner;

public class AuthService {

    private final Scanner sc;
    private final InsertData data = new InsertData();
    private final Dashboard dashboard;
    private final AdminPanel adminPanel;

    public AuthService(Scanner sc) {
        this.sc = sc;
        this.dashboard = new Dashboard(sc);
        this.adminPanel = new AdminPanel(sc, 1);
    }

    //register on collabX
    public void register() {

        System.out.println("===== REGISTER =====");

        String name;
        do {
            System.out.print("Enter Name: ");
            name = sc.nextLine().trim();
            if (name.isEmpty()) {
                System.out.println("Name cannot be empty!");
            }
        } while (name.isEmpty());

        String email;
        while (true) {
            System.out.print("Enter Email: ");
            email = sc.nextLine().trim();

            if (email.isEmpty()) {
                System.out.println("Email cannot be empty!");
                continue;
            }

            if (data.emailExists(email)) {
                System.out.println("Email already exists! Please enter a different email.");
            } else {
                break;
            }
        }

        String password;
        do {
            System.out.print("Enter Password: ");
            password = sc.nextLine();
            if (password.isEmpty()) {
                System.out.println("Password cannot be empty!");
            }
        } while (password.isEmpty());

        boolean result = data.userData(name, email, password);

        if (result) {
            System.out.println("Registration Successful!");
            System.out.println("Welcome " + name);
        } else {
            System.out.println("Registration Failed!");
        }
    }

    public void login() {

        System.out.println("===== LOGIN =====");

        System.out.print("Enter Email: ");
        String email = sc.nextLine().trim();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        int userId = data.loginUser(email, password);

        if (userId != -1) {
            System.out.println("Login Successful!");
            
            if (userId == 1) {
                System.out.println("Welcome Admin!");
                adminPanel.show();
            } else {
                dashboard.show(userId);
            }
        } else {
            System.out.println("Invalid Email or Password!");
        }
    }
}
