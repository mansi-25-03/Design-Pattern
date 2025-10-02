package com.example.designpatterns.behavioral;

import java.util.Scanner;

public class ObserverDemo {
    public void run() {
        WeatherData station = new WeatherData();
        ConsoleDisplay lobby = new ConsoleDisplay("Lobby");
        ConsoleDisplay rooftop = new ConsoleDisplay("Rooftop");
        station.register(lobby);
        station.register(rooftop);

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter temperature (or 'back'): ");
            String input = scanner.nextLine().trim();
            if ("back".equalsIgnoreCase(input)) return;
            double temp = Double.parseDouble(input);
            station.setTemperature(temp);
        } catch (NumberFormatException e) {
            System.out.println("Invalid number");
        }
    }
}
