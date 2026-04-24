public class Employee {
    private String employeeId;
    private String name;
    private String position;
    private double salary;
    private String hireDate;

    public Employee(String employeeId, String name, String position, double salary, String hireDate) {
        this.employeeId = employeeId;
        this.name = name;
        this.position = position;
        this.salary = salary;
        this.hireDate = hireDate;
    }

    public void performTask(String task) {
        System.out.println("Employee " + name + " is performing: " + task);
    }

    @Override
    public String toString() {
        return String.format(
                "%-5s | %-15s | %-12s | %-6.1f | %-10s",
                employeeId, name, position, salary, hireDate
        );
    }
}