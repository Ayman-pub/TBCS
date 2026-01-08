import java.util.ArrayList;
import java.util.List;

public class OrderManager {

    private List<Order> orders = new ArrayList<>();
    private int currentServingOrder = 1;

    public Order placeOrder(Customer customer, String orderDetails, double amount) {
        Order order = new Order(customer, orderDetails, amount);

        double discount = customer.getDiscountPercent();
        if (discount > 0) {
            order.applyDiscount(discount);
        }

        customer.incrementMonthlyOrders();
        orders.add(order);

        return order;
    }

    public void displayCurrentServingOrder() {
        System.out.println("Current Serving Order Number: " + currentServingOrder);
    }

    public void markOrderAsServed(Order order) {
        order.setStatus("Served");
        currentServingOrder++;
    }

    public List<Order> getOrders() {
        return orders;
    }
}

