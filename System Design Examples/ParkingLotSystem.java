
/**
 * Parking Lot System Design
 */

import java.util.*;

enum VehicleType {
    CAR, BIKE, TRUCK
}

enum SpotType {
    COMPACT, LARGE, MOTORCYCLE
}

class Vehicle {
    private String licensePlate;
    private VehicleType type;

    public Vehicle(String plate, VehicleType type) {
        this.licensePlate = plate;
        this.type = type;
    }

    public VehicleType getType() {
        return type;
    }
}

class ParkingSpot {
    private int spotNumber;
    private SpotType type;
    private Vehicle vehicle;

    public ParkingSpot(int number, SpotType type) {
        this.spotNumber = number;
        this.type = type;
    }

    public boolean isAvailable() {
        return vehicle == null;
    }

    public boolean canFit(Vehicle v) {
        if (type == SpotType.MOTORCYCLE)
            return v.getType() == VehicleType.BIKE;
        if (type == SpotType.COMPACT)
            return v.getType() != VehicleType.TRUCK;
        return true; // LARGE can fit all
    }

    public void park(Vehicle v) {
        if (canFit(v) && isAvailable()) {
            vehicle = v;
        }
    }

    public void remove() {
        vehicle = null;
    }
}

class Level {
    private List<ParkingSpot> spots;

    public Level(int numSpots) {
        spots = new ArrayList<>();
        // Create spots
        for (int i = 0; i < numSpots / 3; i++) {
            spots.add(new ParkingSpot(i, SpotType.MOTORCYCLE));
        }
        for (int i = numSpots / 3; i < 2 * numSpots / 3; i++) {
            spots.add(new ParkingSpot(i, SpotType.COMPACT));
        }
        for (int i = 2 * numSpots / 3; i < numSpots; i++) {
            spots.add(new ParkingSpot(i, SpotType.LARGE));
        }
    }

    public ParkingSpot findSpot(Vehicle v) {
        for (ParkingSpot spot : spots) {
            if (spot.canFit(v) && spot.isAvailable()) {
                return spot;
            }
        }
        return null;
    }
}

class ParkingLot {
    private List<Level> levels;
    private static ParkingLot instance;

    private ParkingLot() {
        levels = new ArrayList<>();
    }

    public static ParkingLot getInstance() {
        if (instance == null) {
            instance = new ParkingLot();
        }
        return instance;
    }

    public void addLevel(Level level) {
        levels.add(level);
    }

    public boolean parkVehicle(Vehicle vehicle) {
        for (Level level : levels) {
            ParkingSpot spot = level.findSpot(vehicle);
            if (spot != null) {
                spot.park(vehicle);
                return true;
            }
        }
        return false;
    }
}

public class ParkingLotSystem {
    public static void main(String[] args) {
        // Usage
        ParkingLot lot = ParkingLot.getInstance();
        lot.addLevel(new Level(100));

        Vehicle car = new Vehicle("ABC123", VehicleType.CAR);
        boolean parked = lot.parkVehicle(car);

        System.out.println("Car parked: " + parked);
    }
}