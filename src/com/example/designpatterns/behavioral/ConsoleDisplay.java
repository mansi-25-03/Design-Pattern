package com.example.designpatterns.behavioral;

import java.util.logging.Logger;

public class ConsoleDisplay implements WeatherObserver {
    private static final Logger logger = Logger.getLogger(ConsoleDisplay.class.getName());
    private final String name;

    public ConsoleDisplay(String name) {
        this.name = name;
    }

    @Override
    public void update(double temperature) {
        logger.info(name + " display updated: temperature=" + temperature);
        System.out.println(name + " sees temperature: " + temperature);
    }
}
