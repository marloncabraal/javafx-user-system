package application;



import java.io.IOException;

import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;



public class LoginStage {

	
	public LoginStage(Stage primaryStage) {
        Stage stage = new Stage();
        stage.setTitle("Login");

        // Create the UI components
        GridPane grid = new GridPane();
        TextField emailField = new TextField();
        PasswordField passwordField = new PasswordField();
        Button loginButton = new Button("Login");
        Button backButton = new Button("Back");

        // Login button action
        loginButton.setOnAction(e -> {
            String email = emailField.getText();
            String password = passwordField.getText();
            
            if (email.isEmpty() || password.isEmpty()) {
                // Show alert if any field is empty
                showAlert(Alert.AlertType.WARNING, "Please enter the username and the password in the fields");
                return;
            }
            else {
            try {
                if (validateCredentials(email, password)) {
                    String[] userData = getUserData(email);
                    if (userData != null) {
                        String fName = userData[0];
                        String lName = userData[1];
                        String path = userData[4];
                        
                        ProfileStage profileStage = new ProfileStage();
                         profileStage.loadProfile(primaryStage, fName, lName, email, path); // Open profile stage
                        stage.close(); // Close LoginStage
                    }
                } else {
                    showAlert(Alert.AlertType.ERROR, "Invalid credentials!");
                }
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        }});
        
        // Back button action
        backButton.setOnAction(e -> {
            primaryStage.show(); // Show MainStage
            stage.close(); // Close LoginStage
        });

        // Add components to grid
        grid.addRow(0, new Label("Email:"), emailField);
        grid.addRow(1, new Label("Password:"), passwordField);
        grid.addRow(2, loginButton, backButton);

        stage.setScene(new Scene(grid, 300, 200));
        stage.show();
    }

    private boolean validateCredentials(String email, String password) throws IOException {
        // Check if the email and password match a record in the CSV file
        for (String[] row : CSVFunctions.readCsv()) {
            if (row[2].equals(email) && row[3].equals(password)) {
                return true;
            }
        }
        return false;
    }

    private String[] getUserData(String email) throws IOException {
        // Retrieve user data based on email
        for (String[] row : CSVFunctions.readCsv()) {
            if (row[2].equals(email)) {
                return row;
            }
        }
        return null;
    }

    private void showAlert(Alert.AlertType type, String message) {
        Alert alert = new Alert(type);
        alert.setContentText(message);
        alert.showAndWait();
    }
}