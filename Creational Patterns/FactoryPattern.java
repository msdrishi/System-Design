/**
 * Factory Design Pattern
 * Create objects without specifying exact class.
 */

interface Vehicle {
    void drive();
}

class Car implements Vehicle {
    public void drive() {
        System.out.println("Driving car");
    }
}

class Bike implements Vehicle {
    public void drive() {
        System.out.println("Riding bike");
    }
}

class VehicleFactory {
    public static Vehicle createVehicle(String type) {
        if (type.equals("car"))
            return new Car();
        if (type.equals("bike"))
            return new Bike();
        throw new IllegalArgumentException("Unknown type");
    }
}

public class FactoryPattern {
    public static void main(String[] args) {
        // Usage
        Vehicle car = VehicleFactory.createVehicle("car");
        Vehicle bike = VehicleFactory.createVehicle("bike");

        car.drive();
        bike.drive();
    }
}