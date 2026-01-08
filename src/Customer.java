public class Customer {

    private int customerId;
    private String name;
    private boolean registered;
    private int monthlyOrderCount;

    public Customer(int customerId, String name, boolean registered, int monthlyOrderCount) {
        this.customerId = customerId;
        this.name = name;
        this.registered = registered;
        this.monthlyOrderCount = monthlyOrderCount;
    }

    public int getCustomerId() {
        return customerId;
    }

    public String getName() {
        return name;
    }

    public boolean isRegistered() {
        return registered;
    }

    public int getMonthlyOrderCount() {
        return monthlyOrderCount;
    }

    public double getDiscountPercent() {
        if (!registered) {
            return 0;
        }

        if (monthlyOrderCount >= 10) {
            return 15;
        } else if (monthlyOrderCount >= 5) {
            return 10;
        } else if (monthlyOrderCount >= 2) {
            return 5;
        }

        return 0;
    }

    public void incrementMonthlyOrders() {
        monthlyOrderCount++;
    }
}

