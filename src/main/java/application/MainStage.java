package application;


import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;


public class MainStage {

	
	 public MainStage(Stage primaryStage) {
	        primaryStage.setTitle("User System");

	        Button loginButton = new Button("Login");
	        Button registerButton = new Button("Register");

	        loginButton.setOnAction(e -> {
	            new LoginStage(primaryStage);
	            primaryStage.hide();
	        });

	        registerButton.setOnAction(e -> {
	            new RegisterStage(primaryStage);
	            primaryStage.hide();
	        });

	        VBox layout = new VBox(10, loginButton, registerButton);
	        Scene scene = new Scene(layout, 300, 200);

	        primaryStage.setScene(scene);
	    }
	}

