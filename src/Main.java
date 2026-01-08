
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);


        OrderManager orderManager = new OrderManager();
        KitchenManager kitchenManager = new KitchenManager();
        DeliveryManager deliveryManager = new DeliveryManager();


        Driver driver1 = new Driver(1, "Rafi", "DL1234", true);
        Driver driver2 = new Driver(2, "Shamim", "DL5678", true);
        deliveryManager.addDriver(driver1);
        deliveryManager.addDriver(driver2);


        List<Order> orders = new ArrayList<>();

        System.out.println("---- WELCOME TO TASTEBUDS CATERING SYSTEM ----");
        System.out.print("Enter number of orders to place: ");
        int numOrders = sc.nextInt();
        sc.nextLine();


        for (int i = 0; i < numOrders; i++) {
            System.out.println("\n--- Placing Order " + (i + 1) + " ---");

            System.out.print("Enter customer name: ");
            String custName = sc.nextLine();

            System.out.print("Is the customer registered? (yes/no): ");
            String reg = sc.nextLine();
            boolean isRegistered = reg.equalsIgnoreCase("yes");

            int monthlyOrders = 0;
            if (isRegistered) {
                System.out.print("Enter how many orders this customer has placed this month: ");
                monthlyOrders = sc.nextInt();
                sc.nextLine();
            }

            Customer customer = new Customer(i + 1, custName, isRegistered, monthlyOrders);

            System.out.print("Enter order details: ");
            String orderDetails = sc.nextLine();

            System.out.print("Enter total amount: ");
            double amount = sc.nextDouble();
            sc.nextLine();

            Order order = orderManager.placeOrder(customer, orderDetails, amount);
            orders.add(order);

            System.out.println("Order placed successfully. Queue Number: " + order.getOrderNumber());
            System.out.println("Discount applied: " + customer.getDiscountPercent() + "%");
        }

        orderManager.displayCurrentServingOrder();


        System.out.println("\n---- KITCHEN PREPARATION ----");
        for (Order order : orders) {
            kitchenManager.prepareOrder(order);
        }


        System.out.println("\n---- DELIVERY ASSIGNMENT & AUTOMATIC CHECKOUT ----");
        for (Order order : orders) {
            Driver assigned = deliveryManager.assignDelivery(order);

            if (assigned != null) {
                deliveryManager.driverCheckout(order, assigned);
            } else {
                System.out.println("Order " + order.getOrderNumber() + " will remain pending delivery.");
            }
        }


        System.out.println("\n---- CUSTOMER FEEDBACK ----");
        for (Order order : orders) {
            System.out.println("\nOrder Number: " + order.getOrderNumber());
            System.out.print("Enter rating (1-5): ");
            int rating = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter comment: ");
            String comment = sc.nextLine();
            Feedback feedback = new Feedback(rating, comment);
            feedback.displayFeedback();
        }

        System.out.println("\n---- ALL ORDERS COMPLETED ----");

        sc.close();
    }
}