package behavioral.observer;

import java.util.ArrayList;
import java.util.List;

/**
 * Observer Pattern - Weather Station Example
 * 
 * The Observer pattern defines a one-to-many dependency between objects so that
 * when one object changes state, all its dependents are notified automatically.
 */

// ============================================================================
// SUBJECT (Observable)
// ============================================================================

/**
 * Subject Interface - defines methods for attaching/detaching observers
 */
interface Subject {
    void attach(Observer observer);

    void detach(Observer observer);

    void notifyObservers();
}

/**
 * Concrete Subject - Weather Station
 */
class WeatherStation implements Subject {
    private List<Observer> observers = new ArrayList<>();
    private float temperature;
    private float humidity;
    private float pressure;

    @Override
    public void attach(Observer observer) {
        observers.add(observer);
        System.out.println("✓ " + observer.getName() + " subscribed to weather updates");
    }

    @Override
    public void detach(Observer observer) {
        observers.remove(observer);
        System.out.println("✗ " + observer.getName() + " unsubscribed from weather updates");
    }

    @Override
    public void notifyObservers() {
        System.out.println("\n📡 Broadcasting weather update to " + observers.size() + " observers...");
        for (Observer observer : observers) {
            observer.update(temperature, humidity, pressure);
        }
    }

    /**
     * Set new weather measurements and notify observers
     */
    public void setMeasurements(float temperature, float humidity, float pressure) {
        System.out.println("\n🌡️  New weather data received:");
        System.out.println("   Temperature: " + temperature + "°C");
        System.out.println("   Humidity: " + humidity + "%");
        System.out.println("   Pressure: " + pressure + " hPa");

        this.temperature = temperature;
        this.humidity = humidity;
        this.pressure = pressure;

        notifyObservers();
    }
}

// ============================================================================
// OBSERVER
// ============================================================================

/**
 * Observer Interface - defines update method
 */
interface Observer {
    void update(float temperature, float humidity, float pressure);

    String getName();
}

/**
 * Concrete Observer 1 - Current Conditions Display
 */
class CurrentConditionsDisplay implements Observer {
    private String name = "Current Conditions Display";

    @Override
    public void update(float temperature, float humidity, float pressure) {
        System.out.println("\n📱 " + name + ":");
        System.out.println("   Current temperature: " + temperature + "°C");
        System.out.println("   Current humidity: " + humidity + "%");
        System.out.println("   Current pressure: " + pressure + " hPa");
    }

    @Override
    public String getName() {
        return name;
    }
}

/**
 * Concrete Observer 2 - Statistics Display
 */
class StatisticsDisplay implements Observer {
    private String name = "Statistics Display";
    private List<Float> temperatureHistory = new ArrayList<>();

    @Override
    public void update(float temperature, float humidity, float pressure) {
        temperatureHistory.add(temperature);

        float avg = (float) temperatureHistory.stream()
                .mapToDouble(Float::doubleValue)
                .average()
                .orElse(0.0);

        float max = (float) temperatureHistory.stream()
                .mapToDouble(Float::doubleValue)
                .max()
                .orElse(0.0);

        float min = (float) temperatureHistory.stream()
                .mapToDouble(Float::doubleValue)
                .min()
                .orElse(0.0);

        System.out.println("\n📊 " + name + ":");
        System.out.println("   Avg temperature: " + String.format("%.1f", avg) + "°C");
        System.out.println("   Max temperature: " + max + "°C");
        System.out.println("   Min temperature: " + min + "°C");
        System.out.println("   Readings: " + temperatureHistory.size());
    }

    @Override
    public String getName() {
        return name;
    }
}

/**
 * Concrete Observer 3 - Forecast Display
 */
class ForecastDisplay implements Observer {
    private String name = "Forecast Display";
    private float lastPressure = 0;

    @Override
    public void update(float temperature, float humidity, float pressure) {
        String forecast;

        if (pressure > lastPressure) {
            forecast = "☀️ Improving weather on the way!";
        } else if (pressure < lastPressure) {
            forecast = "🌧️ Watch out for cooler, rainy weather";
        } else {
            forecast = "⛅ More of the same";
        }

        System.out.println("\n🔮 " + name + ":");
        System.out.println("   " + forecast);
        System.out.println("   Pressure trend: " +
                (pressure > lastPressure ? "Rising ↑" : pressure < lastPressure ? "Falling ↓" : "Stable →"));

        lastPressure = pressure;
    }

    @Override
    public String getName() {
        return name;
    }
}

/**
 * Concrete Observer 4 - Alert System
 */
class WeatherAlertSystem implements Observer {
    private String name = "Weather Alert System";

    @Override
    public void update(float temperature, float humidity, float pressure) {
        System.out.println("\n🚨 " + name + ":");

        boolean hasAlert = false;

        if (temperature > 35) {
            System.out.println("   ⚠️ HEAT WARNING: Temperature exceeds 35°C!");
            hasAlert = true;
        }

        if (temperature < 0) {
            System.out.println("   ⚠️ FREEZE WARNING: Temperature below 0°C!");
            hasAlert = true;
        }

        if (humidity > 80) {
            System.out.println("   ⚠️ HIGH HUMIDITY: Humidity exceeds 80%!");
            hasAlert = true;
        }

        if (pressure < 1000) {
            System.out.println("   ⚠️ LOW PRESSURE: Storm possible!");
            hasAlert = true;
        }

        if (!hasAlert) {
            System.out.println("   ✓ No weather alerts");
        }
    }

    @Override
    public String getName() {
        return name;
    }
}

// ============================================================================
// DEMO
// ============================================================================

/**
 * Demo class showing Observer Pattern in action
 */
public class WeatherStationDemo {

    public static void main(String[] args) {
        System.out.println("=== Observer Pattern Demo - Weather Station ===\n");

        // Create subject
        WeatherStation weatherStation = new WeatherStation();

        // Create observers
        CurrentConditionsDisplay currentDisplay = new CurrentConditionsDisplay();
        StatisticsDisplay statsDisplay = new StatisticsDisplay();
        ForecastDisplay forecastDisplay = new ForecastDisplay();
        WeatherAlertSystem alertSystem = new WeatherAlertSystem();

        // Example 1: Subscribe observers
        System.out.println("--- Example 1: Subscribing Observers ---\n");
        weatherStation.attach(currentDisplay);
        weatherStation.attach(statsDisplay);
        weatherStation.attach(forecastDisplay);
        weatherStation.attach(alertSystem);

        // Example 2: First weather update
        System.out.println("\n--- Example 2: First Weather Update ---");
        weatherStation.setMeasurements(25.5f, 65.0f, 1013.0f);

        // Example 3: Second weather update
        System.out.println("\n--- Example 3: Second Weather Update ---");
        weatherStation.setMeasurements(28.0f, 70.0f, 1015.0f);

        // Example 4: Extreme weather
        System.out.println("\n--- Example 4: Extreme Weather Alert ---");
        weatherStation.setMeasurements(37.0f, 85.0f, 995.0f);

        // Example 5: Unsubscribe an observer
        System.out.println("\n--- Example 5: Unsubscribing Observer ---\n");
        weatherStation.detach(forecastDisplay);
        weatherStation.setMeasurements(22.0f, 60.0f, 1010.0f);

        System.out.println("\n✅ Demo completed!");
    }
}
