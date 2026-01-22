import java.util.ArrayList;
import java.util.Scanner;

public class MenuManager implements Menu {
    private ArrayList<Pet> pets;
    private ArrayList<Owner> owners;
    private Scanner scanner;

    // Конструктор
    public MenuManager() {
        this.pets = new ArrayList<>();
        this.owners = new ArrayList<>();
        this.scanner = new Scanner(System.in);
    }

    // Мәзірді көрсету әдісі
    @Override
    public void displayMenu() {
        System.out.println("\n=== VET CLINIC SYSTEM ===");
        System.out.println("1. Add Pet");
        System.out.println("2. View All Pets");
        System.out.println("3. Add Owner");
        System.out.println("4. View All Owners");
        System.out.println("0. Exit");
        System.out.print("Enter choice: ");
    }

    // Мәзірді іске қосу әдісі
    @Override
    public void run() {
        while (true) {
            displayMenu();
            int choice = scanner.nextInt();
            scanner.nextLine();  // жаңа жолды сіңіру
            switch (choice) {
                case 1:
                    addPet();
                    break;
                case 2:
                    viewAllPets();
                    break;
                case 3:
                    addOwner();
                    break;
                case 4:
                    viewAllOwners();
                    break;
                case 0:
                    System.out.println("Exiting the system...");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    // Ит қосу әдісі
    private void addPet() {
        System.out.print("Enter Pet ID: ");
        int petId = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter Pet Name: ");
        String petName = scanner.nextLine();
        System.out.print("Enter Pet Species: ");
        String petSpecies = scanner.nextLine();
        pets.add(new Pet(petId, petName, petSpecies));
        System.out.println("Pet added successfully!");
    }

    // Барлық иттерді көрсету әдісі
    private void viewAllPets() {
        System.out.println("\n--- All Pets ---");
        for (Pet pet : pets) {
            System.out.println(pet);
        }
    }

    // Иесі қосу әдісі
    private void addOwner() {
        System.out.print("Enter Owner ID: ");
        int ownerId = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter Owner Name: ");
        String ownerName = scanner.nextLine();
        System.out.print("Enter Owner Phone: ");
        String ownerPhone = scanner.nextLine();
        owners.add(new Owner(ownerId, ownerName, ownerPhone, 0));
        System.out.println("Owner added successfully!");
    }

    // Барлық иелерді көрсету әдісі
    private void viewAllOwners() {
        System.out.println("\n--- All Owners ---");
        for (Owner owner : owners) {
            System.out.println(owner);
        }
    }
}

