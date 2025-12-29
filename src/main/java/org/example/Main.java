package org.example;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        RealWeatherStation station = new RealWeatherStation();
        WeatherProxy proxy = new WeatherProxy(station);

        station.addObserver(new WeatherApp("Мобільний додаток"));
        station.addObserver(new WeatherApp("Веб-панель"));

        System.out.println("=== Подія: Зміна погоди ===");
        station.setWeather("Хмарно, +18°C");

        System.out.println("\n=== Запити через Proxy ===");
        System.out.println("Дані: " + proxy.getWeatherData());
        System.out.println("Дані: " + proxy.getWeatherData());

        System.out.println("\nЧекаємо 6 секунд для застарівання кешу...");
        Thread.sleep(6000);

        System.out.println("Дані: " + proxy.getWeatherData());
    }
}