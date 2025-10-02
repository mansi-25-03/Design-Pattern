package com.example.designpatterns.behavioral;

import java.util.ArrayList;
import java.util.List;

public class WeatherData {
    private final List<WeatherObserver> observers = new ArrayList<>();
    private double temperature;

    public void register(WeatherObserver o) {
        observers.add(o);
    }

    public void unregister(WeatherObserver o) {
        observers.remove(o);
    }

    public void setTemperature(double t) {
        this.temperature = t;
        notifyObservers();
    }

    private void notifyObservers() {
        for (WeatherObserver o : new ArrayList<>(observers)) {
            try {
                o.update(temperature);
            } catch (Exception ignored) {}
        }
    }
}
