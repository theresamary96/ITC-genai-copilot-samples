import java.util.InputMismatchException;
import java.util.Scanner;

public class TouristMain {

    public static void main(String[] args) {
        System.out.println("Welcome to the Tourist Application!");
        Scanner scanner = new Scanner(System.in);
        TouristService touristService = new TouristService();

        // loadTourist method to be called from the TouristService class
        touristService.loadTourists();
        
        boolean running = true;
        while (running) {
            displayMenu();
            try {
                int choice = getUserChoice(scanner);
                running = handleUserChoice(choice, scanner, touristService);
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine(); // Clear invalid input
            } catch (Exception e) {
                System.out.println("An error occurred: " + e.getMessage());
            }
        }
        scanner.close();
    }

    private static void displayMenu() {
        System.out.println("\nPlease choose an option:");
        System.out.println("1. Add Tourist");
        System.out.println("2. View All Tourists");
        System.out.println("3. Search Tourist by Name");
        System.out.println("4. Exit");
    }

    private static int getUserChoice(Scanner scanner) {
        System.out.print("Enter your choice: ");
        return scanner.nextInt();
    }

    private static boolean handleUserChoice(int choice, Scanner scanner, TouristService touristService) {
        scanner.nextLine(); // Consume newline
        switch (choice) {
            case 1:
                addTourist(scanner, touristService);
                break;
            case 2:
                viewAllTourists(touristService);
                break;
            case 3:
                searchTouristByName(scanner, touristService);
                break;
            case 4:
                System.out.println("Exiting the application. Goodbye!");
                return false;
            default:
                System.out.println("Invalid option. Please try again.");
        }
        return true;
    }

    private static void addTourist(Scanner scanner, TouristService touristService) {
        System.out.print("Enter tourist name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Enter tourist description: ");
        String description = scanner.nextLine().trim();
        System.out.print("Enter tourist location: ");
        String location = scanner.nextLine().trim();

        if (name.isEmpty() || description.isEmpty() || location.isEmpty()) {
            System.out.println("All fields are required. Tourist not added.");
            return;
        }

        NewTourist newTourist = new NewTourist(name, description, location);
        touristService.addTourist(newTourist);
        System.out.println("Tourist added successfully!");
    }

    private static void viewAllTourists(TouristService touristService) {
        System.out.println("List of all tourists:");
        touristService.getAllTourists().forEach(System.out::println);
    }

    private static void searchTouristByName(Scanner scanner, TouristService touristService) {
        System.out.print("Enter tourist name to search: ");
        String searchName = scanner.nextLine().trim();

        if (searchName.isEmpty()) {
            System.out.println("Name cannot be empty.");
            return;
        }

        NewTourist foundTourist = touristService.getTouristByName(searchName);
        if (foundTourist != null) {
            System.out.println("Tourist found:");
            System.out.println(foundTourist);
        } else {
            System.out.println("Tourist not found.");
        }
    }
}