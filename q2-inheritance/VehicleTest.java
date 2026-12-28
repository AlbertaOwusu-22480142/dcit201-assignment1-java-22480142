
    // Name: Alberta Abena Dentaa Owusu
// Student ID: 22480142
// Question: 2 - Inheritance

public class VehicleTest {

    public static void main(String[] args) {

        Trotro trotro = new Trotro("GW-4821-26", 14, 5.00, "Circle - Madina");
        Taxi taxi = new Taxi("GR-2156-25", 4.00, true);
        IntercityBus bus = new IntercityBus("GT-7392-24", 50, 35.00, "VIP Jeoun");
        VipBus vipBus = new VipBus("AS-6048-26", 30, 50.00, "STC", true);

        Vehicle[] vehicles = {trotro, taxi, bus, vipBus};

        for (int i = 0; i < vehicles.length; i++) {
            System.out.println(vehicles[i].getDetails());
            System.out.println("Fare for 20 km: GHS " + vehicles[i].calculateFare(20));
            System.out.println();
        }

        System.out.println("Trotro registration: " + trotro.getRegistrationNumber());
        System.out.println("Taxi capacity: " + taxi.getCapacity());
        System.out.println("Bus company: " + bus.getCompany());
    }
}
    

