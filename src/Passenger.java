public class Passenger {
    private String name;
    private boolean priority;

    public Passenger(String name, boolean priority) {
        this.name = name;
        this.priority = priority;
    }

    public String getName() {
        return name;
    }

    public boolean isPriority() {
        return priority;
    }

    @Override
    public String toString() {
        return priority ? name + "(PRIORITY)" : name;
    }
}