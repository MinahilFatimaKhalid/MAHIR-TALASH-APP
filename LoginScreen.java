package frontend;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class LoginScreen {

    public static Scene getScene() {
        // Main container with gradient background
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: linear-gradient(to bottom right, #667eea 0%, #764ba2 100%);");

        // Center VBox for login form
        VBox loginBox = new VBox(20);
        loginBox.setAlignment(Pos.CENTER);
        loginBox.setPadding(new Insets(40));
        loginBox.setMaxWidth(400);
        loginBox.setStyle(
                "-fx-background-color: white;" +
                        "-fx-background-radius: 15;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 15, 0, 0, 5);"
        );

        // Logo - Try to load image, fallback to emoji
        try {
            ImageView logo = new ImageView(new Image(
                    LoginScreen.class.getResourceAsStream("/resources/images/logo.png")
            ));
            logo.setFitWidth(80);
            logo.setFitHeight(80);
            logo.setPreserveRatio(true);
            loginBox.getChildren().add(logo);
        } catch (Exception e) {
            Label logoText = new Label("🛠️");
            logoText.setFont(Font.font("System", FontWeight.BOLD, 50));
            loginBox.getChildren().add(logoText);
        }

        // Title
        Label title = new Label("Service Management");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 26));
        title.setTextFill(Color.web("#667eea"));

        Label subtitle = new Label("Login to your account");
        subtitle.setFont(Font.font("Arial", 14));
        subtitle.setTextFill(Color.GRAY);

        // Email field with icon
        HBox emailBox = createStyledTextField("📧", "Email");
        TextField emailField = (TextField) emailBox.getChildren().get(1);

        // Password field with icon
        HBox passBox = createStyledPasswordField("🔒", "Password");
        PasswordField passField = (PasswordField) passBox.getChildren().get(1);

        // Login button
        Button loginBtn = createStyledButton("Login", "#667eea", "#764ba2");
        loginBtn.setOnAction(e -> {
            boolean ok = GUIState.loginPage.login(emailField.getText(), passField.getText());
            if (ok) {
                if (GUIState.loginPage.getCurrentCustomer() != null)
                    App.setScene(DashboardCustomer.getScene());
                else
                    App.setScene(DashboardWorker.getScene());
            } else {
                showStyledAlert("Error", "Invalid email or password!");
            }
        });

        // Register link
        HBox registerBox = new HBox(5);
        registerBox.setAlignment(Pos.CENTER);
        Label noAccount = new Label("Don't have an account?");
        noAccount.setTextFill(Color.GRAY);

        Hyperlink registerLink = new Hyperlink("Register here");
        registerLink.setStyle("-fx-text-fill: #667eea; -fx-font-weight: bold;");
        registerLink.setOnAction(e -> App.setScene(RegisterScreen.getScene()));

        registerBox.getChildren().addAll(noAccount, registerLink);

        // Add all to loginBox
        loginBox.getChildren().addAll(title, subtitle, emailBox, passBox, loginBtn, registerBox);

        root.setCenter(loginBox);
        return new Scene(root, 900, 650);
    }

    // Helper method - Styled TextField with icon
    private static HBox createStyledTextField(String icon, String prompt) {
        HBox box = new HBox(10);
        box.setAlignment(Pos.CENTER_LEFT);
        box.setPadding(new Insets(10));
        box.setStyle(
                "-fx-background-color: #f5f5f5;" +
                        "-fx-background-radius: 8;" +
                        "-fx-border-color: #e0e0e0;" +
                        "-fx-border-radius: 8;"
        );

        Label iconLabel = new Label(icon);
        iconLabel.setFont(Font.font(20));

        TextField field = new TextField();
        field.setPromptText(prompt);
        field.setStyle(
                "-fx-background-color: transparent;" +
                        "-fx-border-color: transparent;" +
                        "-fx-font-size: 14px;"
        );
        field.setPrefWidth(300);

        box.getChildren().addAll(iconLabel, field);
        return box;
    }

    // Helper method - Styled PasswordField with icon
    private static HBox createStyledPasswordField(String icon, String prompt) {
        HBox box = new HBox(10);
        box.setAlignment(Pos.CENTER_LEFT);
        box.setPadding(new Insets(10));
        box.setStyle(
                "-fx-background-color: #f5f5f5;" +
                        "-fx-background-radius: 8;" +
                        "-fx-border-color: #e0e0e0;" +
                        "-fx-border-radius: 8;"
        );

        Label iconLabel = new Label(icon);
        iconLabel.setFont(Font.font(20));

        PasswordField field = new PasswordField();
        field.setPromptText(prompt);
        field.setStyle(
                "-fx-background-color: transparent;" +
                        "-fx-border-color: transparent;" +
                        "-fx-font-size: 14px;"
        );
        field.setPrefWidth(300);

        box.getChildren().addAll(iconLabel, field);
        return box;
    }

    // Helper method - Styled Button
    private static Button createStyledButton(String text, String color1, String color2) {
        Button btn = new Button(text);
        btn.setPrefWidth(350);
        btn.setPrefHeight(45);
        btn.setStyle(
                "-fx-background-color: linear-gradient(to right, " + color1 + ", " + color2 + ");" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 16px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 8;" +
                        "-fx-cursor: hand;"
        );

        // Hover effect
        btn.setOnMouseEntered(e -> btn.setStyle(
                "-fx-background-color: linear-gradient(to right, " + color2 + ", " + color1 + ");" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 16px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 8;" +
                        "-fx-cursor: hand;" +
                        "-fx-scale-x: 1.02;" +
                        "-fx-scale-y: 1.02;"
        ));

        btn.setOnMouseExited(e -> btn.setStyle(
                "-fx-background-color: linear-gradient(to right, " + color1 + ", " + color2 + ");" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 16px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 8;" +
                        "-fx-cursor: hand;"
        ));

        return btn;
    }

    // Helper method - Styled Alert
    private static void showStyledAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}