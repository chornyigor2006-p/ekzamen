package org.example;

public class WeatherApp implements Observer {
    private String name;

    public WeatherApp(String name) {
        this.name = name;
    }

    @Override
    public void update(String weatherData) {
        System.out.println("Додаток '" + name + "' отримав сповіщення: " + weatherData);
    }
}