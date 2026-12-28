// Name: Cyr Xornam Awayiga | Student ID: 22453450 | Question 2

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 5.00, "Circle to Madina"),
            new Taxi("GT-2222-20", 8.00, true),
            new IntercityBus("IC-3000-25", 45, 20.00, "Metro Express"),
            new VipBus("VIP-4000-26", 32, 30.00, "Royal Coaches", true)
        };

        for (Vehicle vehicle : vehicles) {
            System.out.printf("%s | Fare: GHS %.2f%n",
                    vehicle.getDetails(), vehicle.calculateFare(20.0));
        }
    }
}
