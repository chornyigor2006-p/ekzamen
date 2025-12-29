package org.example;

public class WeatherProxy implements WeatherSource {
    private RealWeatherStation realStation;
    private String cachedData;
    private long lastFetchTime;
    private static final long CACHE_EXPIRATION = 5000;

    public WeatherProxy(RealWeatherStation realStation) {
        this.realStation = realStation;
    }

    @Override
    public String getWeatherData() {
        long currentTime = System.currentTimeMillis();

        if (cachedData == null || (currentTime - lastFetchTime) > CACHE_EXPIRATION) {
            cachedData = realStation.getWeatherData();
            lastFetchTime = currentTime;
            System.out.println("[Proxy] Кеш оновлено.");
        } else {
            System.out.println("[Proxy] Повернення даних з кешу.");
        }
        return cachedData;
    }
}