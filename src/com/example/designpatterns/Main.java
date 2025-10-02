package com.example.designpatterns;

import com.example.designpatterns.behavioral.ObserverDemo;
import com.example.designpatterns.behavioral.StrategyDemo;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Main {
    private static final Logger logger = Logger.getLogger(Main.class.getName());
    private static final Properties config = new Properties();

    public static void main(String[] args) {
        loadConfig();
        logger.info("Design Patterns Demo starting...");

        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = Boolean.parseBoolean(config.getProperty("app.running", "true"));

            while (running) {
                printMenu();
                String choice = scanner.nextLine().trim();
                try {
                    switch (choice) {
                        case "1" -> new ObserverDemo().run();
                        case "2" -> new StrategyDemo().run();
                        case "exit" -> {
                            logger.info("Exiting as requested by user.");
                            running = false;
                        }
                        default -> System.out.println("Invalid choice. Type 1..2 or 'exit'.");
                    }
                } catch (Exception e) {
                    logger.log(Level.SEVERE, "Unhandled error during demo run", e);
                    System.out.println("An error occurred: " + e.getMessage());
                }

                // reload config in case app.running=false is set
                loadConfig();
                running = running && Boolean.parseBoolean(config.getProperty("app.running", "true"));
            }
            logger.info("Design Patterns Demo stopped.");
        }
    }

    private static void printMenu() {
        System.out.println("\nSelect demo to run:");
        System.out.println("1) Observer (Weather Station)");
        System.out.println("2) Strategy (Payment)");
        System.out.println("Type 'exit' to quit.");
        System.out.print("Choice: ");
    }

    private static void loadConfig() {
        try (InputStream in = Main.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (in != null) config.load(in);
        } catch (IOException e) {
            logger.log(Level.WARNING, "Could not load config.properties, using defaults", e);
        }
    }
}
