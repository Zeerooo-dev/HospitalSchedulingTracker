package models;


public class Patient {
    private String id;
    private String name;
    private String room;
    private Medication[] medications = new Medication[50];
    private int medCount = 0;

    public Patient(String id, String name, String room) {
        this.id = id;
        this.name = name;
        this.room = room;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getRoom() { return room; }
    public Medication[] getMedications() { return medications; }
    public int getMedCount() { return medCount; }

    public void addMedication(Medication m) {
        if (medCount < medications.length) {
            medications[medCount++] = m;
        }
    }
}
