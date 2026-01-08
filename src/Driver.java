public class Driver {

    private int driverId;
    private String name;
    private String licenseNumber;
    private boolean validLicense;

    public Driver(int driverId, String name, String licenseNumber, boolean validLicense) {
        this.driverId = driverId;
        this.name = name;
        this.licenseNumber = licenseNumber;
        this.validLicense = validLicense;
    }

    public int getDriverId() {
        return driverId;
    }

    public String getName() {
        return name;
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }

    public boolean hasValidLicense() {
        return validLicense;
    }
}

