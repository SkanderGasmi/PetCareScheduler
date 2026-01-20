package com.example;

import java.io.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

/**
 * Console-based PetCare Scheduler Application
 */
public class PetCareScheduler {

    private static Scanner scanner = new Scanner(System.in);
    private static Map<String, Pet> pets = new HashMap<>();
    private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public static void main(String[] args) {

        // Load saved data at startup
        loadDataFromFile();

        boolean running = true;
        while (running) {
            System.out.println("\n=== PetCare Scheduler ===");
            System.out.println("1. Register Pet");
            System.out.println("2. Schedule Appointment");
            System.out.println("3. Display Pets");
            System.out.println("4. Display Pet Appointments");
            System.out.println("5. Generate Reports");
            System.out.println("6. Save and Exit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    registerPet();
                    break;
                case "2":
                    scheduleAppointment();
                    break;
                case "3":
                    displayPets();
                    break;
                case "4":
                    displayPetAppointments();
                    break;
                case "5":
                    generateReports();
                    break;
                case "6":
                    saveDataToFile();
                    System.out.println("Data saved. Exiting program.");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option. Please choose 1-6.");
            }
        }

        scanner.close();
    }

    // ----------------------------------------
    // Register a new pet
    // ----------------------------------------
    private static void registerPet() {
        System.out.print("Enter unique Pet ID: ");
        String id = scanner.nextLine().trim();
        if (pets.containsKey(id)) {
            System.out.println("Error: Pet ID already exists.");
            return;
        }

        System.out.print("Enter Pet Name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Enter Species/Breed: ");
        String species = scanner.nextLine().trim();

        int age = 0;
        while (true) {
            try {
                System.out.print("Enter Age (years): ");
                age = Integer.parseInt(scanner.nextLine());
                if (age < 0) throw new IllegalArgumentException();
                break;
            } catch (Exception e) {
                System.out.println("Invalid age. Enter a non-negative integer.");
            }
        }

        System.out.print("Enter Owner Name: ");
        String ownerName = scanner.nextLine().trim();

        System.out.print("Enter Contact Info: ");
        String contact = scanner.nextLine().trim();

        Pet pet = new Pet(id, name, species, age, ownerName, contact);
        pets.put(id, pet);

        System.out.println("Pet registered successfully on " + pet.getRegistrationDate());
    }

    // ----------------------------------------
    // Schedule an appointment
    // ----------------------------------------
    private static void scheduleAppointment() {
        System.out.print("Enter Pet ID: ");
        String id = scanner.nextLine().trim();

        Pet pet = pets.get(id);
        if (pet == null) {
            System.out.println("Error: Pet ID not found.");
            return;
        }

        System.out.print("Enter Appointment Type (vet visit/vaccination/grooming): ");
        String type = scanner.nextLine().trim().toLowerCase();
        if (!List.of("vet visit", "vaccination", "grooming").contains(type)) {
            System.out.println("Invalid appointment type.");
            return;
        }

        LocalDateTime dateTime;
        while (true) {
            try {
                System.out.print("Enter date and time (yyyy-MM-dd HH:mm): ");
                dateTime = LocalDateTime.parse(scanner.nextLine().trim(), DATE_TIME_FORMATTER);
                if (dateTime.isBefore(LocalDateTime.now())) throw new IllegalArgumentException();
                break;
            } catch (Exception e) {
                System.out.println("Invalid date/time. Must be in format yyyy-MM-dd HH:mm and in the future.");
            }
        }

        System.out.print("Enter notes (optional): ");
        String notes = scanner.nextLine().trim();

        Appointment appointment = new Appointment(type, dateTime, notes);
        pet.addAppointment(appointment);

        System.out.println("Appointment scheduled successfully!");
    }

    // ----------------------------------------
    // Display all registered pets
    // ----------------------------------------
    private static void displayPets() {
        if (pets.isEmpty()) {
            System.out.println("No pets registered.");
            return;
        }
        System.out.println("\nRegistered Pets:");
        for (Pet pet : pets.values()) {
            System.out.println(pet);
        }
    }

    // ----------------------------------------
    // Display appointments for a specific pet
    // ----------------------------------------
    private static void displayPetAppointments() {
        System.out.print("Enter Pet ID: ");
        String id = scanner.nextLine().trim();

        Pet pet = pets.get(id);
        if (pet == null) {
            System.out.println("Pet not found.");
            return;
        }

        System.out.println("\nAppointments for " + pet.getName() + ":");
        if (pet.getAppointments().isEmpty()) {
            System.out.println("No appointments found.");
        } else {
            for (Appointment a : pet.getAppointments()) {
                System.out.println(a);
            }
        }
    }

    // ----------------------------------------
    // Generate reports
    // ----------------------------------------
    private static void generateReports() {
        if (pets.isEmpty()) {
            System.out.println("No pets registered.");
            return;
        }

        LocalDateTime now = LocalDateTime.now();
        LocalDateTime weekLater = now.plusWeeks(1);
        LocalDate sixMonthsAgo = LocalDate.now().minusMonths(6);

        System.out.println("\nPets with appointments in the next week:");
        for (Pet pet : pets.values()) {
            for (Appointment a : pet.getAppointments()) {
                if (!a.getDateTime().isBefore(now) && !a.getDateTime().isAfter(weekLater)) {
                    System.out.println(pet.getName() + " - " + a);
                }
            }
        }

        System.out.println("\nPets overdue for vet visit (no vet visit in last 6 months):");
        for (Pet pet : pets.values()) {
            boolean vetVisited = false;
            for (Appointment a : pet.getAppointments()) {
                if (a.getType().equals("vet visit") && a.getDateTime().toLocalDate().isAfter(sixMonthsAgo)) {
                    vetVisited = true;
                    break;
                }
            }
            if (!vetVisited) {
                System.out.println(pet.getName());
            }
        }
    }

    // ----------------------------------------
    // Save data to file
    // ----------------------------------------
    private static void saveDataToFile() {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("pets.ser"))) {
            out.writeObject(pets);
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    // ----------------------------------------
    // Load data from file
    // ----------------------------------------
    @SuppressWarnings("unchecked")
    private static void loadDataFromFile() {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream("pets.ser"))) {
            pets = (Map<String, Pet>) in.readObject();
            System.out.println("Data loaded successfully.");
        } catch (FileNotFoundException e) {
            System.out.println("No saved data found. Starting fresh.");
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading data: " + e.getMessage());
        }
    }
}
