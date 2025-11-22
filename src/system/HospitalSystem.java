package system;

import models.*;
import java.util.Scanner;

public class HospitalSystem {

    private Patient[] patients = new Patient[100];
    private int patientCount = 0;
    
    private String readNonEmpty(Scanner sc, String prompt) {
        String input;
        while (true) {
            System.out.print(prompt);
            input = sc.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("Input cannot be empty. Please try again.");
        }
    }


    public void addPatient(Scanner sc) {

        String id = readNonEmpty(sc, "Enter patient ID: ");
        String name = readNonEmpty(sc, "Enter name: ");
        String room = readNonEmpty(sc, "Enter room: ");

        Patient p = new Patient(id, name, room);
        patients[patientCount++] = p;

        System.out.println("Patient added successfully.");
    }


    public Patient findPatient(String id) {
        for (int i = 0; i < patientCount; i++) {
            if (patients[i].getId().equals(id)) {
                return patients[i];
            }
        }
        return null;
    }

    public void addMedication(Scanner sc) {

        String pid = readNonEmpty(sc, "Enter patient ID: ");
        Patient p = findPatient(pid);

        if (p == null) {
            System.out.println("Patient not found.");
            return;
        }

        String med = readNonEmpty(sc, "Enter medicine name: ");
        String dose = readNonEmpty(sc, "Enter dosage: ");
        String time = readNonEmpty(sc, "Enter time of administration: ");

        Medication m = new Medication(pid, med, dose, time);
        p.addMedication(m);

        System.out.println("Medication added successfully.");
    }


    public void viewPatients() {
        System.out.println("\nList of Patients");
        for (int i = 0; i < patientCount; i++) {
            Patient p = patients[i];
            System.out.println(p.getId() + " | " + p.getName() + " | Room " + p.getRoom());
        }
    }

    public void viewSchedule() {
        System.out.println("\nMedication Schedule");
        for (int i = 0; i < patientCount; i++) {
            Patient p = patients[i];
            for (int j = 0; j < p.getMedCount(); j++) {
                Medication m = p.getMedications()[j];
                System.out.println(
                        p.getName() + " | " + m.getMedicine() + " | " + m.getDosage() + " | " +
                        m.getTime() + " | Status: " + m.getStatus()
                );
            }
        }
    }

    public void updateMedicationStatus(Scanner sc) {
        System.out.print("Enter patient ID: ");
        String pid = sc.nextLine();

        Patient p = findPatient(pid);
        if (p == null) {
            System.out.println("Patient not found.");
            return;
        }

        String medName = readNonEmpty(sc, "Enter medicine name to update: ");

        for (int i = 0; i < p.getMedCount(); i++) {
            Medication m = p.getMedications()[i];
            if (m.getMedicine().equals(medName)) {

                System.out.println("1. Administered");
                System.out.println("2. Ongoing");
                System.out.println("3. Delayed");
                System.out.println("4. Missed");
                System.out.print("Choose status: ");

                int c = sc.nextInt();
                sc.nextLine();

                switch (c) {
                    case 1 -> m.setStatus(MedicationStatus.ADMINISTERED);
                    case 2 -> m.setStatus(MedicationStatus.ONGOING);
                    case 3 -> m.setStatus(MedicationStatus.DELAYED);
                    case 4 -> m.setStatus(MedicationStatus.MISSED);
                    default -> System.out.println("Invalid");
                }

                System.out.println("Status updated.");
                return;
            }
        }

        System.out.println("Medication not found.");
    }
}
