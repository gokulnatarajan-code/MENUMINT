import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        MenuService service = new MenuService();
        int choice = 0;

        do {
            System.out.println("\n=== MenuMint: Food Menu Management ===");
            System.out.println("1. Add Food Item (Create)");
            System.out.println("2. View Menu Items (Read)");
            System.out.println("3. Update Price & Availability (Update)");
            System.out.println("4. Delete Food Item (Delete)");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number between 1 and 5.");
                continue;
            }

            switch (choice) {
                case 1:
                    service.addItem(sc);
                    break;
                case 2:
                    service.viewItems(sc);
                    break;
                case 3:
                    service.updateItem(sc);
                    break;
                case 4:
                    service.deleteItem(sc);
                    break;
                case 5:
                    System.out.println("Exiting MenuMint. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please select 1 to 5.");
            }
        } while (choice != 5);

        sc.close();
    }
}