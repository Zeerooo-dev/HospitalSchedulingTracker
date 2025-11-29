package models;
import java.util.ArrayList;
import java.util.List;

public class Patient {
    private String id;
    private String name;
    private String room;
    private List<Medication> medications = new ArrayList<>();

    public Patient(String id, String name, String room) {
        this.id = id;
        this.name = name;
        this.room = room;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getRoom() { return room; }
    public List<Medication> getMedications() { return medications; }

    public void addMedication(Medication m) {
        medications.add(m);
    }
}