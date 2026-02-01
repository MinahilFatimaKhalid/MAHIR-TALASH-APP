package frontend;

import backend.*;
import javafx.animation.*;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.effect.DropShadow;
import javafx.scene.effect.GaussianBlur;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.Stop;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.util.Duration;

public class RegisterScreen {

    public static Scene getScene() {
        StackPane root = new StackPane();

        Pane backgroundPane = createAnimatedBackground();

        ScrollPane scrollPane = new ScrollPane();
        scrollPane.setStyle("-fx-background: transparent; -fx-background-color: transparent;");
        scrollPane.setFitToWidth(true);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);

        VBox formBox = new VBox(22);
        formBox.setAlignment(Pos.TOP_CENTER);
        formBox.setPadding(new Insets(40));
        formBox.setMaxWidth(550);
        formBox.setStyle(
                "-fx-background-color: rgba(255, 255, 255, 0.12);" +
                        "-fx-background-radius: 25;" +
                        "-fx-border-color: rgba(255, 255, 255, 0.25);" +
                        "-fx-border-width: 2;" +
                        "-fx-border-radius: 25;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 30, 0, 0, 10);"
        );

        // Header
        VBox headerBox = new VBox(10);
        headerBox.setAlignment(Pos.CENTER);

        Label icon = new Label("✨");
        icon.setFont(Font.font(50));
        DropShadow glow = new DropShadow();
        glow.setColor(Color.web("#667eea"));
        glow.setRadius(25);
        icon.setEffect(glow);

        Label title = new Label("Create Account");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 34));
        title.setTextFill(Color.WHITE);
        title.setStyle("-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.5), 5, 0, 0, 2);");

        Label subtitle = new Label("Join our service community");
        subtitle.setFont(Font.font("Arial", 15));
        subtitle.setTextFill(Color.web("#E0E0E0"));

        headerBox.getChildren().addAll(icon, title, subtitle);

        // Name field
        VBox nameBox = createPremiumField("👤", "Full Name");
        TextField nameField = (TextField) ((HBox) nameBox.getChildren().get(0)).getChildren().get(1);

        // Email field
        VBox emailBox = createPremiumField("📧", "Email Address");
        TextField emailField = (TextField) ((HBox) emailBox.getChildren().get(0)).getChildren().get(1);

        // Password field
        HBox passHBox = new HBox(12);
        passHBox.setAlignment(Pos.CENTER_LEFT);
        passHBox.setPadding(new Insets(15, 20, 15, 20));
        passHBox.setMaxWidth(480);
        passHBox.setStyle(
                "-fx-background-color: rgba(255, 255, 255, 0.15);" +
                        "-fx-background-radius: 15;" +
                        "-fx-border-color: rgba(255, 255, 255, 0.25);" +
                        "-fx-border-radius: 15;" +
                        "-fx-border-width: 1.5;"
        );

        Label passIcon = new Label("🔐");
        passIcon.setFont(Font.font(22));
        passIcon.setTextFill(Color.WHITE);

        PasswordField passField = new PasswordField();
        passField.setPromptText("Password");
        passField.setStyle(
                "-fx-background-color: transparent;" +
                        "-fx-text-fill: white;" +
                        "-fx-prompt-text-fill: rgba(255, 255, 255, 0.5);" +
                        "-fx-font-size: 15px;"
        );
        passField.setPrefWidth(400);

        passHBox.getChildren().addAll(passIcon, passField);

        // Role selection
        Label roleLabel = new Label("Select Your Role");
        roleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        roleLabel.setTextFill(Color.WHITE);
        roleLabel.setPadding(new Insets(10, 0, 5, 0));

        HBox roleBox = new HBox(20);
        roleBox.setAlignment(Pos.CENTER);
        ToggleGroup roleGroup = new ToggleGroup();

        VBox customerCard = createRoleCard("👥", "Customer", "Book services easily", roleGroup);
        VBox workerCard = createRoleCard("👷", "Worker", "Provide professional services", roleGroup);

        roleBox.getChildren().addAll(customerCard, workerCard);

        // City dropdown
        Label cityLabel = new Label("🏙️ Select City");
        cityLabel.setFont(Font.font("Arial", FontWeight.BOLD, 15));
        cityLabel.setTextFill(Color.WHITE);
        cityLabel.setPadding(new Insets(5, 0, 5, 0));

        ChoiceBox<City> cityChoice = new ChoiceBox<>();
        cityChoice.getItems().addAll(City.values());
        cityChoice.setPrefWidth(480);
        styleChoiceBox(cityChoice);

        // Town dropdown
        Label townLabel = new Label("🏘️ Select Town");
        townLabel.setFont(Font.font("Arial", FontWeight.BOLD, 15));
        townLabel.setTextFill(Color.WHITE);
        townLabel.setPadding(new Insets(5, 0, 5, 0));

        ChoiceBox<String> townChoice = new ChoiceBox<>();
        townChoice.setPrefWidth(480);
        styleChoiceBox(townChoice);

        cityChoice.setOnAction(e -> {
            City selectedCity = cityChoice.getValue();
            townChoice.getItems().clear();
            if (selectedCity != null) {
                townChoice.getItems().addAll(selectedCity.getTowns());
                if (selectedCity.getTowns().length > 0) {
                    townChoice.setValue(selectedCity.getTowns()[0]);
                }
            }
        });

        // Service type for workers
        Label typeLabel = new Label("🔧 Service Type (For Workers Only)");
        typeLabel.setFont(Font.font("Arial", FontWeight.BOLD, 15));
        typeLabel.setTextFill(Color.WHITE);
        typeLabel.setPadding(new Insets(5, 0, 5, 0));

        ChoiceBox<ServiceType> typeChoice = new ChoiceBox<>();
        typeChoice.getItems().addAll(ServiceType.values());
        typeChoice.setPrefWidth(480);
        styleChoiceBox(typeChoice);

        // Register button
        Button registerBtn = new Button("Create Account");
        registerBtn.setPrefWidth(480);
        registerBtn.setPrefHeight(50);
        registerBtn.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        registerBtn.setTextFill(Color.WHITE);
        registerBtn.setStyle(
                "-fx-background-color: linear-gradient(to right, #667eea, #764ba2);" +
                        "-fx-background-radius: 15;" +
                        "-fx-cursor: hand;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 12, 0, 0, 6);"
        );

        registerBtn.setOnMouseEntered(e -> {
            ScaleTransition scale = new ScaleTransition(Duration.millis(200), registerBtn);
            scale.setToX(1.03);
            scale.setToY(1.03);
            scale.play();
        });

        registerBtn.setOnMouseExited(e -> {
            ScaleTransition scale = new ScaleTransition(Duration.millis(200), registerBtn);
            scale.setToX(1.0);
            scale.setToY(1.0);
            scale.play();
        });

        registerBtn.setOnAction(e -> {
            String name = nameField.getText().trim();
            String email = emailField.getText().trim();
            String password = passField.getText().trim();

            Toggle selectedRole = roleGroup.getSelectedToggle();
            if (selectedRole == null) {
                showPremiumAlert("Please select a role", "Choose whether you're a Customer or Worker", Alert.AlertType.WARNING);
                return;
            }

            String role = (String) selectedRole.getUserData();
            City city = cityChoice.getValue();
            String town = townChoice.getValue();

            if (name.isEmpty() || email.isEmpty() || password.isEmpty() ||
                    city == null || town == null) {
                showPremiumAlert("Incomplete Form", "Please fill all required fields!", Alert.AlertType.WARNING);
                return;
            }

            if (role.equals("Customer")) {
                Customer c = new Customer(name, email, password, "Address", city, town);
                GUIState.dataManager.addCustomer(c);
            } else {
                ServiceType type = typeChoice.getValue();
                if (type == null) {
                    showPremiumAlert("Service Type Required", "Please select your service type", Alert.AlertType.WARNING);
                    return;
                }
                ServiceWorker w = new ServiceWorker(name, email, password, "Address", city, town,
                        type, 500, 1);
                GUIState.dataManager.addWorker(w);
            }

            showPremiumAlert("Success! 🎉",
                    "Account created successfully!\nYou can now login with your credentials.",
                    Alert.AlertType.INFORMATION);

            App.setScene(LoginScreen.getScene());
        });

        // Back to login
        HBox backBox = new HBox(8);
        backBox.setAlignment(Pos.CENTER);
        backBox.setPadding(new Insets(10, 0, 0, 0));

        Label haveAccount = new Label("Already have an account?");
        haveAccount.setTextFill(Color.WHITE);
        haveAccount.setFont(Font.font("Arial", 14));

        Hyperlink loginLink = new Hyperlink("Login");
        loginLink.setTextFill(Color.web("#A8C5FF"));
        loginLink.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        loginLink.setUnderline(false);
        loginLink.setOnAction(e -> App.setScene(LoginScreen.getScene()));

        backBox.getChildren().addAll(haveAccount, loginLink);

        formBox.getChildren().addAll(
                headerBox, nameBox, emailBox, passHBox,
                roleLabel, roleBox,
                cityLabel, cityChoice,
                townLabel, townChoice,
                typeLabel, typeChoice,
                registerBtn, backBox
        );

        scrollPane.setContent(formBox);

        FadeTransition fadeIn = new FadeTransition(Duration.millis(600), formBox);
        fadeIn.setFromValue(0.0);
        fadeIn.setToValue(1.0);
        fadeIn.play();

        root.getChildren().addAll(backgroundPane, scrollPane);
        return new Scene(root, 1000, 750);
    }

    private static Pane createAnimatedBackground() {
        Pane pane = new Pane();
        Rectangle bg = new Rectangle(1000, 750);
        LinearGradient gradient = new LinearGradient(
                0, 0, 1, 1, true, CycleMethod.NO_CYCLE,
                new Stop(0, Color.web("#667eea")),
                new Stop(0.5, Color.web("#764ba2")),
                new Stop(1, Color.web("#f093fb"))
        );
        bg.setFill(gradient);

        Circle c1 = createCircle(120, 100, 160, Color.web("#ffffff", 0.1));
        Circle c2 = createCircle(850, 550, 200, Color.web("#ffffff", 0.08));
        Circle c3 = createCircle(250, 650, 130, Color.web("#ffffff", 0.12));

        pane.getChildren().addAll(bg, c1, c2, c3);
        return pane;
    }

    private static Circle createCircle(double x, double y, double r, Color c) {
        Circle circle = new Circle(x, y, r);
        circle.setFill(c);
        circle.setEffect(new GaussianBlur(25));

        TranslateTransition trans = new TranslateTransition(Duration.seconds(7), circle);
        trans.setByY(60);
        trans.setCycleCount(TranslateTransition.INDEFINITE);
        trans.setAutoReverse(true);
        trans.play();

        return circle;
    }

    private static VBox createPremiumField(String icon, String prompt) {
        VBox box = new VBox(0);
        HBox inputBox = new HBox(12);
        inputBox.setAlignment(Pos.CENTER_LEFT);
        inputBox.setPadding(new Insets(15, 20, 15, 20));
        inputBox.setMaxWidth(480);
        inputBox.setStyle(
                "-fx-background-color: rgba(255, 255, 255, 0.15);" +
                        "-fx-background-radius: 15;" +
                        "-fx-border-color: rgba(255, 255, 255, 0.25);" +
                        "-fx-border-radius: 15;" +
                        "-fx-border-width: 1.5;"
        );

        Label iconLabel = new Label(icon);
        iconLabel.setFont(Font.font(22));
        iconLabel.setTextFill(Color.WHITE);

        TextField field = new TextField();
        field.setPromptText(prompt);
        field.setStyle(
                "-fx-background-color: transparent;" +
                        "-fx-text-fill: white;" +
                        "-fx-prompt-text-fill: rgba(255, 255, 255, 0.5);" +
                        "-fx-font-size: 15px;"
        );
        field.setPrefWidth(400);

        inputBox.getChildren().addAll(iconLabel, field);
        box.getChildren().add(inputBox);
        return box;
    }

    private static VBox createRoleCard(String icon, String role, String desc, ToggleGroup group) {
        VBox card = new VBox(12);
        card.setAlignment(Pos.CENTER);
        card.setPadding(new Insets(25));
        card.setPrefSize(220, 150);
        card.setStyle(
                "-fx-background-color: rgba(255, 255, 255, 0.15);" +
                        "-fx-background-radius: 18;" +
                        "-fx-border-color: rgba(255, 255, 255, 0.25);" +
                        "-fx-border-radius: 18;" +
                        "-fx-border-width: 2;" +
                        "-fx-cursor: hand;"
        );

        Label iconLabel = new Label(icon);
        iconLabel.setFont(Font.font(45));

        Label roleLabel = new Label(role);
        roleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        roleLabel.setTextFill(Color.WHITE);

        Label descLabel = new Label(desc);
        descLabel.setFont(Font.font("Arial", 12));
        descLabel.setTextFill(Color.web("#E0E0E0"));
        descLabel.setWrapText(true);
        descLabel.setMaxWidth(180);

        RadioButton radio = new RadioButton();
        radio.setToggleGroup(group);
        radio.setUserData(role);

        card.getChildren().addAll(iconLabel, roleLabel, descLabel, radio);

        card.setOnMouseClicked(e -> radio.setSelected(true));

        radio.selectedProperty().addListener((obs, was, is) -> {
            if (is) {
                card.setStyle(
                        "-fx-background-color: rgba(102, 126, 234, 0.4);" +
                                "-fx-background-radius: 18;" +
                                "-fx-border-color: rgba(102, 126, 234, 0.8);" +
                                "-fx-border-radius: 18;" +
                                "-fx-border-width: 2;" +
                                "-fx-cursor: hand;" +
                                "-fx-effect: dropshadow(gaussian, rgba(102, 126, 234, 0.6), 15, 0, 0, 5);"
                );
            } else {
                card.setStyle(
                        "-fx-background-color: rgba(255, 255, 255, 0.15);" +
                                "-fx-background-radius: 18;" +
                                "-fx-border-color: rgba(255, 255, 255, 0.25);" +
                                "-fx-border-radius: 18;" +
                                "-fx-border-width: 2;" +
                                "-fx-cursor: hand;"
                );
            }
        });

        return card;
    }

    private static void styleChoiceBox(ChoiceBox<?> choice) {
        choice.setStyle(
                "-fx-background-color: rgba(255, 255, 255, 0.15);" +
                        "-fx-border-color: rgba(255, 255, 255, 0.25);" +
                        "-fx-border-radius: 12;" +
                        "-fx-background-radius: 12;" +
                        "-fx-font-size: 14px;" +
                        "-fx-text-fill: white;"
        );
    }

    private static void showPremiumAlert(String title, String message, Alert.AlertType type) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);

        DialogPane dialogPane = alert.getDialogPane();
        dialogPane.setStyle(
                "-fx-background-color: linear-gradient(to bottom right, #667eea, #764ba2);" +
                        "-fx-font-family: Arial;"
        );

        alert.showAndWait();
    }
}