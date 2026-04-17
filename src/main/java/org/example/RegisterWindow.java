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

public class RegisterWindow {

    public RegisterWindow(Stage stage) {

        Label title = new Label("Register");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 22));

        TextField usernameField = new TextField();
        usernameField.setPromptText("Enter username");

        TextField emailField = new TextField();
        emailField.setPromptText("Enter email");

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Enter password");

        PasswordField confirmField = new PasswordField();
        confirmField.setPromptText("Confirm password");

        Label msgLabel = new Label("");
        msgLabel.setTextFill(Color.RED);

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(12);
        grid.setAlignment(Pos.CENTER);

        grid.add(new Label("Username:"),         0, 0);
        grid.add(usernameField,                  1, 0);
        grid.add(new Label("Email:"),            0, 1);
        grid.add(emailField,                     1, 1);
        grid.add(new Label("Password:"),         0, 2);
        grid.add(passwordField,                  1, 2);
        grid.add(new Label("Confirm Password:"), 0, 3);
        grid.add(confirmField,                   1, 3);

        Button registerBtn = new Button("Register");
        registerBtn.setPrefWidth(200);

        Button backBtn = new Button("Back to Login");
        backBtn.setPrefWidth(200);

        VBox layout = new VBox(15);
        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(30));
        layout.getChildren().addAll(title, grid, msgLabel, registerBtn, backBtn);


        registerBtn.setOnAction(e -> {
            String username = usernameField.getText().trim();
            String email    = emailField.getText().trim();
            String password = passwordField.getText().trim();
            String confirm  = confirmField.getText().trim();

            if (username.isEmpty() || email.isEmpty() || password.isEmpty() || confirm.isEmpty()) {
                msgLabel.setText("Please fill in all fields.");
                return;
            }
            if (!password.equals(confirm)) {
                msgLabel.setText("Passwords do not match.");
                return;
            }
            if (UserManager.usernameExists(username)) {
                msgLabel.setText("Username already exists.");
                return;
            }
            if (UserManager.emailExists(email)) {
                msgLabel.setText("Email already registered.");
                return;
            }

            UserManager.saveUser(username, password, email);
            msgLabel.setTextFill(Color.GREEN);
            msgLabel.setText("Account created! Redirecting...");

        });

        backBtn.setOnAction(e -> new org.example.LoginWindow(stage));

        stage.setTitle("Register");
        stage.setScene(new Scene(layout, 420, 380));
        stage.show();
    }
}