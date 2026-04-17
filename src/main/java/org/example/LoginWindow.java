package org.example;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class LoginWindow {

    public LoginWindow(Stage stage) {

        Label title = new Label("Login");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 22));

        TextField usernameField = new TextField();
        usernameField.setPromptText("Enter username");

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Enter password");

        Label msgLabel = new Label("");
        msgLabel.setTextFill(Color.RED);

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(12);
        grid.setAlignment(Pos.CENTER);

        grid.add(new Label("Username:"), 0, 0);
        grid.add(usernameField, 1, 0);
        grid.add(new Label("Password:"), 0, 1);
        grid.add(passwordField, 1, 1);

        Button loginBtn = new Button("Log In");
        loginBtn.setPrefWidth(200);

        Button registerBtn = new Button("Register");
        registerBtn.setPrefWidth(200);

        VBox layout = new VBox(15);
        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(30));
        layout.getChildren().addAll(title, grid, msgLabel, loginBtn, registerBtn);

        loginBtn.setOnAction(e -> {
            String username = usernameField.getText().trim();
            String password = passwordField.getText().trim();

            if (username.isEmpty() || password.isEmpty()) {
                msgLabel.setText("Please fill in all fields.");
                return;
            }

            if (UserManager.login(username, password)) {
                new WelcomeWindow(stage, username);
            } else {
                msgLabel.setText("Incorrect username or password.");
            }
        });

        registerBtn.setOnAction(e -> new RegisterWindow(stage));

        stage.setTitle("Login");
        stage.setScene(new Scene(layout, 400, 300));
        stage.show();
    }
}