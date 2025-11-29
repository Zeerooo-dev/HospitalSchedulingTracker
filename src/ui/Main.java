/*
package ui;

import models.*;
import system.HospitalSystem;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
	    HospitalSystem system = new HospitalSystem();

	    while (true) {
	        System.out.println("\nLogin");
	        System.out.println("1. Doctor");
	        System.out.println("2. Nurse");
	        System.out.println("3. Exit");

	        System.out.print("Choice: ");
	        int c = sc.nextInt();
	        sc.nextLine();

	        if (c == 3) break;

	        String id = readNonEmpty(sc, "Enter ID: ");
	        String name = readNonEmpty(sc, "Enter name: ");

	        if (c == 1) {
	            Doctor d = new Doctor(id, name);
	            d.landingPage(system, sc);
	        } else if (c == 2) {
	            Nurse n = new Nurse(id, name);
	            n.landingPage(system, sc);
	        }
	    }

	    sc.close();
	}
	private static String readNonEmpty(Scanner sc, String prompt) {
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

}

*/