interface ParkingCharge {
    double calculateCharge();
    void displayParkingDetails();
}

class VehicleParking {
    String vehicleNumber;
    String vehicleType;
    int parkingHours;

    VehicleParking(String vehicleNumber, String vehicleType, int parkingHours) {
        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
        this.parkingHours = parkingHours;
    }
}

class TwoWheeler extends VehicleParking implements ParkingCharge {
    TwoWheeler(String vehicleNumber, int parkingHours) {
        super(vehicleNumber, "Two Wheeler", parkingHours);
    }

    @Override
    public double calculateCharge() {
        if (parkingHours<=0) {
            return 0;
        }
        if (parkingHours<=2) {
            return parkingHours*20;
        }
        return (2*20) + ((parkingHours-2)*10);
    }

    @Override
    public void displayParkingDetails() {
        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println("Parking Hours: " + parkingHours);
        System.out.println("Total Charge: Rs. " + calculateCharge());
    }
}

class FourWheeler extends VehicleParking implements ParkingCharge {
    FourWheeler(String vehicleNumber, int parkingHours) {
        super(vehicleNumber, "Four Wheeler", parkingHours);
    }

    @Override
    public double calculateCharge() {
        if (parkingHours<=0) {
            return 0;
        }
        if (parkingHours<=2) {
            return parkingHours*50;
        }
        return (2*50)+((parkingHours-2)*30);
    }

    @Override
    public void displayParkingDetails() {
        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println("Parking Hours: " + parkingHours);
        System.out.println("Total Charge: Rs. " + calculateCharge());
    }
}

public class ParkingPolymorphismDemo {
    public static void main(String[] args) {
        ParkingCharge pc;

        System.out.println("Two Wheeler Parking:");
        pc = new TwoWheeler("KA01AB1234", 4);
        pc.displayParkingDetails();

        System.out.println("\nFour Wheeler Parking:");
        pc = new FourWheeler("KA05CD5678", 5);
        pc.displayParkingDetails();
    }
}
