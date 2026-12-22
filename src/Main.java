public class Main {
    public static void main(String[] args) {
        Car car = new Car("Toyota", 2020, 4, "Petrol");
        Motorcycle motorcycle = new Motorcycle("Yamaha", 2019, false);
        Truck truck = new Truck("Volvo", 2018, 20.5, 3);

        Driver driver1 = new Driver("Aibek Nurlan", "KZ-1001");
        Driver driver2 = new Driver("Dana Sarsen", "KZ-1002");

        // driver1 ведёт две машины (aggregation)
        car.setDriver(driver1);
        truck.setDriver(driver1);
        motorcycle.setDriver(driver2);

        Vehicle[] vehicles = {car, motorcycle, truck};

        for (Vehicle v : vehicles) {
            v.startEngine();
            v.displayInfo();
            v.displayDriver();
            v.stopEngine();
            System.out.println("-----");
        }
    }
}