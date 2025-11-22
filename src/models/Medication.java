package models;

public class Medication {
    private String patientId;
    private String medicine;
    private String dosage;
    private String time;
    private String status = MedicationStatus.ONGOING;

    public Medication(String patientId, String medicine, String dosage, String time) {
        this.patientId = patientId;
        this.medicine = medicine;
        this.dosage = dosage;
        this.time = time;
    }

    public String getPatientId() { return patientId; }
    public String getMedicine() { return medicine; }
    public String getDosage() { return dosage; }
    public String getTime() { return time; }
    public String getStatus() { return status; }

    public void setStatus(String status) {
        if (MedicationStatus.isValid(status)) {
            this.status = status;
        }
    }
}

