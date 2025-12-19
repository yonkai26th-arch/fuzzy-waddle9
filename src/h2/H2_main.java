package h2;

public class H2_main {

	public static void main(String[] args) {
        Bus bus = new Bus();
        Passenger anna = new Passenger("Anna", 2, true);
        Passenger ben = new Passenger("Ben", 1, false);

       
        bus.enterBus(anna);
        bus.enterBus(ben);

   
        bus.nextStop();

     
        bus.findPassengersWithoutTickets();


        System.out.println("Passagiere im Bus:");
        for (Passenger p : bus.passengers) {
            System.out.println(p.name);
        }

	}

}
