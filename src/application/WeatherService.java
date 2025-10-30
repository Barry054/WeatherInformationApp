package application;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.Instant;

import org.json.JSONObject;

public class WeatherService {

    private static final String API_KEY = "fc26e6f53dcd0cccaf799636b7a5943b";

    public WeatherData getWeather(String city) {
        try {
            // Encode city name to handle spaces and special characters
            String encodedCity = URLEncoder.encode(city, StandardCharsets.UTF_8);
            String apiUrl = "https://api.openweathermap.org/data/2.5/weather?q=" 
                            + encodedCity + "&appid=" + API_KEY + "&units=metric";

            HttpURLConnection conn = (HttpURLConnection) new URL(apiUrl).openConnection();
            conn.setRequestMethod("GET");

            BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            StringBuilder response = new StringBuilder();
            reader.lines().forEach(response::append);
            reader.close();

            JSONObject obj = new JSONObject(response.toString());

            double temp = obj.getJSONObject("main").getDouble("temp");
            int humidity = obj.getJSONObject("main").getInt("humidity");
            double windSpeed = obj.getJSONObject("wind").getDouble("speed");
            String condition = obj.getJSONArray("weather").getJSONObject(0).getString("main");
            String icon = obj.getJSONArray("weather").getJSONObject(0).getString("icon");
            String iconUrl = "https://openweathermap.org/img/wn/" + icon + "@2x.png";
            String location = obj.getString("name");
            long timestamp = obj.getLong("dt");
            Instant time = Instant.ofEpochSecond(timestamp);

           return new WeatherData(temp, humidity, windSpeed, condition, iconUrl, location, time);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
