
public class Car extends Vehicle implements Chargeable {

    private double hourlyRate = 50;

    public Car(String vehicleNumber) {
        super(vehicleNumber, "Car");
    }

    @Override
    public double calculateFee(int hours) {
        return hourlyRate * hours;
    }
}

