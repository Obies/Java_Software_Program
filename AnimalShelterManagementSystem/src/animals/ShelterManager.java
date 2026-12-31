package animals;
import java.io.*;
import java.util.Scanner;

public class ShelterManager {
	//Global variables used throughout the ShelterManager class
    private static final int MAX_ANIMALS = 30;
    private Animal[] animals;
    private int count;
    private static final String FILE_NAME = "animals.txt";

    public ShelterManager() {
        animals = new Animal[MAX_ANIMALS];
        count = 0;
    }

    // 1. Read Existing Animals from animals.txt
    public void readFromFile() {
    	//Uses the File class to create and the readFromFile() method uses
    	//a try, else-if, while,catch conditional statements in case an unexpected
    	//input is received or there is an unexpected error
        File file = new File(FILE_NAME);
        try {
            if (!file.exists()) {
                if (file.createNewFile()) {
                    System.out.println("animals.txt does not exist. A new file will be created.");
                }
                return;
            }

            try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                count = 0;
                String id, name, status, type;
                int age;

                while ((id = reader.readLine()) != null) {
                    name = reader.readLine();
                    String ageStr = reader.readLine();
                    status = reader.readLine();
                    type = reader.readLine();

                    if (name == null || ageStr == null || status == null || type == null) {
                        break; // Incomplete record check
                    }

                    age = Integer.parseInt(ageStr.trim());

                    if (count < MAX_ANIMALS) {
                        if (type.equalsIgnoreCase("Dog")) {
                            animals[count++] = new Dog(id, name, age, status);
                        } else if (type.equalsIgnoreCase("Cat")) {
                            animals[count++] = new Cat(id, name, age, status);
                        }
                    }
                }
                System.out.println("Successfully loaded " + count + " animals from " + FILE_NAME);
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    // 2. Display All Animals
    public void displayAllAnimals() {
        if (count == 0) {
            System.out.println("No animals currently in the shelter.");
            return;
        }
        System.out.println("\n--- All Animals in Shelter ---");
        for (int i = 0; i < count; i++) {
            System.out.println((i + 1) + ". " + animals[i]);
        }
    }

    // 3. Search for an Animal by ID
    public Animal searchAnimalById(String id) {
        for (int i = 0; i < count; i++) {
            if (animals[i].getId().equalsIgnoreCase(id.trim())) {
                return animals[i];
            }
        }
        return null;
    }

    // 4. Add a New Animal
    public void addAnimal(Scanner scanner) {
        if (count >= MAX_ANIMALS) {
            System.out.println("Error: The shelter is full! Maximum capacity is 30 animals.");
            return;
        }

        System.out.print("Enter Animal ID (e.g., A004): ");
        String id = scanner.nextLine().trim();

        if (searchAnimalById(id) != null) {
            System.out.println("Error: An animal with ID '" + id + "' already exists.");
            return;
        }

        System.out.print("Enter Name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Enter Age: ");
        String ageInput = scanner.nextLine().trim();
        int age;
        try {
            age = Integer.parseInt(ageInput);
            if (age < 0) {
                System.out.println("Error: Age cannot be negative.");
                return;
            }
        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid age entered. Age must be a number.");
            return;
        }

        System.out.print("Enter Type (Dog/Cat): ");
        String type = scanner.nextLine().trim();

        Animal newAnimal;
        if (type.equalsIgnoreCase("Dog")) {
            newAnimal = new Dog(id, name, age, "Available");
        } else if (type.equalsIgnoreCase("Cat")) {
            newAnimal = new Cat(id, name, age, "Available");
        } else {
            System.out.println("Error: Invalid animal type. Must be 'Dog' or 'Cat'.");
            return;
        }

        animals[count++] = newAnimal;
        System.out.println("Success: " + name + " the " + type + " has been added to the shelter.");
    }

    // 5. Adopt an Animal
    public void adoptAnimal(Scanner scanner) {
        System.out.print("Enter Animal ID to adopt: ");
        String id = scanner.nextLine().trim();

        Animal animal = searchAnimalById(id);
        if (animal == null) {
            System.out.println("Error: Animal with ID '" + id + "' does not exist.");
            return;
        }

        if (animal.getStatus().equalsIgnoreCase("Adopted")) {
            System.out.println("Error: This animal has already been adopted.");
            return;
        }

        animal.setStatus("Adopted");
        System.out.println("Success! " + animal.getName() + " has been successfully adopted.");
    }

    // 6. Display Available Animals
    public void displayAvailableAnimals() {
        boolean found = false;
        System.out.println("\n--- Animals Available for Adoption ---");
        for (int i = 0; i < count; i++) {
            if (animals[i].getStatus().equalsIgnoreCase("Available")) {
                System.out.println(animals[i]);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No animals currently available for adoption.");
        }
    }

    // 7. Save Animal Information to file
    public void saveToFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (int i = 0; i < count; i++) {
                writer.println(animals[i].getId());
                writer.println(animals[i].getName());
                writer.println(animals[i].getAge());
                writer.println(animals[i].getStatus());
                writer.println(animals[i].getType());
            }
            System.out.println("Success: All animal information has been saved to " + FILE_NAME);
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }
}
