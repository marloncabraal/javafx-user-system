package application;

import java.nio.file.Files;
import java.nio.file.Paths;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class ProfileStage {

	public void loadProfile(Stage primaryStage, String fName, String lName, String email, String path) {
        Stage stage = new Stage();
        stage.setTitle("Profile");

        VBox layout = new VBox(10);
        layout.setStyle("-fx-padding: 20;");

        Label nameLabel = new Label("Full Name: " +fName + " " + lName);
        Label emailLabel = new Label("Email: " +email);

        ImageView swiftImageView = null;

        try {
            String imagePath = "file:///" + path.replace("\\", "/"); 
            System.out.println("Processed image path: " + imagePath);
            
            if (Files.exists(Paths.get(path))) {
                Image swiftImage = new Image(imagePath); 
                swiftImageView = new ImageView(swiftImage);
                swiftImageView.setFitHeight(100);
                swiftImageView.setFitWidth(100);
                System.out.println("Image loaded successfully from: " + imagePath);
            } else {
                System.out.println("File does not exist at: " + path);
            }
        } catch (Exception e) {
            System.out.println("Failed to load image from: " + path);
            e.printStackTrace();
        }

        if (swiftImageView == null) {
            swiftImageView = new ImageView(); 
            Label errorLabel = new Label("Image could not be loaded.");
            layout.getChildren().add(errorLabel);
        }

        Button backButton = new Button("Back");
        backButton.setOnAction(e -> {
            primaryStage.show(); 
            stage.close(); 
        });

        layout.getChildren().addAll(nameLabel, emailLabel, swiftImageView, backButton);

        stage.setScene(new Scene(layout, 300, 200));
        stage.show();
    }
}
