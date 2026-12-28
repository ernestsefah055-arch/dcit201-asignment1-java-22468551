// Name: Ernest Sefah Agyapong | Student ID: 22468551 | Question 1

import java.util.Locale;

public class VehicleTest {
    public static void main(String[] args) {
        double tripKm = 20.0;

        Vehicle[] fleet = {
                new Trotro("GR-1234-24", 15, 3.00, "Circle - Madina"),
                new Taxi("GW-4410-23", 10.00, true),
                new IntercityBus("GT-8821-24", 49, 25.00, "STC"),
                new VipBus("GE-9001-25", 36, 40.00, "OA Travel", true)
        };

        for (Vehicle vehicle : fleet) {
            double fare = vehicle.calculateFare(tripKm);
            System.out.printf(
                    Locale.US,
                    "%s | %.0f km Fare: GHS %.2f%n",
                    vehicle.getDetails(),
                    tripKm,
                    fare
            );
        }
    }
}
