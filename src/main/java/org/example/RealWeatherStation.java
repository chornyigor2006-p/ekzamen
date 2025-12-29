package org.example;

import java.util.ArrayList;
import java.util.List;

public class RealWeatherStation implements WeatherSource {
    private List<Observer> observers = new ArrayList<>();
    private String lastWeather;

    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    public void setWeather(String weather) {
        this.lastWeather = weather;
        notifyObservers();
    }

    private void notifyObservers() {
        for (Observer observer : observers) {
            observer.update(lastWeather);
        }
    }

    @Override
    public String getWeatherData() {
        System.out.println("Отримання свіжих даних від метеостанції...");
        return lastWeather;
    }
}