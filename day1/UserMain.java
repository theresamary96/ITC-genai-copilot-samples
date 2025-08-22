import java.util.Scanner;

public class UserMain {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        UserRegistration userRegistration = new UserRegistration(); // Instantiate UserRegistration here

        System.out.println("Select an option:");
        System.out.println("1. New User Registration");
        System.out.println("2. Existing User Details");
        System.out.println("3. Exit");
        int option = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        switch (option) {
            case 1:
                // New User Registration
                System.out.println("Enter User ID:");
                String userId = scanner.nextLine();
                System.out.println("Enter Name:");
                String name = scanner.nextLine();
                System.out.println("Enter Email ID:");
                String emailId = scanner.nextLine();
                System.out.println("Enter Phone Number:");
                String phone = scanner.nextLine();

                try {
                    userRegistration.registerUser(userId, name, emailId, phone);
                    System.out.println("User registered successfully.");
                } catch (IllegalArgumentException e) {
                    System.out.println("Error: " + e.getMessage());
                }
                break;

            case 2:
                // Existing User Details
                User existingUser = userRegistration.getUser();
                if (existingUser != null) {
                    System.out.println("User ID: " + existingUser.getUserId());
                    System.out.println("Name: " + existingUser.getName());
                    System.out.println("Email ID: " + existingUser.getEmailId());
                    System.out.println("Phone Number: " + existingUser.getPhone());
                } else {
                    System.out.println("No user registered.");
                }
                break;

            case 3:
                // Exit
                System.out.println("Exiting...");
                break;

            default:
                System.out.println("Invalid option.");
                break;
        }

        scanner.close(); // Close the scanner to release resources
    }
}
