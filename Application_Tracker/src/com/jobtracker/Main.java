package com.jobtracker;

public class Main {

    public static void main(String[] args) {

        ApplicationRepository repository =
                new InMemoryApplicationRepository();

        ApplicationService service =
                new ApplicationService(repository);

        ConsoleUI consoleUI = new ConsoleUI(service);

        consoleUI.start();
    }
}