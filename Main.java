import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ParkingLot lot = new ParkingLot();

        // Creating parking slots
        lot.addSlot(new ParkingSlot(1, "Bike"));
        lot.addSlot(new ParkingSlot(2, "Bike"));
        lot.addSlot(new ParkingSlot(3, "Car"));
        lot.addSlot(new ParkingSlot(4, "Car"));
        lot.addSlot(new ParkingSlot(5, "Truck"));

        int choice=0;

        System.out.println("================================");
        System.out.println("  MALL PARKING MANAGEMENT SYSTEM");
        System.out.println("================================");

        do {

            System.out.println("\n1. Park Vehicle");
            System.out.println("2. Remove Vehicle");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            if (!sc.hasNextInt()) {
                System.out.println("Invalid input! Enter a number.");
                sc.nextLine();
                continue;
            }

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    try {

                        System.out.println("\nSelect Vehicle Type:");
                        System.out.println("1. Bike");
                        System.out.println("2. Car");
                        System.out.println("3. Truck");

                        System.out.print("Enter vehicle type: ");
                        String type = sc.nextLine().trim();

                        System.out.print("Enter vehicle number: ");
                        String number = sc.nextLine().trim();

                        if (number.isEmpty()) {
                            throw new ParkingException(
                                "Vehicle number cannot be empty!"
                            );
                        }

                        Vehicle vehicle;

                        switch (type.toLowerCase()) {

                            case "1":
                            case "bike":
                                vehicle = new Bike(number);
                                break;

                            case "2":
                            case "car":
                                vehicle = new Car(number);
                                break;

                            case "3":
                            case "truck":
                                vehicle = new Truck(number);
                                break;

                            default:
                                throw new ParkingException(
                                    "Invalid vehicle type!"
                                );
                        }

                        lot.parkVehicle(vehicle);

                    } catch (ParkingException e) {

                        System.out.println("Error: " + e.getMessage());

                    }

                    break;


                case 2:

                    try {

                        System.out.print("\nEnter vehicle number: ");
                        String number = sc.nextLine().trim();

                        System.out.print("Enter parking hours: ");

                        if (!sc.hasNextInt()) {
                            sc.nextLine();
                            throw new ParkingException(
                                "Parking hours must be a valid integer!"
                            );
                        }

                        int hours = sc.nextInt();
                        sc.nextLine();

                        lot.removeVehicle(number, hours);

                    } catch (ParkingException e) {

                        System.out.println("Error: " + e.getMessage());

                    }

                    break;


                case 3:

                    System.out.println(
                        "\nThank you for using Mall Parking System!"
                    );

                    break;


                default:

                    System.out.println("Invalid menu choice!");

            }

        } while (choice != 3);

        sc.close();

    }
}
