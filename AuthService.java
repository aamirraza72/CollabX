import java.util.Scanner;

public class AuthService {

        private final Scanner sc;
        private final insertdata data;

        public AuthService(Scanner sc) {
                this.sc = sc;
                data = new insertdata();
        }

        public void register() {
                System.out.println("===== REGISTER =====");

                System.out.print("Enter Name: ");
                String name = sc.nextLine().trim();

                System.out.print("Enter Email: ");
                String email = sc.nextLine().trim();

                System.out.print("Enter Password: ");
                String password = sc.nextLine();

                if (name.isEmpty() || email.isEmpty() || password.isEmpty()) {
                        System.out.println("Name, email and password cannot be empty!");
                        return;
                }

                if (data.emailExists(email)) {
                        System.out.println("Email is already registered!");
                        return;
                }

                if (data.userData(name, email, password)) {
                        System.out.println("Registration successful!");
                } else {
                        System.out.println("Registration failed!");
                }
        }

        public void login() {
                System.out.println("===== LOGIN =====");

                System.out.print("Enter Email: ");
                String email = sc.nextLine().trim();

                System.out.print("Enter Password: ");
                String password = sc.nextLine();

                if (data.loginUser(email, password)) {
                        System.out.println("Login Successful!");
                        System.out.println("Welcome to CollabX!");
                        new Dashboard(email, sc).showDashboard();
                } else {
                        System.out.println("Invalid Email or Password!");
                }
        }
}