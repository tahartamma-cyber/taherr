public class VeterinaryVisit {
    private String visitId;
    private String visitDate;
    private String veterinarianName;
    private String animalId;
    private String diagnosis;
    private String treatment;

    public VeterinaryVisit(String visitId, String visitDate, String veterinarianName,
                           String animalId, String diagnosis, String treatment) {
        this.visitId = visitId;
        this.visitDate = visitDate;
        this.veterinarianName = veterinarianName;
        this.animalId = animalId;
        this.diagnosis = diagnosis;
        this.treatment = treatment;
    }

    public void recordVisit() {
        System.out.println("Vet Visit recorded: " + animalId +
                " treated by " + veterinarianName +
                " | Diagnosis: " + diagnosis);
    }

    @Override
    public String toString() {
        return String.format(
                "%-5s | %-10s | %-15s | %-5s | %-10s | %-15s",
                visitId, visitDate, veterinarianName, animalId, diagnosis, treatment
        );
    }
}