package frontend;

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

public class DashboardCustomer {

    public static Scene getScene() {
        StackPane root = new StackPane();

        Pane backgroundPane = createAnimatedBackground();

        BorderPane mainPane = new BorderPane();
        mainPane.setStyle("-fx-background-color: transparent;");

        HBox topBar = createPremiumTopBar();

        VBox centerBox = new VBox(40);
        centerBox.setAlignment(Pos.CENTER);
        centerBox.setPadding(new Insets(60, 40, 60, 40));

        Label welcomeText = new Label("What would you like to do today?");
        welcomeText.setFont(Font.font("Arial", FontWeight.BOLD, 32));
        welcomeText.setTextFill(Color.WHITE);
        welcomeText.setStyle("-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.5), 8, 0, 0, 3);");

        HBox cardsBox = new HBox(35);
        cardsBox.setAlignment(Pos.CENTER);

        VBox card1 = createServiceCard(
                "➕", "Create Request",
                "Book a new service from professionals",
                "#667eea", "#764ba2",
                e -> {
                    FadeTransition fade = new FadeTransition(Duration.millis(200), centerBox);
                    fade.setFromValue(1.0);
                    fade.setToValue(0.0);
                    fade.setOnFinished(ev -> App.setScene(CreateRequestScreen.getScene()));
                    fade.play();
                }
        );

        VBox card2 = createServiceCard(
                "📋", "My Requests",
                "View and manage your bookings",
                "#f093fb", "#f5576c",
                e -> {
                    FadeTransition fade = new FadeTransition(Duration.millis(200), centerBox);
                    fade.setFromValue(1.0);
                    fade.setToValue(0.0);
                    fade.setOnFinished(ev -> App.setScene(ViewRequestsScreen.getScene()));
                    fade.play();
                }
        );

        cardsBox.getChildren().addAll(card1, card2);
        centerBox.getChildren().addAll(welcomeText, cardsBox);

        mainPane.setTop(topBar);
        mainPane.setCenter(centerBox);

        root.getChildren().addAll(backgroundPane, mainPane);

        FadeTransition fadeIn = new FadeTransition(Duration.millis(600), mainPane);
        fadeIn.setFromValue(0.0);
        fadeIn.setToValue(1.0);
        fadeIn.play();

        return new Scene(root, 1000, 700);
    }

    private static Pane createAnimatedBackground() {
        Pane pane = new Pane();
        Rectangle bg = new Rectangle(1000, 700);
        LinearGradient gradient = new LinearGradient(
                0, 0, 1, 1, true, CycleMethod.NO_CYCLE,
                new Stop(0, Color.web("#667eea")),
                new Stop(0.5, Color.web("#764ba2")),
                new Stop(1, Color.web("#f093fb"))
        );
        bg.setFill(gradient);

        Circle c1 = createCircle(150, 120, 180, Color.web("#ffffff", 0.12));
        Circle c2 = createCircle(850, 500, 220, Color.web("#ffffff", 0.1));
        Circle c3 = createCircle(200, 600, 140, Color.web("#ffffff", 0.15));

        pane.getChildren().addAll(bg, c1, c2, c3);
        return pane;
    }

    private static Circle createCircle(double x, double y, double r, Color c) {
        Circle circle = new Circle(x, y, r);
        circle.setFill(c);
        circle.setEffect(new GaussianBlur(30));

        TranslateTransition trans = new TranslateTransition(Duration.seconds(7), circle);
        trans.setByY(50);
        trans.setCycleCount(TranslateTransition.INDEFINITE);
        trans.setAutoReverse(true);
        trans.play();

        return circle;
    }

    private static HBox createPremiumTopBar() {
        HBox topBar = new HBox();
        topBar.setPadding(new Insets(20, 30, 20, 30));
        topBar.setAlignment(Pos.CENTER_LEFT);
        topBar.setStyle(
                "-fx-background-color: rgba(255, 255, 255, 0.15);" +
                        "-fx-border-color: rgba(255, 255, 255, 0.25);" +
                        "-fx-border-width: 0 0 1.5 0;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 10, 0, 0, 3);"
        );

        Circle avatar = new Circle(28);
        avatar.setFill(Color.web("#667eea"));
        avatar.setStroke(Color.WHITE);
        avatar.setStrokeWidth(2.5);

        StackPane avatarStack = new StackPane();
        Label avatarLetter = new Label(
                GUIState.loginPage.getCurrentCustomer().getName().substring(0, 1).toUpperCase()
        );
        avatarLetter.setTextFill(Color.WHITE);
        avatarLetter.setFont(Font.font("Arial", FontWeight.BOLD, 22));
        avatarStack.getChildren().addAll(avatar, avatarLetter);

        VBox welcomeBox = new VBox(3);
        welcomeBox.setPadding(new Insets(0, 0, 0, 15));

        Label welcome = new Label("Hello,");
        welcome.setTextFill(Color.web("#E0E0E0"));
        welcome.setFont(Font.font("Arial", 14));

        Label customerName = new Label(GUIState.loginPage.getCurrentCustomer().getName());
        customerName.setTextFill(Color.WHITE);
        customerName.setFont(Font.font("Arial", FontWeight.BOLD, 19));

        welcomeBox.getChildren().addAll(welcome, customerName);

        Label locationBadge = new Label("📍 " +
                GUIState.loginPage.getCurrentCustomer().getCity() + ", " +
                GUIState.loginPage.getCurrentCustomer().getTown());
        locationBadge.setTextFill(Color.WHITE);
        locationBadge.setFont(Font.font("Arial", 13));
        locationBadge.setStyle(
                "-fx-background-color: rgba(102, 126, 234, 0.3);" +
                        "-fx-background-radius: 15;" +
                        "-fx-padding: 8 16 8 16;" +
                        "-fx-border-color: rgba(102, 126, 234, 0.5);" +
                        "-fx-border-radius: 15;" +
                        "-fx-border-width: 1;"
        );
        locationBadge.setPadding(new Insets(0, 0, 0, 20));

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Button logoutBtn = new Button("🚪 Logout");
        logoutBtn.setTextFill(Color.WHITE);
        logoutBtn.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        logoutBtn.setStyle(
                "-fx-background-color: rgba(255, 59, 48, 0.25);" +
                        "-fx-background-radius: 12;" +
                        "-fx-padding: 11 22 11 22;" +
                        "-fx-border-color: rgba(255, 59, 48, 0.5);" +
                        "-fx-border-radius: 12;" +
                        "-fx-border-width: 1.5;" +
                        "-fx-cursor: hand;"
        );

        logoutBtn.setOnMouseEntered(e -> {
            ScaleTransition scale = new ScaleTransition(Duration.millis(150), logoutBtn);
            scale.setToX(1.05);
            scale.setToY(1.05);
            scale.play();
        });

        logoutBtn.setOnMouseExited(e -> {
            ScaleTransition scale = new ScaleTransition(Duration.millis(150), logoutBtn);
            scale.setToX(1.0);
            scale.setToY(1.0);
            scale.play();
        });

        logoutBtn.setOnAction(e -> {
            GUIState.loginPage.logout();
            App.setScene(LoginScreen.getScene());
        });

        topBar.getChildren().addAll(avatarStack, welcomeBox, locationBadge, spacer, logoutBtn);
        return topBar;
    }

    private static VBox createServiceCard(String icon, String title, String desc,
                                          String color1, String color2,
                                          javafx.event.EventHandler<javafx.event.ActionEvent> action) {
        VBox card = new VBox(20);
        card.setAlignment(Pos.CENTER);
        card.setPadding(new Insets(40));
        card.setPrefSize(320, 360);
        card.setStyle(
                "-fx-background-color: rgba(255, 255, 255, 0.15);" +
                        "-fx-background-radius: 25;" +
                        "-fx-border-color: rgba(255, 255, 255, 0.3);" +
                        "-fx-border-radius: 25;" +
                        "-fx-border-width: 2;" +
                        "-fx-cursor: hand;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 20, 0, 0, 8);"
        );

        Label iconLabel = new Label(icon);
        iconLabel.setFont(Font.font(80));
        iconLabel.setStyle(
                "-fx-background-color: rgba(255, 255, 255, 0.2);" +
                        "-fx-background-radius: 60;" +
                        "-fx-padding: 25;" +
                        "-fx-effect: dropshadow(gaussian, " + color1 + ", 25, 0.6, 0, 0);"
        );

        // Pulse animation for icon
        ScaleTransition pulse = new ScaleTransition(Duration.millis(1500), iconLabel);
        pulse.setFromX(1.0);
        pulse.setFromY(1.0);
        pulse.setToX(1.1);
        pulse.setToY(1.1);
        pulse.setCycleCount(TranslateTransition.INDEFINITE);
        pulse.setAutoReverse(true);
        pulse.play();

        Label titleLabel = new Label(title);
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        titleLabel.setTextFill(Color.WHITE);

        Label descLabel = new Label(desc);
        descLabel.setFont(Font.font("Arial", 14));
        descLabel.setTextFill(Color.web("#E0E0E0"));
        descLabel.setWrapText(true);
        descLabel.setMaxWidth(260);
        descLabel.setAlignment(Pos.CENTER);

        Button actionBtn = new Button("Get Started →");
        actionBtn.setTextFill(Color.WHITE);
        actionBtn.setFont(Font.font("Arial", FontWeight.BOLD, 15));
        actionBtn.setPrefWidth(260);
        actionBtn.setPrefHeight(45);
        actionBtn.setStyle(
                "-fx-background-color: linear-gradient(to right, " + color1 + ", " + color2 + ");" +
                        "-fx-background-radius: 12;" +
                        "-fx-cursor: hand;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 10, 0, 0, 4);"
        );
        actionBtn.setOnAction(action);

        card.getChildren().addAll(iconLabel, titleLabel, descLabel, actionBtn);

        card.setOnMouseEntered(e -> {
            ScaleTransition scale = new ScaleTransition(Duration.millis(250), card);
            scale.setToX(1.05);
            scale.setToY(1.05);
            scale.play();

            card.setStyle(
                    "-fx-background-color: rgba(255, 255, 255, 0.22);" +
                            "-fx-background-radius: 25;" +
                            "-fx-border-color: rgba(255, 255, 255, 0.45);" +
                            "-fx-border-radius: 25;" +
                            "-fx-border-width: 2;" +
                            "-fx-cursor: hand;" +
                            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.5), 30, 0, 0, 12);"
            );
        });

        card.setOnMouseExited(e -> {
            ScaleTransition scale = new ScaleTransition(Duration.millis(250), card);
            scale.setToX(1.0);
            scale.setToY(1.0);
            scale.play();

            card.setStyle(
                    "-fx-background-color: rgba(255, 255, 255, 0.15);" +
                            "-fx-background-radius: 25;" +
                            "-fx-border-color: rgba(255, 255, 255, 0.3);" +
                            "-fx-border-radius: 25;" +
                            "-fx-border-width: 2;" +
                            "-fx-cursor: hand;" +
                            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 20, 0, 0, 8);"
            );
        });

        return card;
    }
}