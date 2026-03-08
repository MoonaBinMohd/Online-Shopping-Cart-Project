import java.util.ArrayList;
import java.util.HashMap;

public class ShoppingCart {

    private ArrayList<CartItem> cartItems;
    private HashMap<Integer, Product> productCatalog;

    public ShoppingCart() {
        cartItems = new ArrayList<>();
        productCatalog = new HashMap<>();

        // Sample Products
        productCatalog.put(1, new Product(1, "Laptop", 60000));
        productCatalog.put(2, new Product(2, "Phone", 20000));
        productCatalog.put(3, new Product(3, "Headphones", 2000));
        productCatalog.put(4, new Product(4, "Keyboard", 1500));
        productCatalog.put(5, new Product(5, "Mouse", 800));
    }

    public void displayProducts() {
        System.out.println("\nAvailable Products:");
        for (Product p : productCatalog.values()) {
            System.out.println(p.getId() + " - " + p.getName() + " - ₹" + p.getPrice());
        }
    }

    public void addToCart(int productId, int quantity) {

        if (!productCatalog.containsKey(productId)) {
            System.out.println("Invalid Product ID");
            return;
        }

        Product product = productCatalog.get(productId);

        for (CartItem item : cartItems) {
            if (item.getProduct().getId() == productId) {
                item.increaseQuantity(quantity);
                System.out.println("Quantity Updated in Cart.");
                return;
            }
        }

        cartItems.add(new CartItem(product, quantity));
        System.out.println("Product Added to Cart.");
    }

    public void viewCart() {

        if (cartItems.isEmpty()) {
            System.out.println("Cart is Empty.");
            return;
        }

        System.out.println("\nYour Cart:");
        for (CartItem item : cartItems) {
            System.out.println(
                    item.getProduct().getName() +
                    " | Qty: " + item.getQuantity() +
                    " | Price: ₹" + item.getProduct().getPrice() +
                    " | Total: ₹" + item.getTotalPrice());
        }
    }

    public void calculateTotal() {

        double total = 0;

        for (CartItem item : cartItems) {
            total += item.getTotalPrice();
        }

        System.out.println("\nTotal Amount: ₹" + total);
    }
}