package structural.adapter;

/**
 * Adapter Pattern - Temperature Sensor Example
 * 
 * Demonstrates adapting temperature sensors with different units
 */

// ============================================================================
// TARGET INTERFACE
// ============================================================================

/**
 * Target interface - Our application expects temperature in Celsius
 */
interface TemperatureSensor {
    double getTemperatureInCelsius();

    String getSensorInfo();
}

// ============================================================================
// ADAPTEES
// ============================================================================

/**
 * Adaptee 1 - Fahrenheit Sensor (Legacy sensor)
 */
class FahrenheitSensor {
    private String location;

    public FahrenheitSensor(String location) {
        this.location = location;
    }

    public double readTemperature() {
        // Simulate reading temperature in Fahrenheit
        return 68.0 + (Math.random() * 20); // Random temp between 68-88°F
    }

    public String getLocation() {
        return location;
    }
}

/**
 * Adaptee 2 - Kelvin Sensor (Scientific sensor)
 */
class KelvinSensor {
    private String sensorId;

    public KelvinSensor(String sensorId) {
        this.sensorId = sensorId;
    }

    public double measureTemperature() {
        // Simulate reading temperature in Kelvin
        return 293.15 + (Math.random() * 10); // Random temp around 293-303K
    }

    public String getId() {
        return sensorId;
    }
}

// ============================================================================
// ADAPTERS
// ============================================================================

/**
 * Adapter 1 - Fahrenheit to Celsius Adapter
 */
class FahrenheitToCelsiusAdapter implements TemperatureSensor {
    private FahrenheitSensor fahrenheitSensor;

    public FahrenheitToCelsiusAdapter(FahrenheitSensor sensor) {
        this.fahrenheitSensor = sensor;
    }

    @Override
    public double getTemperatureInCelsius() {
        double fahrenheit = fahrenheitSensor.readTemperature();
        // Convert Fahrenheit to Celsius: (F - 32) × 5/9
        double celsius = (fahrenheit - 32) * 5.0 / 9.0;
        return Math.round(celsius * 100.0) / 100.0; // Round to 2 decimal places
    }

    @Override
    public String getSensorInfo() {
        return "Fahrenheit Sensor at " + fahrenheitSensor.getLocation();
    }
}

/**
 * Adapter 2 - Kelvin to Celsius Adapter
 */
class KelvinToCelsiusAdapter implements TemperatureSensor {
    private KelvinSensor kelvinSensor;

    public KelvinToCelsiusAdapter(KelvinSensor sensor) {
        this.kelvinSensor = sensor;
    }

    @Override
    public double getTemperatureInCelsius() {
        double kelvin = kelvinSensor.measureTemperature();
        // Convert Kelvin to Celsius: K - 273.15
        double celsius = kelvin - 273.15;
        return Math.round(celsius * 100.0) / 100.0; // Round to 2 decimal places
    }

    @Override
    public String getSensorInfo() {
        return "Kelvin Sensor ID: " + kelvinSensor.getId();
    }
}

/**
 * Concrete implementation - Native Celsius Sensor
 */
class CelsiusSensor implements TemperatureSensor {
    private String name;

    public CelsiusSensor(String name) {
        this.name = name;
    }

    @Override
    public double getTemperatureInCelsius() {
        // Simulate reading temperature in Celsius
        return 20.0 + (Math.random() * 10); // Random temp between 20-30°C
    }

    @Override
    public String getSensorInfo() {
        return "Celsius Sensor: " + name;
    }
}

// ============================================================================
// CLIENT
// ============================================================================

/**
 * Client - Weather Monitoring System
 */
class WeatherMonitoringSystem {

    public void displayTemperature(TemperatureSensor sensor) {
        double temp = sensor.getTemperatureInCelsius();
        String info = sensor.getSensorInfo();

        System.out.println("🌡️  " + info);
        System.out.println("   Temperature: " + temp + "°C");
        System.out.println("   Status: " + getTemperatureStatus(temp));
    }

    private String getTemperatureStatus(double celsius) {
        if (celsius < 0)
            return "❄️ Freezing";
        else if (celsius < 10)
            return "🥶 Cold";
        else if (celsius < 20)
            return "😊 Cool";
        else if (celsius < 30)
            return "☀️ Warm";
        else
            return "🔥 Hot";
    }

    public void displayAverageTemperature(TemperatureSensor[] sensors) {
        System.out.println("\n📊 Average Temperature Report:");

        double sum = 0;
        for (TemperatureSensor sensor : sensors) {
            double temp = sensor.getTemperatureInCelsius();
            sum += temp;
            System.out.println("   • " + sensor.getSensorInfo() +
                    ": " + temp + "°C");
        }

        double average = sum / sensors.length;
        System.out.println("   " + "-".repeat(50));
        System.out.println("   Average: " +
                String.format("%.2f", average) + "°C");
    }
}

// ============================================================================
// DEMO
// ============================================================================

public class TemperatureAdapterDemo {

    public static void main(String[] args) {
        System.out.println("=== Adapter Pattern Demo - Temperature Sensors ===\n");
        System.out.println("🌡️  Weather Monitoring System\n");

        WeatherMonitoringSystem monitor = new WeatherMonitoringSystem();

        // Example 1: Native Celsius sensor
        System.out.println("--- Example 1: Native Celsius Sensor ---");
        TemperatureSensor celsiusSensor = new CelsiusSensor("Indoor Sensor");
        monitor.displayTemperature(celsiusSensor);

        // Example 2: Fahrenheit sensor (adapted)
        System.out.println("\n--- Example 2: Fahrenheit Sensor (Adapted) ---");
        FahrenheitSensor fahrenheitSensor = new FahrenheitSensor("Outdoor Patio");
        TemperatureSensor fahrenheitAdapter = new FahrenheitToCelsiusAdapter(fahrenheitSensor);
        monitor.displayTemperature(fahrenheitAdapter);

        // Example 3: Kelvin sensor (adapted)
        System.out.println("\n--- Example 3: Kelvin Sensor (Adapted) ---");
        KelvinSensor kelvinSensor = new KelvinSensor("LAB-001");
        TemperatureSensor kelvinAdapter = new KelvinToCelsiusAdapter(kelvinSensor);
        monitor.displayTemperature(kelvinAdapter);

        // Example 4: Multiple sensors with different units
        System.out.println("\n--- Example 4: Multi-Sensor Network ---");

        TemperatureSensor[] sensors = {
                new CelsiusSensor("Living Room"),
                new FahrenheitToCelsiusAdapter(new FahrenheitSensor("Garage")),
                new KelvinToCelsiusAdapter(new KelvinSensor("LAB-002")),
                new CelsiusSensor("Bedroom"),
                new FahrenheitToCelsiusAdapter(new FahrenheitSensor("Garden"))
        };

        monitor.displayAverageTemperature(sensors);

        // Example 5: Real-time monitoring
        System.out.println("\n--- Example 5: Real-Time Monitoring ---");
        System.out.println("Reading temperatures every second...\n");

        TemperatureSensor[] realtimeSensors = {
                new CelsiusSensor("Sensor-A"),
                new FahrenheitToCelsiusAdapter(new FahrenheitSensor("Sensor-B")),
                new KelvinToCelsiusAdapter(new KelvinSensor("Sensor-C"))
        };

        for (int i = 0; i < 3; i++) {
            System.out.println("Reading #" + (i + 1) + ":");
            for (TemperatureSensor sensor : realtimeSensors) {
                System.out.println("  " + sensor.getSensorInfo() +
                        ": " + sensor.getTemperatureInCelsius() + "°C");
            }
            System.out.println();

            // Simulate delay
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        System.out.println("✅ Demo completed!");
        System.out.println("\n💡 Key Takeaway:");
        System.out.println("   The Adapter pattern allows our monitoring system to work");
        System.out.println("   with sensors using different temperature units (Fahrenheit,");
        System.out.println("   Kelvin) by converting them to our standard unit (Celsius).");
        System.out.println("   The system doesn't need to know about different units!");
    }
}
