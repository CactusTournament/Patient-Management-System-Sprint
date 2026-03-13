package com.patientmanagement;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class PatientManagementApp {

    private final WaitingRoomQueue waitingRoomQueue;
    private final PatientHistory patientHistory;
    private final Scanner scanner;
    private int nextPatientId = 1;

    public PatientManagementApp() {
        this.waitingRoomQueue = new WaitingRoomQueue();
        this.patientHistory = new PatientHistory();
        this.scanner = new Scanner(System.in);
        preloadHistory();
    }

    public static void main(String[] args) {
        PatientManagementApp app = new PatientManagementApp();
        app.run();
    }

    private void run() {
        boolean running = true;

        while (running) {
            printMainMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> addPatientFlow();
                case "2" -> serveNextPatientFlow();
                case "3" -> insertEmergencyPatientFlow();
                case "4" -> printWaitingRoom();
                case "5" -> browseHistoryMenu();
                case "0" -> {
                    System.out.println("Exiting Patient Management System. Goodbye.");
                    running = false;
                }
                default -> System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private void printMainMenu() {
        System.out.println("\n=== Patient Management System ===");
        System.out.println("1. Add patient to waiting room");
        System.out.println("2. Serve next patient");
        System.out.println("3. Insert emergency patient");
        System.out.println("4. View waiting room queue");
        System.out.println("5. Browse patient history");
        System.out.println("0. Exit");
        System.out.print("Enter choice: ");
    }

    private void addPatientFlow() {
        System.out.print("Enter patient name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Enter reason for visit: ");
        String reason = scanner.nextLine().trim();

        Patient patient = new Patient(nextPatientId++, name, reason);
        waitingRoomQueue.addPatient(patient);

        System.out.println("Added to waiting room: " + patient);
    }

    private void serveNextPatientFlow() {
        Patient served = waitingRoomQueue.serveNextPatient();
        if (served == null) {
            System.out.println("No patients in the waiting room.");
            return;
        }

        System.out.println("Serving patient: " + served);

        System.out.print("Enter diagnosis: ");
        String diagnosis = scanner.nextLine().trim();

        System.out.print("Enter treatment notes: ");
        String notes = scanner.nextLine().trim();

        PatientRecord record = new PatientRecord(LocalDate.now(), diagnosis, notes);
        patientHistory.addRecord(record);

        System.out.println("Visit recorded in patient history.");
    }

    private void insertEmergencyPatientFlow() {
        System.out.print("Enter emergency patient name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Enter reason for visit: ");
        String reason = scanner.nextLine().trim();

        System.out.print("Enter position in queue (0 = front): ");
        String posInput = scanner.nextLine().trim();

        int position;
        try {
            position = Integer.parseInt(posInput);
        } catch (NumberFormatException e) {
            System.out.println("Invalid number. Emergency patient not added.");
            return;
        }

        Patient patient = new Patient(nextPatientId++, name, reason);
        boolean success = waitingRoomQueue.insertEmergencyPatient(patient, position);

        if (success) {
            System.out.println("Emergency patient inserted: " + patient);
        } else {
            System.out.println("Invalid position. Emergency patient not added.");
        }
    }

    private void printWaitingRoom() {
        if (waitingRoomQueue.isEmpty()) {
            System.out.println("Waiting room is empty.");
            return;
        }

        List<Patient> patients = waitingRoomQueue.getAllPatients();
        System.out.println("\n--- Waiting Room Queue ---");
        for (int i = 0; i < patients.size(); i++) {
            System.out.println(i + ": " + patients.get(i));
        }
    }

    private void browseHistoryMenu() {
        if (patientHistory.isEmpty()) {
            System.out.println("No patient history records available.");
            return;
        }

        boolean browsing = true;
        PatientRecord current = patientHistory.getNewest();
        printCurrentRecord(current);

        while (browsing) {
            System.out.println("\n--- History Navigation ---");
            System.out.println("1. Newest record");
            System.out.println("2. Oldest record");
            System.out.println("3. Next record");
            System.out.println("4. Previous record");
            System.out.println("0. Return to main menu");
            System.out.print("Enter choice: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> printCurrentRecord(patientHistory.getNewest());
                case "2" -> printCurrentRecord(patientHistory.getOldest());
                case "3" -> {
                    PatientRecord next = patientHistory.next();
                    if (next == null) {
                        System.out.println("Already at the newest record.");
                    } else {
                        printCurrentRecord(next);
                    }
                }
                case "4" -> {
                    PatientRecord prev = patientHistory.previous();
                    if (prev == null) {
                        System.out.println("Already at the oldest record.");
                    } else {
                        printCurrentRecord(prev);
                    }
                }
                case "0" -> browsing = false;
                default -> System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private void printCurrentRecord(PatientRecord record) {
        if (record == null) {
            System.out.println("No record to display.");
        } else {
            System.out.println("\nCurrent Record:");
            System.out.println(record);
        }
    }

    private void preloadHistory() {
        patientHistory.addRecord(new PatientRecord(
                LocalDate.now().minusDays(20),
                "Flu",
                "Rest, fluids, and over-the-counter medication."
        ));
        patientHistory.addRecord(new PatientRecord(
                LocalDate.now().minusDays(18),
                "Sprained ankle",
                "Ice, compression, elevation, and pain relief."
        ));
        patientHistory.addRecord(new PatientRecord(
                LocalDate.now().minusDays(16),
                "Migraine",
                "Prescribed migraine medication and follow-up."
        ));
        patientHistory.addRecord(new PatientRecord(
                LocalDate.now().minusDays(14),
                "Stomach ache",
                "Diet adjustment and antacids."
        ));
        patientHistory.addRecord(new PatientRecord(
                LocalDate.now().minusDays(12),
                "Routine check-up",
                "General physical exam. All normal."
        ));
        patientHistory.addRecord(new PatientRecord(
                LocalDate.now().minusDays(10),
                "Allergic reaction",
                "Antihistamines and monitoring."
        ));
        patientHistory.addRecord(new PatientRecord(
                LocalDate.now().minusDays(8),
                "Ear infection",
                "Antibiotics prescribed for 7 days."
        ));
        patientHistory.addRecord(new PatientRecord(
                LocalDate.now().minusDays(6),
                "Back pain",
                "Recommended stretching and physiotherapy referral."
        ));
        patientHistory.addRecord(new PatientRecord(
                LocalDate.now().minusDays(4),
                "High blood pressure",
                "Lifestyle recommendations and follow-up appointment."
        ));
        patientHistory.addRecord(new PatientRecord(
                LocalDate.now().minusDays(2),
                "Sore throat",
                "Saltwater gargle and rest."
        ));
    }
}