package application;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Main class that launches the Weather Information App using JavaFX.
 */
public class WeatherApp extends Application {

    @Override
    public void start(Stage primaryStage) {
        try {
            // Create the main GUI content
            WeatherUI weatherUI = new WeatherUI();
            
            // Set the scene with preferred dimensions
            Scene scene = new Scene(weatherUI.createContent(), 820, 520);
            scene.getStylesheets().add(getClass().getResource("application.css").toExternalForm());

            
            // Set stage properties
            primaryStage.setTitle("Weather Information App");
            primaryStage.setScene(scene);
            primaryStage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Entry point for the JavaFX application.
     */
    public static void main(String[] args) {
        launch(args);
    }
}

	

