public class KitchenManager {

    public void prepareOrder(Order order) {

        if (order.getTotalAmount() > 1000) {
            order.setPriority(true);
            order.setEstimatedTime(20);
        } else {
            order.setPriority(false);
            order.setEstimatedTime(35);
        }

        order.setStatus("Prepared");

        System.out.println("Order Number : " + order.getOrderNumber());
        System.out.println("Order Type   : " + (order.isPriority() ? "Priority" : "Normal"));
        System.out.println("Estimated Time: " + order.getEstimatedTime() + " minutes");
    }
}
