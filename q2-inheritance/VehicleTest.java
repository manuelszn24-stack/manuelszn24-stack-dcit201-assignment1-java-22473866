public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Vehicle("GR-1234-24", 15, 10.00),
            new Trotro("GR-5678-24", 15, 5.00, "Accra - Madina"),
            new Taxi("GR-9012-24", 10.00, true),
            new IntercityBus("GR-3456-24", 50, 20.00, "STC"),
            new VipBus("GR-7890-24", 30, 30.00, "VIP Jeoun", true)
        };
                for (Vehicle vehicle : vehicles) {
            System.out.println(vehicle.getDetails());
            System.out.printf("Fare for 20 km: GHS %.2f%n",
                    vehicle.calculateFare(20));
            System.out.println("--------------------------------");
        }
    }
}