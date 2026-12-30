
public class Bike extends Vehicle implements Chargeable {

    private double hourlyRate = 20;

    public Bike(String vehicleNumber) {
        super(vehicleNumber, "Bike");
    }

    @Override
    public double calculateFee(int hours) {
        return hourlyRate * hours;
    }
}
