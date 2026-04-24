public abstract class Animal {
    protected String id;
    protected String name;
    protected double weight;
    protected String breed;
    protected String healthStatus;

    public Animal(String id, String name, double weight, String breed, String healthStatus) {
        this.id = id;
        this.name = name;
        this.weight = weight;
        this.breed = breed;
        this.healthStatus = healthStatus;
    }

    public abstract void eat(String food);
    public abstract void produce();

    @Override
    public String toString() {
        return String.format(
                "%-5s | %-5s | %-10s | %-6.1f | %-10s | %-10s",
                getClass().getSimpleName(), id, name, weight, breed, healthStatus
        );
    }
}