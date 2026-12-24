
public class VehicleTest {

    public static void main(String[] args) {

        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 5.00, "Madina - Legon"),
            new Taxi("GR-5678-24", 10.00, true),
            new IntercityBus("GR-9012-24", 50, 20.00, "STC"),
            new VipBus("GR-3456-24", 30, 40.00, "VIP Jeoun", true)
        };

        for (Vehicle vehicle : vehicles) {

            System.out.println(vehicle.getDetails());

            System.out.println("Fare for 20 km: GH₵" +
                    vehicle.calculateFare(20));

            System.out.println("--------------------------------");
        }
    }
}
