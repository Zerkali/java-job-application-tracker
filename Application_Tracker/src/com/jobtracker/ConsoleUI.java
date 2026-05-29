package com.jobtracker;

import java.util.Scanner;

public class ConsoleUI {

    private final ApplicationService service;
    private final Scanner scanner = new Scanner(System.in);

    public ConsoleUI(ApplicationService service) {
        this.service = service;
    }

    public void start() {
        int choice;

        do {
            showMenu();
            choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1 -> addApplication();
                case 2 -> showAllApplications();
                case 3 -> searchByStatus();
                case 4 -> updateStatus();
                case 5 -> deleteApplication();
                case 0 -> System.out.println("Program closed.");
                default -> System.out.println("Invalid choice.");
            }

        } while (choice != 0);
    }

    private void showMenu() {
        System.out.println("\n===== Job Application Tracker =====");
        System.out.println("1. Add application");
        System.out.println("2. Show all applications");
        System.out.println("3. Search by status");
        System.out.println("4. Update status");
        System.out.println("5. Delete application");
        System.out.println("0. Exit");
        System.out.print("Choose: ");
    }

    private void addApplication() {
        System.out.print("Company name: ");
        String companyName = scanner.nextLine();

        System.out.print("Position: ");
        String position = scanner.nextLine();

        System.out.print("Application date: ");
        String date = scanner.nextLine();

        ApplicationStatus status = readStatus();

        service.addApplication(companyName, position, date, status);

        System.out.println("Application added successfully.");
    }

    private void showAllApplications() {
        service.getAllApplications()
                .forEach(System.out::println);
    }

    private void searchByStatus() {
        ApplicationStatus status = readStatus();

        service.findByStatus(status)
                .forEach(System.out::println);
    }

    private void updateStatus() {
        System.out.print("Application ID: ");
        int id = Integer.parseInt(scanner.nextLine());

        ApplicationStatus status = readStatus();

        service.updateStatus(id, status);

        System.out.println("Status updated.");
    }

    private void deleteApplication() {
        System.out.print("Application ID: ");
        int id = Integer.parseInt(scanner.nextLine());

        service.deleteApplication(id);

        System.out.println("Application deleted.");
    }

    private ApplicationStatus readStatus() {
        System.out.println("Choose status:");
        System.out.println("1. APPLIED");
        System.out.println("2. INTERVIEW");
        System.out.println("3. REJECTED");
        System.out.println("4. ACCEPTED");
        System.out.print("Status: ");

        int statusChoice = Integer.parseInt(scanner.nextLine());

        return switch (statusChoice) {
            case 1 -> ApplicationStatus.APPLIED;
            case 2 -> ApplicationStatus.INTERVIEW;
            case 3 -> ApplicationStatus.REJECTED;
            case 4 -> ApplicationStatus.ACCEPTED;
            default -> ApplicationStatus.APPLIED;
        };
    }
}