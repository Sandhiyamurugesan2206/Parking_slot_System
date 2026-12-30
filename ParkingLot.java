

import java.util.ArrayList;
import java.util.List;

public class ParkingLot {

    private List<ParkingSlot> slots;

    public ParkingLot() {
        slots = new ArrayList<>();
    }

    public void addSlot(ParkingSlot slot) {
        slots.add(slot);
    }

    // Park vehicle
    public void parkVehicle(Vehicle vehicle)
            throws ParkingException {

        if (vehicle == null ||
            vehicle.getVehicleNumber() == null ||
            vehicle.getVehicleNumber().trim().isEmpty()) {

            throw new ParkingException(
                "Invalid vehicle number!"
            );
        }

        // Check duplicate vehicle
        for (ParkingSlot slot : slots) {

            Vehicle parked = slot.getParkedVehicle();

            if (parked != null &&
                parked.getVehicleNumber().equalsIgnoreCase(
                    vehicle.getVehicleNumber().trim())) {

                throw new ParkingException(
                    "Vehicle is already parked!"
                );
            }
        }

        // Find matching free slot
        for (ParkingSlot slot : slots) {

            if (slot.getSlotType().equalsIgnoreCase(
                    vehicle.getVehicleType())
                    && !slot.isOccupied()) {

                slot.parkVehicle(vehicle);

                System.out.println(
                    vehicle.getVehicleType() +
                    " parked in slot " +
                    slot.getSlotNumber()
                );

                return;
            }
        }

        throw new ParkingException(
            "No free slot available for " +
            vehicle.getVehicleType()
        );
    }

    // Remove vehicle
    public void removeVehicle(String vehicleNumber, int hours)
            throws ParkingException {

        if (vehicleNumber == null ||
            vehicleNumber.trim().isEmpty()) {

            throw new ParkingException(
                "Vehicle number cannot be empty!"
            );
        }

        if (hours <= 0) {

            throw new ParkingException(
                "Parking hours must be greater than zero!"
            );
        }

        String searchNumber = vehicleNumber.trim();

        for (ParkingSlot slot : slots) {

            Vehicle vehicle = slot.getParkedVehicle();

            if (vehicle != null &&
                vehicle.getVehicleNumber().trim()
                    .equalsIgnoreCase(searchNumber)) {

                Chargeable chargeable = (Chargeable) vehicle;

                double fee = chargeable.calculateFee(hours);

                System.out.println("\n===== PARKING BILL =====");
                System.out.println(
                    "Vehicle Type: " + vehicle.getVehicleType()
                );
                System.out.println(
                    "Vehicle Number: " + searchNumber
                );
                System.out.println("Parking Hours: " + hours);
                System.out.println("Total Fee: Rs. " + fee);

                slot.releaseSlot();

                System.out.println("Slot released successfully!");

                return;
            }
        }

        throw new ParkingException(
            "Vehicle not found! Please check the vehicle number."
        );
    }
}
