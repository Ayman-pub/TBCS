// java
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class DeliveryManager {

    private List<Driver> drivers = new ArrayList<>();
    private Set<Integer> busyDriverIds = new HashSet<>();

    public void addDriver(Driver driver) {
        drivers.add(driver);
    }


    public Driver assignDelivery(Order order) {
        Driver assignedDriver = null;

        for (Driver d : drivers) {
            if (d.hasValidLicense() && !busyDriverIds.contains(d.getDriverId())) {
                assignedDriver = d;
                busyDriverIds.add(d.getDriverId());
                break;
            }
        }

        if (assignedDriver == null) {
            System.out.println("No available driver with valid license for Order " + order.getOrderNumber());
            return null;
        }

        if (order.isPriority()) {
            System.out.println("Priority order assigned to driver " + assignedDriver.getName() + " immediately.");
        } else {
            System.out.println("Normal order assigned to driver " + assignedDriver.getName() + " based on availability.");
        }

        order.setStatus("Out for Delivery");
        return assignedDriver;
    }

    public void driverCheckout(Order order, Driver driver) {
        if (driver == null) {
            System.out.println("No driver to checkout for Order " + order.getOrderNumber());
            return;
        }

        if (!driver.hasValidLicense()) {
            System.out.println("Driver " + driver.getName() + " has invalid license. Cannot checkout order.");
            busyDriverIds.remove(driver.getDriverId());
            return;
        }

        System.out.println("Driver " + driver.getName() + " checked out Order " + order.getOrderNumber());
        order.setStatus("Delivered");
        // mark driver as available again
        busyDriverIds.remove(driver.getDriverId());
    }
}
