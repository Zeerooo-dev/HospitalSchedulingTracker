/*
package models;
import java.util.Scanner;
import system.HospitalSystem;

public class Doctor extends User {

    public Doctor(String id, String name) {
        super(id, name, UserRole.DOCTOR);
    }

    @Override
    public void landingPage(HospitalSystem system, Scanner scanner) {
        while (true) {
            System.out.println("\nDoctor Menu");
            System.out.println("1. Add Patient");
            System.out.println("2. Add Medication Plan");
            System.out.println("3. View Patients");
            System.out.println("4. View Schedule");
            System.out.println("5. Logout");
            System.out.print("Choice: ");

            int c = scanner.nextInt();
            scanner.nextLine();

            switch (c) {
                case 1 -> system.addPatient(scanner);
                case 2 -> system.addMedication(scanner);
                case 3 -> system.viewPatients();
                case 4 -> system.viewSchedule();
                case 5 -> { return; }
                default -> System.out.println("Invalid choice");
            }
        }
    }
}
*/
   

