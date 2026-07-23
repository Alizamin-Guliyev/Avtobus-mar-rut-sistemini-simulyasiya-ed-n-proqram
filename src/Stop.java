import java.util.PriorityQueue;

public class Stop {

    private String name;

    private PriorityQueue<Passenger> passengers = new PriorityQueue<>(
                    (p1, p2) ->
                            Boolean.compare(
                                    p2.isPriority(),
                                    p1.isPriority()
                            ));

    public Stop(String name) {
        this.name = name;
    }

    public void addPassenger(Passenger passenger) {

        if (passengers.size() >= 10) {
            System.out.println("Stop is full!");
            return;
        }

        passengers.offer(passenger);
    }

    public PriorityQueue<Passenger> getPassengers() {
        return passengers;
    }

    public String getName() {
        return name;
    }
}