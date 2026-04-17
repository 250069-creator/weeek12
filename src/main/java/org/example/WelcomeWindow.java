package org.example;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class WelcomeWindow {

    public WelcomeWindow(Stage stage, String username) {

        Label welcomeLabel = new Label("Welcome, " + username + "!");
        welcomeLabel.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        welcomeLabel.setTextFill(Color.web("#1e507c"));

        Label infoLabel = new Label("You have successfully logged in.");
        infoLabel.setFont(Font.font("Arial", 14));
        infoLabel.setTextFill(Color.GRAY);

        Button logoutBtn = new Button("Log Out");
        logoutBtn.setPrefWidth(200);

        VBox layout = new VBox(20);
        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(40));
        layout.getChildren().addAll(welcomeLabel, infoLabel, logoutBtn);

        logoutBtn.setOnAction(e -> new org.example.LoginWindow(stage));

        stage.setTitle("Welcome");
        stage.setScene(new Scene(layout, 400, 250));
        stage.show();
    }
}