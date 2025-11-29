/*package models;
import java.util.Scanner;
import system.HospitalSystem;

public class Nurse extends User {

    public Nurse(String id, String name) {
        super(id, name, UserRole.NURSE);
    }

    @Override
    public void landingPage(HospitalSystem system, Scanner scanner) {
        while (true) {
            System.out.println("\nNurse Menu");
            System.out.println("1. View Assigned Patients");
            System.out.println("2. View Schedule");
            System.out.println("3. Update Medication Status");
            System.out.println("4. Logout");
            System.out.print("Choice: ");

            int c = scanner.nextInt();
            scanner.nextLine();

            switch (c) {
                case 1 -> system.viewPatients();
                case 2 -> system.viewSchedule();
                case 3 -> system.updateMedicationStatus(scanner);
                case 4 -> { return; }
                default -> System.out.println("Invalid choice");
            }
        }
    }
}
*/
