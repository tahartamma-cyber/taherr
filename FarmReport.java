public class FarmReport {
    private String reportId;
    private String reportType;
    private String generatedDate;
    private String period;
    private int totalAnimals;
    private double totalProduction;
    private double totalRevenue;

    public FarmReport(String reportId, String reportType, String generatedDate,
                      String period, int totalAnimals,
                      double totalProduction, double totalRevenue) {
        this.reportId = reportId;
        this.reportType = reportType;
        this.generatedDate = generatedDate;
        this.period = period;
        this.totalAnimals = totalAnimals;
        this.totalProduction = totalProduction;
        this.totalRevenue = totalRevenue;
    }

    // توليد التقرير
    public void generateReport() {
        System.out.println("Report " + reportId + " generated: " +
                reportType + " | Animals: " + totalAnimals +
                " | Production: " + totalProduction +
                " | Revenue: " + totalRevenue);
    }

    // حساب الأرباح
    public double calculateProfit(double expenses) {
        return totalRevenue - expenses;
    }

    @Override
    public String toString() {
        return String.format(
                "%-5s | %-12s | %-10s | %-10s | %-8d | %-10.1f | %-10.1f",
                reportId, reportType, period, generatedDate,
                totalAnimals, totalProduction, totalRevenue
        );
    }
}