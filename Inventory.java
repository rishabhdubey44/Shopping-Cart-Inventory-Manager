import java.util.HashMap;
import java.util.Collection;

public class Inventory {
    // HashMap stores products: key=productId, value=Product object
    private HashMap<Integer, Product> products = new HashMap<>();
    private int nextId = 1;

    // Add a new product to inventory
    public void addProduct(String name, double price, int quantity) {
        Product p = new Product(nextId, name, price, quantity);
        products.put(nextId, p);
        nextId++;
        System.out.println("✓ Product added: " + name);
    }

    // Get a product by ID
    public Product getProduct(int id) {
        return products.get(id);
    }

    // Display all products
    public void displayAll() {
        if (products.isEmpty()) {
            System.out.println("Inventory is empty!");
            return;
        }
        System.out.println("\n===== INVENTORY =====");
        for (Product p : products.values()) {
            System.out.println(p);
        }
        System.out.println("=====================");
    }

    // Search product by name
    public void search(String keyword) {
        System.out.println("\n=== Search Results ===");
        boolean found = false;
        for (Product p : products.values()) {
            if (p.getName().toLowerCase().contains(keyword.toLowerCase())) {
                System.out.println(p);
                found = true;
            }
        }
        if (!found) System.out.println("No products found for: " + keyword);
    }

    // Check if product exists and has enough stock
    public boolean isAvailable(int id, int qty) {
        Product p = products.get(id);
        return p != null && p.getQuantity() >= qty;
    }

    // Reduce stock when item is added to cart
    public void reduceStock(int id, int qty) {
        Product p = products.get(id);
        if (p != null) {
            p.setQuantity(p.getQuantity() - qty);
        }
    }

    // Restore stock when item is removed from cart
    public void restoreStock(int id, int qty) {
        Product p = products.get(id);
        if (p != null) {
            p.setQuantity(p.getQuantity() + qty);
        }
    }
}