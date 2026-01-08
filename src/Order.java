public class Order {

    private static int nextOrderNumber = 1;

    private int orderNumber;
    private Customer customer;
    private String orderDetails;
    private double totalAmount;
    private boolean priority;
    private String status;
    private int estimatedTime;

    public Order(Customer customer, String orderDetails, double totalAmount) {
        this.orderNumber = nextOrderNumber++;
        this.customer = customer;
        this.orderDetails = orderDetails;
        this.totalAmount = totalAmount;
        this.priority = false;
        this.status = "Placed";
        this.estimatedTime = 0;
    }

    public int getOrderNumber() {
        return orderNumber;
    }

    public Customer getCustomer() {
        return customer;
    }

    public String getOrderDetails() {
        return orderDetails;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public boolean isPriority() {
        return priority;
    }

    public void setPriority(boolean priority) {
        this.priority = priority;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getEstimatedTime() {
        return estimatedTime;
    }

    public void setEstimatedTime(int estimatedTime) {
        this.estimatedTime = estimatedTime;
    }

    public void applyDiscount(double discountPercent) {
        totalAmount = totalAmount - (totalAmount * discountPercent / 100);
    }

    public void displayOrderSummary() {
        System.out.println("Order Number : " + orderNumber);
        System.out.println("Customer     : " + customer.getName());
        System.out.println("Details      : " + orderDetails);
        System.out.println("Total Amount : " + totalAmount);
        System.out.println("Priority     : " + (priority ? "Yes" : "No"));
        System.out.println("Status       : " + status);
    }
}

