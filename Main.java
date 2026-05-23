import java.util.Scanner;

public class Main {
    static Inventory inventory = new Inventory();
    static Cart cart = new Cart();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        // Pre-load some products so it's not empty on start
        inventory.addProduct("Rice (5kg)",       250.00, 50);
        inventory.addProduct("Cooking Oil (1L)",  180.00, 30);
        inventory.addProduct("Sugar (1kg)",        45.00, 100);
        inventory.addProduct("Washing Powder",     120.00, 40);
        inventory.addProduct("Biscuits Pack",       30.00, 200);

        System.out.println("╔══════════════════════════════╗");
        System.out.println("║   WALMART STORE SIMULATOR    ║");
        System.out.println("╚══════════════════════════════╝");

        boolean running = true;
        while (running) {
            printMenu();
            int choice = getInt("Enter choice: ");
            switch (choice) {
                case 1 -> inventory.displayAll();
                case 2 -> addProductToInventory();
                case 3 -> searchProduct();
                case 4 -> addToCart();
                case 5 -> removeFromCart();
                case 6 -> cart.displayCart();
                case 7 -> cart.checkout();
                case 8 -> { System.out.println("Goodbye!"); running = false; }
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
        sc.close();
    }

    static void printMenu() {
        System.out.println("\n-------- MENU --------");
        System.out.println("1. View Inventory");
        System.out.println("2. Add Product to Inventory");
        System.out.println("3. Search Product");
        System.out.println("4. Add Item to Cart");
        System.out.println("5. Remove Item from Cart");
        System.out.println("6. View Cart");
        System.out.println("7. Checkout");
        System.out.println("8. Exit");
        System.out.println("----------------------");
    }

    static void addProductToInventory() {
        System.out.print("Product name: ");
        String name = sc.nextLine();
        double price = getDouble("Price (Rs.): ");
        int qty = getInt("Quantity: ");
        inventory.addProduct(name, price, qty);
    }

    static void searchProduct() {
        System.out.print("Enter product name to search: ");
        String keyword = sc.nextLine();
        inventory.search(keyword);
    }

    static void addToCart() {
        inventory.displayAll();
        int id = getInt("Enter Product ID to add: ");
        int qty = getInt("Enter quantity: ");
        if (inventory.isAvailable(id, qty)) {
            Product p = inventory.getProduct(id);
            inventory.reduceStock(id, qty);
            cart.addItem(p, qty);
        } else {
            System.out.println("✗ Product unavailable or insufficient stock.");
        }
    }

    static void removeFromCart() {
        cart.displayCart();
        if (!cart.isEmpty()) {
            int id = getInt("Enter Product ID to remove: ");
            int qty = cart.removeItem(id);
            if (qty > 0) inventory.restoreStock(id, qty);
        }
    }

    // Helper: safe integer input
    static int getInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int val = Integer.parseInt(sc.nextLine().trim());
                return val;
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    // Helper: safe double input
    static double getDouble(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                double val = Double.parseDouble(sc.nextLine().trim());
                return val;
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}