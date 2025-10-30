package application;

import java.time.Instant;

/**
 * Represents the weather information for a location.
 */
public class WeatherData {

    private final double tempCelsius;
    private final int humidity;
    private final double windSpeed;
    private final String condition;
    private final String iconUrl;
    private final String location;
    private final Instant timestamp;

    /**
     * Constructor to create a WeatherData object.
     *
     * @param tempCelsius Temperature in Celsius
     * @param humidity Relative humidity in percentage
     * @param windSpeed Wind speed in m/s
     * @param condition Weather condition description
     * @param iconUrl URL for weather icon
     * @param location Name of the city/location
     * @param timestamp Timestamp of the data
     */
    public WeatherData(double tempCelsius, int humidity, double windSpeed,
                       String condition, String iconUrl, String location, Instant timestamp) {
        this.tempCelsius = tempCelsius;
        this.humidity = humidity;
        this.windSpeed = windSpeed;
        this.condition = condition;
        this.iconUrl = iconUrl;
        this.location = location;
        this.timestamp = timestamp;
    }

    // ------------------- GETTERS -------------------

    public double getTempCelsius() {
        return tempCelsius;
    }

    public int getHumidity() {
        return humidity;
    }

    public double getWindSpeed() {
        return windSpeed;
    }

    public String getCondition() {
        return condition;
    }

    public String getIconUrl() {
        return iconUrl;
    }

    public String getLocation() {
        return location;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    /**
     * Returns a formatted timestamp for display.
     */
    public String getFormattedTime() {
        return timestamp.toString(); // You can format with DateTimeFormatter if needed
    }
}
