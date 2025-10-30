package application;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import java.time.Instant;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;

public class WeatherUI {

    private final WeatherService service = new WeatherService();
    private WeatherData lastWeatherData;
    private final List<String> searchHistory = new ArrayList<>();

    private TextField cityField;
    private Button fetchButton;
    private Label locationLabel, tempLabel, conditionLabel, humidityLabel, windLabel, updatedLabel;
    private ImageView weatherIcon;
    private ComboBox<String> tempUnitBox;
    private ListView<String> historyList;

    public VBox createContent() {
        // ------------------- HEADER -------------------
        Label title = new Label("Weather Info App");
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 24));
        title.setTextFill(Color.DARKBLUE);

        Label dataSource = new Label("Data: OpenWeatherMap");
        dataSource.setFont(Font.font("Segoe UI", 12));
        dataSource.setTextFill(Color.DARKGRAY);

        HBox header = new HBox(10, title, new Region(), dataSource);
        HBox.setHgrow(header.getChildren().get(1), Priority.ALWAYS);
        header.setPadding(new Insets(10));
        header.setAlignment(Pos.CENTER_LEFT);
        header.setStyle("-fx-background-color: linear-gradient(to right, #00c6ff, #0072ff); -fx-background-radius: 12;");

        // ------------------- CITY INPUT & BUTTON -------------------
        cityField = new TextField();
        cityField.setPromptText("Enter city (e.g., Madrid)");
        cityField.setPrefWidth(200);

        fetchButton = new Button("Get Weather");
        fetchButton.setStyle("-fx-background-color: #FFAA00; -fx-text-fill: white;");
        fetchButton.setOnAction(e -> fetchWeather());

        tempUnitBox = new ComboBox<>();
        tempUnitBox.getItems().addAll("Celsius", "Fahrenheit");
        tempUnitBox.setValue("Celsius");
        tempUnitBox.setOnAction(e -> updateDisplayUnits());

        HBox inputRow = new HBox(10, new Label("City:"), cityField, fetchButton, new Label("Unit:"), tempUnitBox);
        inputRow.setAlignment(Pos.CENTER_LEFT);
        inputRow.setPadding(new Insets(10));

        // ------------------- WEATHER DISPLAY -------------------
        weatherIcon = new ImageView();
        weatherIcon.setFitWidth(100);
        weatherIcon.setFitHeight(100);

        locationLabel = new Label("-");
        locationLabel.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        locationLabel.setTextFill(Color.DARKRED);

        tempLabel = new Label("-");
        tempLabel.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        tempLabel.setTextFill(Color.DARKGREEN);

        conditionLabel = new Label("-");
        humidityLabel = new Label("-");
        windLabel = new Label("-");
        updatedLabel = new Label("-");

        VBox weatherInfo = new VBox(5, locationLabel, tempLabel, conditionLabel, humidityLabel, windLabel, updatedLabel);
        weatherInfo.setAlignment(Pos.CENTER_LEFT);

        HBox weatherRow = new HBox(15, weatherIcon, weatherInfo);
        weatherRow.setPadding(new Insets(10));
        weatherRow.setAlignment(Pos.CENTER_LEFT);
        weatherRow.setStyle("-fx-background-color: rgba(255,255,255,0.6); -fx-background-radius: 12;");

        // ------------------- SEARCH HISTORY -------------------
        historyList = new ListView<>();
        historyList.setPrefHeight(150);

        TitledPane historyPane = new TitledPane("Recent Searches", historyList);
        historyPane.setCollapsible(false);

        VBox content = new VBox(10, inputRow, weatherRow, historyPane);
        content.setPadding(new Insets(10));

        VBox root = new VBox(header, content);
        root.setSpacing(10);
        root.setPadding(new Insets(5));
        root.setStyle(getDynamicBackground());

        return root;
    }

    // ------------------- FETCH WEATHER -------------------
    private void fetchWeather() {
        String city = cityField.getText().trim();
        if (city.isEmpty()) {
            showError("Please enter a city.");
            return;
        }

        try {
            WeatherData data = service.getWeather(city);
            if (data != null) {
                lastWeatherData = data;
                searchHistory.add(city);
                updateDisplayUnits();
                updateHistoryList();
            } else {
                showError("Weather data not found.");
            }
        } catch (Exception e) {
            showError("Failed to fetch weather: " + e.getMessage());
        }
    }

    // ------------------- UPDATE DISPLAY UNITS -------------------
    private void updateDisplayUnits() {
        if (lastWeatherData == null) return;

        double temp = lastWeatherData.getTempCelsius();
        if ("Fahrenheit".equals(tempUnitBox.getValue())) {
            temp = temp * 9 / 5 + 32;
            tempLabel.setText(String.format("%.1f °F", temp));
        } else {
            tempLabel.setText(String.format("%.1f °C", temp));
        }

        locationLabel.setText(lastWeatherData.getLocation());
        conditionLabel.setText("Condition: " + lastWeatherData.getCondition());
        humidityLabel.setText("Humidity: " + lastWeatherData.getHumidity() + "%");
        windLabel.setText("Wind Speed: " + lastWeatherData.getWindSpeed() + " m/s");
        updatedLabel.setText("Updated: " + lastWeatherData.getFormattedTime());

        try {
            weatherIcon.setImage(new Image(lastWeatherData.getIconUrl()));
        } catch (Exception ignored) {}
    }

    // ------------------- UPDATE HISTORY -------------------
    private void updateHistoryList() {
        historyList.getItems().setAll(searchHistory);
    }

    // ------------------- ERROR ALERT -------------------
    private void showError(String msg) {
        Alert alert = new Alert(Alert.AlertType.ERROR, msg, ButtonType.OK);
        alert.setHeaderText("Error");
        alert.showAndWait();
    }

    // ------------------- DYNAMIC BACKGROUND -------------------
    private String getDynamicBackground() {
        int hour = Instant.now().atZone(ZoneId.systemDefault()).getHour();
        if (hour >= 5 && hour < 10) {
            return "-fx-background-color: linear-gradient(to bottom, #FFD194, #D1913C);"; // Morning
        } else if (hour >= 10 && hour < 17) {
            return "-fx-background-color: linear-gradient(to bottom, #00c6ff, #0072ff);"; // Day
        } else if (hour >= 17 && hour < 20) {
            return "-fx-background-color: linear-gradient(to bottom, #fbc2eb, #a6c1ee);"; // Evening
        } else {
            return "-fx-background-color: linear-gradient(to bottom, #232526, #414345);"; // Night
        }
    }
}
