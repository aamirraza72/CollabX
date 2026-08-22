import java.util.Scanner;

public class AuthService {

    Scanner sc = new Scanner(System.in);

   public void register() {

    System.out.println("===== REGISTER =====");

    System.out.print("Enter Name: ");
    String name = sc.nextLine();

    System.out.print("Enter Email: ");
    String email = sc.nextLine();

    System.out.print("Enter Password: ");
    String password = sc.nextLine();

    User user = new User(name, email, password);

    System.out.println("Registration Successful!");
    System.out.println("Welcome " + user.name);
}

    public void login() {

        System.out.println("\n===== LOGIN =====");

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        System.out.println("Login Successful!");
    }
}