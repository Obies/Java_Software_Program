package animals;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
    	//Student number - 74301004
    	//Name and Surname - Obakeng Mothibedi
        Scanner scanner = new Scanner(System.in);
        ShelterManager manager = new ShelterManager();
        
        // Automatically read existing data on start (Requirement 1)
        manager.readFromFile();

        int choice = 0;
        while (choice != 8) {
            System.out.println("\n========================================");
            System.out.println("    ANIMAL SHELTER MANAGEMENT SYSTEM    ");
            System.out.println("========================================");
            System.out.println("1. Read existing animals");
            System.out.println("2. Display all animals");
            System.out.println("3. Search for an animal");
            System.out.println("4. Add a new animal");
            System.out.println("5. Adopt an animal");
            System.out.println("6. Display available animals for adoption");
            System.out.println("7. Save animals");
            System.out.println("8. Exit");
            System.out.print("Enter your choice (1-8): ");

            String input = scanner.nextLine().trim();
            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number between 1 and 8.");
                continue;
            }

            switch (choice) {
                case 1:
                    manager.readFromFile();
                    break;
                case 2:
                    manager.displayAllAnimals();
                    break;
                case 3:
                    System.out.print("Enter Animal ID to search: ");
                    String searchId = scanner.nextLine();
                    Animal found = manager.searchAnimalById(searchId);
                    if (found != null) {
                        System.out.println("Animal Found: " + found);
                    } else {
                        System.out.println("No animal found with ID: " + searchId);
                    }
                    break;
                case 4:
                    manager.addAnimal(scanner);
                    break;
                case 5:
                    manager.adoptAnimal(scanner);
                    break;
                case 6:
                    manager.displayAvailableAnimals();
                    break;
                case 7:
                    manager.saveToFile();
                    break;
                case 8:
                    // Optional auto-save on exit for safety
                    manager.saveToFile();
                    System.out.println("Exiting application. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice! Please select a number between 1 and 8.");
            }
        }
        scanner.close();
    }
}
