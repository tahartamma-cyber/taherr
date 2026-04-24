public class Cow extends Animal {
    private double milkProduction;

    public Cow(String id, String name, double weight, String breed, String healthStatus, double milkProduction) {
        super(id, name, weight, breed, healthStatus);
        this.milkProduction = milkProduction;
    }

    @Override
    public void eat(String food) {
        System.out.println("Cow " + name + " is eating " + food);
    }

    @Override
    public void produce() {
        System.out.println("Cow " + name + " produces " + milkProduction + " liters of milk per day");
    }

    @Override
    public String toString() {
        return String.format(
                "%-5s | %-5s | %-10s | %-6.1f | %-10s | %-10s | Milk: %.1f",
                "Cow", id, name, weight, breed, healthStatus, milkProduction
        );
    }
}