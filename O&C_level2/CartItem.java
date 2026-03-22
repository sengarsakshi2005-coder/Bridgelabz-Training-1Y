import java.util.ArrayList;
import java.util.Scanner;

class CartItem {
    String itemName;
    double price;
    int quantity;

    CartItem(String itemName, double price, int quantity) {
        this.itemName = itemName;
        this.price = price;
        this.quantity = quantity;
    }

    double getTotalPrice() {
        return price * quantity;
    }
}

class ShoppingCart {
    ArrayList<CartItem> cart = new ArrayList<>();

    
    void addItem(String name, double price, int quantity) {
        CartItem item = new CartItem(name, price, quantity);
        cart.add(item);
        System.out.println(name + " added to cart.");
    }

    // Remove item from cart
    void removeItem(String name) {
        for (CartItem item : cart) {
            if (item.itemName.equalsIgnoreCase(name)) {
                cart.remove(item);
                System.out.println(name + " removed from cart.");
                return;
            }
        }
        System.out.println("Item not found in cart.");
    }

    
    void displayTotalCost() {
        double total = 0;
        for (CartItem item : cart) {
            total += item.getTotalPrice();
        }
        System.out.println("Total Cost: ₹" + total);
    }

    
    void displayCart() {
        System.out.println("\nItems in Cart:");
        for (CartItem item : cart) {
            System.out.println(item.itemName + " - Price: " + item.price +
                    " Quantity: " + item.quantity +
                    " Total: " + item.getTotalPrice());
        }
    }
}

public class ShoppingCartSimulation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ShoppingCart cart = new ShoppingCart();
        int choice;

        do {
            System.out.println("\n1. Add Item");
            System.out.println("2. Remove Item");
            System.out.println("3. Display Cart");
            System.out.println("4. Display Total Cost");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter item name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter price: ");
                    double price = sc.nextDouble();
                    System.out.print("Enter quantity: ");
                    int quantity = sc.nextInt();
                    cart.addItem(name, price, quantity);
                    break;

                case 2:
                    System.out.print("Enter item name to remove: ");
                    String removeName = sc.nextLine();
                    cart.removeItem(removeName);
                    break;

                case 3:
                    cart.displayCart();
                    break;

                case 4:
                    cart.displayTotalCost();
                    break;

                case 5:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 5);

        sc.close();
    }
}