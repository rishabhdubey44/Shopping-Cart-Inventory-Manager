import java.util.ArrayList;

public class Cart {
    // Each entry: [productId, productName, price, quantity]
    private ArrayList<int[]> items = new ArrayList<>();
    private ArrayList<String[]> itemDetails = new ArrayList<>();
    private double total = 0;

    // Add item to cart
    public void addItem(Product p, int qty) {
        // Check if product already in cart
        for (int[] item : items) {
            if (item[0] == p.getId()) {
                item[1] += qty;  // just increase quantity
                total += p.getPrice() * qty;
                System.out.println("✓ Updated quantity for: " + p.getName());
                return;
            }
        }
        // New item
        items.add(new int[]{p.getId(), qty});
        itemDetails.add(new String[]{p.getName(), String.valueOf(p.getPrice())});
        total += p.getPrice() * qty;
        System.out.println("✓ Added to cart: " + p.getName() + " x" + qty);
    }

    // Remove item from cart, returns qty removed (for restoring stock)
    public int removeItem(int productId) {
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i)[0] == productId) {
                int qty = items.get(i)[1];
                double price = Double.parseDouble(itemDetails.get(i)[1]);
                total -= price * qty;
                items.remove(i);
                itemDetails.remove(i);
                System.out.println("✓ Item removed from cart.");
                return qty;
            }
        }
        System.out.println("Item not found in cart.");
        return 0;
    }

    // Display cart contents
    public void displayCart() {
        if (items.isEmpty()) {
            System.out.println("Your cart is empty!");
            return;
        }
        System.out.println("\n======= YOUR CART =======");
        for (int i = 0; i < items.size(); i++) {
            String name  = itemDetails.get(i)[0];
            double price = Double.parseDouble(itemDetails.get(i)[1]);
            int qty      = items.get(i)[1];
            System.out.printf("%-20s x%d  @ Rs.%.2f  =  Rs.%.2f%n",
                    name, qty, price, price * qty);
        }
        System.out.println("-------------------------");
        System.out.printf("TOTAL:  Rs.%.2f%n", total);
        System.out.println("=========================");
    }

    // Checkout
    public void checkout() {
        if (items.isEmpty()) {
            System.out.println("Cart is empty! Nothing to checkout.");
            return;
        }
        displayCart();
        System.out.println("\n✓ Order placed successfully!");
        System.out.printf("✓ Amount paid: Rs.%.2f%n", total);
        System.out.println("✓ Thank you for shopping!");
        items.clear();
        itemDetails.clear();
        total = 0;
    }

    public boolean isEmpty() { return items.isEmpty(); }
}