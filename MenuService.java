import java.util.List;
import java.util.Scanner;

public class MenuService {
    private MenuRepository repository = new MenuRepository();
    private List<MenuItem> menuList = repository.load();

    // Create [Haritha]
    public void addItem(Scanner sc) {
        try {
            System.out.print("Enter ID: ");
            int id = Integer.parseInt(sc.nextLine().trim());

            for (MenuItem item : menuList) {
                if (item.getId() == id) {
                    System.out.println("ID already exists!");
                    return;
                }
            }

            System.out.print("Enter Name: ");
            String name = sc.nextLine().trim();

            System.out.print("Enter Category: ");
            String category = sc.nextLine().trim();

            System.out.print("Enter Price: ");
            double price = Double.parseDouble(sc.nextLine().trim());

            if (name.isEmpty() || category.isEmpty() || price <= 0) {
                System.out.println("Fields cannot be empty and price must be > 0!");
                return;
            }

            System.out.print("Available (true/false): ");
            String avail = sc.nextLine().trim().toLowerCase();
            if (!avail.equals("true") && !avail.equals("false")) {
                System.out.println("Enter only true or false!");
                return;
            }
            boolean available = Boolean.parseBoolean(avail);

            menuList.add(new MenuItem(id, name, category, price, available));
            repository.save(menuList);
            System.out.println("Item added!");

        } catch (NumberFormatException e) {
            System.out.println("Invalid input! Enter valid numbers for ID and Price.");
        }
    }

    // Read/view [Bhavana]
    public void viewItems(Scanner sc) {
        if (menuList.isEmpty()) {
            System.out.println("Menu is empty!");
            return;
        }

        System.out.print("Enter category (or press Enter to view all): ");
        String cat = sc.nextLine().trim();
        boolean found = false;

        for (MenuItem item : menuList) {
            if (cat.isEmpty() || item.getCategory().equalsIgnoreCase(cat)) {
                System.out.println(item);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No items found in category: " + cat);
        }
    }

    // Update [Gokul]
    public void updateItem(Scanner sc) {
        try {
            System.out.print("Enter the ID of the item to update: ");
            int id = Integer.parseInt(sc.nextLine().trim());

            MenuItem itemToUpdate = null;
            for (MenuItem item : menuList) {
                if (item.getId() == id) {
                    itemToUpdate = item;
                    break;
                }
            }

            if (itemToUpdate == null) {
                System.out.println("Item not found!");
                return;
            }

            System.out.println("Current item: " + itemToUpdate);

            System.out.print("Enter new price: ");
            double newPrice = Double.parseDouble(sc.nextLine().trim());
            if (!Double.isFinite(newPrice) || newPrice <= 0) {
                System.out.println("Price must be a valid number greater than 0!");
                return;
            }

            System.out.print("Available (true/false): ");
            String avail = sc.nextLine().trim().toLowerCase();
            if (!avail.equals("true") && !avail.equals("false")) {
                System.out.println("Enter only true or false!");
                return;
            }
            boolean newAvailability = Boolean.parseBoolean(avail);

            itemToUpdate.setPrice(newPrice);
            itemToUpdate.setAvailable(newAvailability);
            repository.save(menuList);

            System.out.println("Item updated successfully!");

        } catch (NumberFormatException e) {
            System.out.println("Invalid input! Enter a valid number for ID and Price.");
        }
    }

    // Delete [Rohit]
    public void deleteItem(Scanner sc) {
        try {
            System.out.print("Enter Food Item ID to Delete: ");
            int id = Integer.parseInt(sc.nextLine().trim());

            boolean found = false;

            for (int i = 0; i < menuList.size(); i++) {
                if (menuList.get(i).getId() == id) {

                    System.out.println("Food Item Found!");
                    System.out.println("Name: " + menuList.get(i).getName());

                    menuList.remove(i);
                    repository.save(menuList);

                    System.out.println("Food Item Deleted Successfully!");

                    found = true;
                    break;
                }
            }

            if (!found) {
                System.out.println("Food Item ID Not Found!");
            }

        } catch (NumberFormatException e) {
            System.out.println("Invalid ID! Enter numbers only.");
        }
    }
}