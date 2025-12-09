package application;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.Region;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("Group04GUI.fxml"));
            Parent root = loader.load();

            Scene scene = new Scene(root, 960, 540);
            scene.getStylesheets().add(getClass().getResource("application.css").toExternalForm());

            primaryStage.setTitle("Local Greengrocer Application");
            primaryStage.setScene(scene);

            // Add a listener for the maximize event
            primaryStage.maximizedProperty().addListener((observable, oldValue, newValue) -> {
                if (newValue) {
                    // Adjust scene and nodes for maximized state
                    double screenWidth = primaryStage.getWidth();
                    double screenHeight = primaryStage.getHeight();

                    // Update your scene and nodes size accordingly
                    if (root instanceof Region) {
                        ((Region) root).setPrefSize(screenWidth, screenHeight);
                    }
                }
            });

            primaryStage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
