package system;
import models.*;
import java.util.ArrayList;
import java.util.List;

public class HospitalSystem {
    // We switched from Patient[] to ArrayList for infinite size
    private List<Patient> patients = new ArrayList<>();

    public boolean addPatient(String id, String name, String room) {
        if (findPatient(id) != null) return false;
        patients.add(new Patient(id, name, room));
        return true;
    }

    public Patient findPatient(String id) {
        for (Patient p : patients) {
            if (p.getId().equals(id)) return p;
        }
        return null;
    }

    public boolean addMedication(String pid, String medName, String dose, String time) {
        Patient p = findPatient(pid);
        if (p == null) return false;
        p.addMedication(new Medication(pid, medName, dose, time));
        return true;
    }

    // Helper for the GUI Table
    public List<Patient> getAllPatients() { return patients; }

    public boolean updateStatus(String pid, String medName, String newStatus) {
        Patient p = findPatient(pid);
        if (p == null) return false;
        for (Medication m : p.getMedications()) {
            if (m.getMedicine().equalsIgnoreCase(medName)) {
                m.setStatus(newStatus);
                return true;
            }
        }
        return false;
    }
}