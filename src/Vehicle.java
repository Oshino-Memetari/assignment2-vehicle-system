public abstract class Vehicle {
    protected String brand;
    protected int year;
    private Driver driver; // каждому транспорту можно назначить водителя

    public Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }

    public abstract void startEngine();

    public abstract void stopEngine();

    public void displayInfo() {
        System.out.println("Brand: " + brand + ", Year: " + year);
    }

    public Driver getDriver() {
        return driver;
    }

    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    public void displayDriver() {
        if (driver == null) {
            System.out.println("No driver assigned");
        } else {
            driver.displayDriverInfo();
        }
    }
}