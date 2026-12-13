
import java.util.*;

class Product {
    int id;
    String name;
    int stock;

    Product(int id, String name, int stock) {
        this.id = id;
        this.name = name;
        this.stock = stock;
    }
}

class Order {
    int orderId;
    int productId;
    int quantity;
    String status;

    Order(int orderId, int productId, int quantity) {
        this.orderId = orderId;
        this.productId = productId;
        this.quantity = quantity;
        this.status = "PENDING";
    }
}

public class Main {

    static HashMap<Integer, Product> inventory = new HashMap<>();
    static Queue<Order> orderQueue = new ArrayDeque<>();
    static ArrayList<Order> orderHistory = new ArrayList<>();

    static int nextOrderId = 1001;

    static void initializeInventory() {
        inventory.put(101, new Product(101, "Laptop", 5));
        inventory.put(102, new Product(102, "Mouse", 10));
        inventory.put(103, new Product(103, "Keyboard", 7));
    }

    static void displayInventory() {
        System.out.println("\n===== WAREHOUSE INVENTORY =====");

        for (Product product : inventory.values()) {
            System.out.println(
                product.id + " | " +
                product.name + " | Stock: " +
                product.stock
            );
        }
    }

    static void placeOrder(int productId, int quantity) {

        Product product = inventory.get(productId);

        if (product == null) {
            System.out.println("Product not found.");
            return;
        }

        if (quantity <= 0) {
            System.out.println("Quantity must be positive.");
            return;
        }

        Order order = new Order(
            nextOrderId++, productId, quantity
        );

        orderQueue.offer(order);
        orderHistory.add(order);

        System.out.println("Order placed successfully!");
        System.out.println("Order ID: " + order.orderId);
    }

    static void processNextOrder() {

        Order order = orderQueue.poll();

        if (order == null) {
            System.out.println("No pending orders.");
            return;
        }

        Product product = inventory.get(order.productId);

        if (product.stock >= order.quantity) {

            product.stock -= order.quantity;
            order.status = "FULFILLED";

            System.out.println("Order fulfilled successfully!");
            System.out.println("Order ID: " + order.orderId);
            System.out.println("Product: " + product.name);
            System.out.println("Quantity: " + order.quantity);
            System.out.println("Remaining Stock: " + product.stock);

        } else {

            order.status = "REJECTED";

            System.out.println("Order rejected due to insufficient stock.");
            System.out.println("Order ID: " + order.orderId);
            System.out.println("Available Stock: " + product.stock);
        }
    }

    static void displayOrderHistory() {

        if (orderHistory.isEmpty()) {
            System.out.println("No orders found.");
            return;
        }

        System.out.println("\n===== ORDER HISTORY =====");

        for (Order order : orderHistory) {

            Product product = inventory.get(order.productId);

            System.out.println(
                "Order ID: " + order.orderId +
                " | Product: " + product.name +
                " | Quantity: " + order.quantity +
                " | Status: " + order.status
            );
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        initializeInventory();

        int choice = 0;

        do {
            System.out.println("\n===== WAREHOUSE MANAGEMENT =====");
            System.out.println("1. View Inventory");
            System.out.println("2. Place Order");
            System.out.println("3. Process Next Order");
            System.out.println("4. View Order History");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");

            if (!sc.hasNextInt()) {
                System.out.println("Enter a valid menu number.");
                sc.nextLine();
                continue;
            }

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    displayInventory();
                    break;

                case 2:
                    System.out.print("Enter Product ID: ");

                    if (!sc.hasNextInt()) {
                        System.out.println("Invalid product ID.");
                        sc.nextLine();
                        break;
                    }

                    int productId = sc.nextInt();

                    System.out.print("Enter Quantity: ");

                    if (!sc.hasNextInt()) {
                        System.out.println("Invalid quantity.");
                        sc.nextLine();
                        break;
                    }

                    int quantity = sc.nextInt();

                    placeOrder(productId, quantity);
                    break;

                case 3:
                    processNextOrder();
                    break;

                case 4:
                    displayOrderHistory();
                    break;

                case 5:
                    System.out.println("Exiting Warehouse System...");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 5);

        sc.close();
    }
}
