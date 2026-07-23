//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {

        Stop stop1 = new Stop("Stop 1");
        Stop stop2 = new Stop("Stop 2");
        Stop stop3 = new Stop("Stop 3");

        stop1.addPassenger(new Passenger("Aysel", true));
        stop1.addPassenger(new Passenger("Rauf", false));
        stop1.addPassenger(new Passenger("Ali", false));

        stop2.addPassenger(new Passenger("Nigar", true));
        stop2.addPassenger(new Passenger("Samir", true));
        stop2.addPassenger(new Passenger("Murad", false));

        stop3.addPassenger(new Passenger("Sevinc", true));
        stop3.addPassenger(new Passenger("Leyla", false));
        stop3.addPassenger(new Passenger("Tural", false));

        Bus bus = new Bus();

        Stop[] stops = {
                stop1,
                stop2,
                stop3
        };

        for (Stop stop : stops) {
            System.out.println();
            System.out.println(stop.getName() + " reached.");

            bus.passengersLeave();

            bus.boardPassengers(stop);

            System.out.println(
                    "Bus now: " + bus.getPassengers()
            );

            System.out.println(
                    stop.getName() + " remaining: " + stop.getPassengers()
            );
        }

        System.out.println();
        System.out.println("Simulation finished.");

        System.out.println(
                "Final passengers in bus: " + bus.getPassengers()
        );
    }
}