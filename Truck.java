
public class Truck extends Vehicle implements Chargeable {

    private double hourlyRate = 100;

    public Truck(String vehicleNumber) {
        super(vehicleNumber, "Truck");
    }

    @Override
    public double calculateFee(int hours) {
        return hourlyRate * hours;
    }
}

