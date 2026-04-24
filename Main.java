import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.ENGLISH);

        // ===== Animals =====
        System.out.println("\n--- Animals List ---");
        System.out.println("TYPE  | ID    | NAME       | WEIGHT | BREED     | HEALTH   | EXTRA");

        List<Animal> animals = new ArrayList<>();
        animals.add(new Cow("C001", "Friesian", 500, "Friesian", "Healthy", 25.5));
        animals.add(new Sheep("S001", "Ramha", 70, "Awassi", "Healthy", 4.5));

        for (Animal a : animals) {
            System.out.println(a);
            a.produce();
        }

        // ===== Employees =====
        System.out.println("\n--- Employees List ---");
        System.out.println("ID    | NAME            | POSITION     | SALARY | HIRE DATE");

        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee("E001", "Ahmed Ali", "Supervisor", 3000, "2024-01-15"));
        employees.add(new Employee("E002", "Fatima Mohamed", "Worker", 2000, "2024-02-20"));

        for (Employee e : employees) {
            System.out.println(e);
            e.performTask("Daily routine");
        }

        // ===== Feed Inventory =====
        System.out.println("\n--- Feed Inventory ---");
        System.out.println("ID    | TYPE              | QTY      | PRICE | EXPIRE     | TOTAL");

        List<FeedInventory> feeds = new ArrayList<>();
        FeedInventory f1 = new FeedInventory("F001", "Concentrated feed", 500, 1.5, "2024-12-31");
        feeds.add(f1);
        System.out.println(f1);
        f1.addStock(100);
        f1.removeStock(50);

        // ===== Transactions =====
        System.out.println("\n--- Transactions ---");
        System.out.println("ID    | TYPE     | DESCRIPTION         | AMOUNT | DATE");

        List<Transaction> transactions = new ArrayList<>();
        Transaction t1 = new Transaction("T001", "Sale", "Milk sale", 5000, "2024-04-20");
        transactions.add(t1);
        System.out.println(t1);
        t1.recordTransaction();

        // ===== Veterinary Visits =====
        System.out.println("\n--- Veterinary Visits ---");
        System.out.println("ID    | DATE       | VET NAME        | ANIMAL | DIAGNOSIS  | TREATMENT");

        List<VeterinaryVisit> visits = new ArrayList<>();
        VeterinaryVisit v1 = new VeterinaryVisit("V001", "2026-04-20", "Dr. Hassan", "C001", "Healthy", "Routine checkup");
        visits.add(v1);
        System.out.println(v1);
        v1.recordVisit();

        // ===== Communications =====
        System.out.println("\n--- Communications ---");
        System.out.println("ID    | TYPE     | SENDER     | RECIPIENT  | DATE       | CONTENT");

        List<Communication> comms = new ArrayList<>();
        Communication c1 = new Communication("CM001", "Alert", "Feed delivery received", "E001", "E002", "2026-04-22");
        comms.add(c1);
        System.out.println(c1);
        c1.sendMessage();

        // ===== Farm Reports =====
        System.out.println("\n--- Farm Reports ---");
        System.out.println("ID    | TYPE       | PERIOD     | DATE       | ANIMALS | PRODUCTION | REVENUE");

        List<FarmReport> reports = new ArrayList<>();
        FarmReport r1 = new FarmReport("R001", "Production", "2026-04-22", "Monthly", animals.size(), 30.0, 5000);
        reports.add(r1);
        System.out.println(r1);
        r1.generateReport();
        System.out.println("Profit: " + r1.calculateProfit(2000));

        // ===== Statistics =====
        System.out.println("\n========== Statistics ==========");
        System.out.println("Animals: " + animals.size());
        System.out.println("Employees: " + employees.size());
        System.out.println("Feeds: " + feeds.size());
        System.out.println("Transactions: " + transactions.size());
        System.out.println("Visits: " + visits.size());
        System.out.println("Communications: " + comms.size());
        System.out.println("Reports: " + reports.size());

        System.out.println("\n====================================");
        System.out.println("      END OF FARM SYSTEM PROJECT     ");
        System.out.println("====================================");
    }
}