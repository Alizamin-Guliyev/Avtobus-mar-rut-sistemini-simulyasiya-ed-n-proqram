import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Bus {

    private static final int CAPACITY = 5;

    private List<Passenger> passengers = new ArrayList<>();

    private Random random = new Random();

    public void passengersLeave() {

        if (passengers.isEmpty()) {
            return;
        }

        int leaveCount = random.nextInt(2) + 1;

        leaveCount = Math.min(leaveCount, passengers.size());

        for (int i = 0; i < leaveCount; i++) {

            int index = random.nextInt(passengers.size());

            Passenger removed = passengers.remove(index);

            System.out.println(
                    removed + " left the bus."
            );
        }
    }

    public void boardPassengers(Stop stop) {

        while (passengers.size() < CAPACITY && !stop.getPassengers().isEmpty()) {

            Passenger passenger = stop.getPassengers().poll();

            passengers.add(passenger);

            System.out.println(
                    passenger + " boarded the bus."
            );
        }
    }

    public List<Passenger> getPassengers() {
        return passengers;
    }
}
