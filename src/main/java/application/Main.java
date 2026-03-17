package application;
	
import javafx.application.Application;
import javafx.stage.Stage;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class Main extends Application {

    private static final String CSV_FILE = "users.csv";

    @Override
    public void start(Stage primaryStage) {
        ensureCsvExists();
        MainStage mainStage = new MainStage(primaryStage);
        primaryStage.show();
    }

    private void ensureCsvExists() {
        File csvFile = new File(CSV_FILE);
        if (!csvFile.exists()) {
            try (FileWriter writer = new FileWriter(csvFile)) {
                writer.write("First Name,Last Name,Email,Password,Profile Picture Path\n");
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
