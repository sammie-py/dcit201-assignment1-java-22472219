// Samuel Opoku Acheampong | 22472219 | Question 2

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Vehicle("GR-1234-24", 15, 5),
            new Trotro("GT-2041-23", 15, 3, "Madina - Legon - Circle"),
            new Taxi("GW-3125-22", 10, true),
            new Taxi("GW-3126-22", 10, false),
            new IntercityBus("AS-4412-24", 45, 20, "Adinkra Express"),
            new VipBus("AS-5160-24", 30, 20, "Adinkra Express", true)
        };
        for (Vehicle vehicle : vehicles) {
            System.out.printf("%s | 20 km: GHS %.2f%n",
                    vehicle.getDetails(), vehicle.calculateFare(20));
        }
    }
}
