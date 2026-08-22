import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        AuthService auth = new AuthService();

        System.out.println("=================================");
        System.out.println("WELCOME TO COLLABX");
        System.out.println("1. Register");
        System.out.println("2. Login");
        System.out.println("3. Exit");
        System.out.println("=================================");

        System.out.print("Enter Choice: ");
        int choice = sc.nextInt();

        switch (choice) {

         case 1:
        auth.register();
         break;

        case 2:
        auth.login();
         break;

            case 3:
                System.out.println("Thank you for using CollabX!");
                break;

            default:
                System.out.println("Invalid Choice!");
        }

        sc.close();
    }
}