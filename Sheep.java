public class Sheep extends Animal {
    private double woolProduction;

    public Sheep(String id, String name, double weight, String breed, String healthStatus, double woolProduction) {
        super(id, name, weight, breed, healthStatus);
        this.woolProduction = woolProduction;
    }

    @Override
    public void eat(String food) {
        System.out.println("Sheep " + name + " is eating " + food);
    }

    @Override
    public void produce() {
        System.out.println("Sheep " + name + " produces " + woolProduction + " kg wool per year");
    }

    @Override
    public String toString() {
        return String.format(
                "%-5s | %-5s | %-10s | %-6.1f | %-10s | %-10s | Wool: %.1f",
                "Sheep", id, name, weight, breed, healthStatus, woolProduction
        );
    }
}