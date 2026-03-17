package application;


import java.io.File;
import java.io.IOException;

import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;


public class RegisterStage {

	
	 public RegisterStage(Stage primaryStage) {
	        Stage stage = new Stage();
	        stage.setTitle("Register");
	        
	        VBox layout = new VBox(10);
	        layout.setStyle("-fx-padding: 40;");

	        GridPane grid = new GridPane();
	        TextField firstNameField = new TextField();
	        TextField lastNameField = new TextField();
	        TextField emailField = new TextField();
	        PasswordField passwordField = new PasswordField();
	        Button fileChooserButton = new Button("Choose Profile Picture");
	        Label selectedFileLabel = new Label("No file selected");
	        Button registerButton = new Button("Register");
	        Button backButton = new Button("Back");

	        fileChooserButton.setOnAction(e -> {
	            FileChooser fileChooser = new FileChooser();
	            fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg"));
	            File selectedFile = fileChooser.showOpenDialog(stage);
	            if (selectedFile != null) {
	                selectedFileLabel.setText(selectedFile.getAbsolutePath());
	            }
	        });

	        registerButton.setOnAction(e -> {
	            String email = emailField.getText();
	            try {
	                if (CSVFunctions.emailExists(email)) {
	                    showAlert(Alert.AlertType.ERROR, "Email already registered!");
	                } else {
	                    String[] row = {
	                        firstNameField.getText(),
	                        lastNameField.getText(),
	                        email,
	                        passwordField.getText(),
	                        selectedFileLabel.getText()
	                    };
	                    CSVFunctions.writeCsvRow(row);
	                    showAlert(Alert.AlertType.INFORMATION, "Registration successful!");
	                    new LoginStage(primaryStage);
	                    stage.close();
	                }
	            } catch (IOException ex) {
	                ex.printStackTrace();
	            }
	        });

	        grid.addRow(0, new Label("First Name:"), firstNameField);
	        grid.addRow(1, new Label("Last Name:"), lastNameField);
	        grid.addRow(2, new Label("Email:"), emailField);
	        grid.addRow(3, new Label("Password:"), passwordField);
	        grid.addRow(4, fileChooserButton, selectedFileLabel);
	        grid.addRow(5, registerButton, backButton);
	        
	        backButton.setOnAction(e -> {
	            primaryStage.show(); 
	            stage.close(); 
	        });
	        

	        stage.setScene(new Scene(grid, 400, 300));
	        stage.show();
	    }

	    private void showAlert(Alert.AlertType type, String message) {
	        Alert alert = new Alert(type);
	        alert.setContentText(message);
	        alert.showAndWait();
	    }
	}

