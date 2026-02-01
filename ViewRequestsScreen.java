package frontend;

import backend.ServiceRequest;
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

public class ViewRequestsScreen {

    public static Scene getScene() {
        StackPane root = new StackPane();

        Pane backgroundPane = createAnimatedBackground();

        BorderPane mainPane = new BorderPane();
        mainPane.setStyle("-fx-background-color: transparent;");

        HBox topBar = createPremiumTopBar();

        ScrollPane scrollPane = new ScrollPane();
        scrollPane.setStyle("-fx-background: transparent; -fx-background-color: transparent;");
        scrollPane.setFitToWidth(true);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);

        VBox contentBox = new VBox(25);
        contentBox.setAlignment(Pos.TOP_CENTER);
        contentBox.setPadding(new Insets(30, 20, 30, 20));
        contentBox.setMaxWidth(850);

        // Page title with stats
        HBox titleBox = new HBox(20);
        titleBox.setAlignment(Pos.CENTER);
        titleBox.setPadding(new Insets(10, 0, 20, 0));

        Label icon = new Label("📋");
        icon.setFont(Font.font(40));
        DropShadow glow = new DropShadow();
        glow.setColor(Color.web("#667eea"));
        glow.setRadius(25);
        icon.setEffect(glow);

        Label title = new Label("My Service Requests");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 32));
        title.setTextFill(Color.WHITE);
        title.setStyle("-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.5), 8, 0, 0, 3);");

        titleBox.getChildren().addAll(icon, title);

        // Calculate stats
        int totalRequests = 0;
        int completedRequests = 0;
        int pendingRequests = 0;

        for (ServiceRequest r : GUIState.dataManager.getRequests()) {
            if (r.getCustomer().getId().equals(GUIState.loginPage.getCurrentCustomer().getId())) {
                totalRequests++;
                if (r.isCompleted()) {
                    completedRequests++;
                } else {
                    pendingRequests++;
                }
            }
        }

        // Stats cards
        HBox statsBox = new HBox(20);
        statsBox.setAlignment(Pos.CENTER);
        statsBox.setPadding(new Insets(0, 0, 10, 0));

        VBox stat1 = createStatCard("📊", "Total", String.valueOf(totalRequests), "#4A90E2");
        VBox stat2 = createStatCard("✅", "Completed", String.valueOf(completedRequests), "#50E3C2");
        VBox stat3 = createStatCard("⏳", "Pending", String.valueOf(pendingRequests), "#F5A623");

        statsBox.getChildren().addAll(stat1, stat2, stat3);

        contentBox.getChildren().addAll(titleBox, statsBox);

        // Display requests
        boolean hasRequests = false;
        int index = 0;
        for (ServiceRequest r : GUIState.dataManager.getRequests()) {
            if (r.getCustomer().getId().equals(GUIState.loginPage.getCurrentCustomer().getId())) {
                hasRequests = true;
                VBox requestCard = createPremiumRequestCard(r, index++);
                contentBox.getChildren().add(requestCard);

                // Staggered fade-in animation
                FadeTransition fade = new FadeTransition(Duration.millis(400 + (index * 100)), requestCard);
                fade.setFromValue(0);
                fade.setToValue(1);
                fade.play();
            }
        }

        if (!hasRequests) {
            VBox emptyState = createEmptyState();
            contentBox.getChildren().add(emptyState);
        }

        scrollPane.setContent(contentBox);
        mainPane.setTop(topBar);
        mainPane.setCenter(scrollPane);

        root.getChildren().addAll(backgroundPane, mainPane);

        FadeTransition fadeIn = new FadeTransition(Duration.millis(600), mainPane);
        fadeIn.setFromValue(0.0);
        fadeIn.setToValue(1.0);
        fadeIn.play();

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

        Circle c1 = createCircle(130, 120, 170, Color.web("#ffffff", 0.1));
        Circle c2 = createCircle(850, 550, 210, Color.web("#ffffff", 0.08));
        Circle c3 = createCircle(220, 630, 140, Color.web("#ffffff", 0.12));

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
        topBar.setPadding(new Insets(18, 30, 18, 30));
        topBar.setAlignment(Pos.CENTER_LEFT);
        topBar.setStyle(
                "-fx-background-color: rgba(255, 255, 255, 0.12);" +
                        "-fx-border-color: rgba(255, 255, 255, 0.25);" +
                        "-fx-border-width: 0 0 1.5 0;"
        );

        Button backBtn = new Button("← Back");
        backBtn.setTextFill(Color.WHITE);
        backBtn.setFont(Font.font("Arial", FontWeight.BOLD, 15));
        backBtn.setStyle(
                "-fx-background-color: rgba(255, 255, 255, 0.15);" +
                        "-fx-background-radius: 12;" +
                        "-fx-padding: 10 20 10 20;" +
                        "-fx-border-color: rgba(255, 255, 255, 0.3);" +
                        "-fx-border-radius: 12;" +
                        "-fx-border-width: 1.5;" +
                        "-fx-cursor: hand;"
        );

        backBtn.setOnMouseEntered(e -> {
            ScaleTransition scale = new ScaleTransition(Duration.millis(150), backBtn);
            scale.setToX(1.05);
            scale.setToY(1.05);
            scale.play();
        });

        backBtn.setOnMouseExited(e -> {
            ScaleTransition scale = new ScaleTransition(Duration.millis(150), backBtn);
            scale.setToX(1.0);
            scale.setToY(1.0);
            scale.play();
        });

        backBtn.setOnAction(e -> App.setScene(DashboardCustomer.getScene()));

        Label title = new Label("My Bookings");
        title.setTextFill(Color.WHITE);
        title.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        title.setPadding(new Insets(0, 0, 0, 20));

        topBar.getChildren().addAll(backBtn, title);
        return topBar;
    }

    private static VBox createStatCard(String icon, String label, String value, String color) {
        VBox card = new VBox(8);
        card.setAlignment(Pos.CENTER);
        card.setPadding(new Insets(18));
        card.setPrefSize(160, 100);
        card.setStyle(
                "-fx-background-color: rgba(255, 255, 255, 0.15);" +
                        "-fx-background-radius: 15;" +
                        "-fx-border-color: rgba(255, 255, 255, 0.25);" +
                        "-fx-border-radius: 15;" +
                        "-fx-border-width: 1.5;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 8, 0, 0, 4);"
        );

        Label iconLabel = new Label(icon);
        iconLabel.setFont(Font.font(32));

        Label valueLabel = new Label(value);
        valueLabel.setFont(Font.font("Arial", FontWeight.BOLD, 28));
        valueLabel.setTextFill(Color.web(color));

        Label labelText = new Label(label);
        labelText.setFont(Font.font("Arial", 13));
        labelText.setTextFill(Color.WHITE);

        card.getChildren().addAll(iconLabel, valueLabel, labelText);

        card.setOnMouseEntered(e -> {
            ScaleTransition scale = new ScaleTransition(Duration.millis(200), card);
            scale.setToX(1.05);
            scale.setToY(1.05);
            scale.play();
        });

        card.setOnMouseExited(e -> {
            ScaleTransition scale = new ScaleTransition(Duration.millis(200), card);
            scale.setToX(1.0);
            scale.setToY(1.0);
            scale.play();
        });

        return card;
    }

    private static VBox createPremiumRequestCard(ServiceRequest r, int index) {
        VBox card = new VBox(20);
        card.setPadding(new Insets(25));
        card.setStyle(
                "-fx-background-color: rgba(255, 255, 255, 0.15);" +
                        "-fx-background-radius: 20;" +
                        "-fx-border-color: rgba(255, 255, 255, 0.3);" +
                        "-fx-border-radius: 20;" +
                        "-fx-border-width: 2;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 15, 0, 0, 5);"
        );

        // Header
        HBox header = new HBox(15);
        header.setAlignment(Pos.CENTER_LEFT);

        Label serviceIcon = new Label(getServiceIcon(r.getType()));
        serviceIcon.setFont(Font.font(38));
        DropShadow glow = new DropShadow();
        glow.setColor(r.isCompleted() ? Color.web("#50E3C2") : Color.web("#F5A623"));
        glow.setRadius(20);
        serviceIcon.setEffect(glow);

        VBox titleBox = new VBox(5);
        Label serviceType = new Label(r.getType().toString());
        serviceType.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        serviceType.setTextFill(Color.WHITE);

        Label workerName = new Label("Worker: " + r.getWorker().getName());
        workerName.setFont(Font.font("Arial", 14));
        workerName.setTextFill(Color.web("#E0E0E0"));

        titleBox.getChildren().addAll(serviceType, workerName);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Label statusBadge = new Label(r.isCompleted() ? "✅ Completed" : "⏳ Pending");
        statusBadge.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        statusBadge.setTextFill(Color.WHITE);

        String badgeColor = r.isCompleted() ? "#50E3C2" : "#F5A623";
        statusBadge.setStyle(
                "-fx-background-color: " + badgeColor + ";" +
                        "-fx-background-radius: 18;" +
                        "-fx-padding: 8 18 8 18;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 8, 0, 0, 3);"
        );

        header.getChildren().addAll(serviceIcon, titleBox, spacer, statusBadge);

        // Details grid
        GridPane details = new GridPane();
        details.setHgap(50);
        details.setVgap(15);
        details.setPadding(new Insets(10, 0, 0, 0));

        addDetailRow(details, 0, "📅", "Date", r.getDate());
        addDetailRow(details, 1, "🕐", "Time", r.getTime());
        addDetailRow(details, 2, "💰", "Cost", "Rs. " + r.getPayment().getAmount());

        if (r.isCompleted()) {
            String stars = "⭐".repeat(r.getRating());
            addDetailRow(details, 3, "⭐", "Rating", stars + " (" + r.getRating() + "/5)");
        }

        card.getChildren().addAll(header, new Separator(), details);

        // Hover effect
        card.setOnMouseEntered(e -> {
            card.setStyle(
                    "-fx-background-color: rgba(255, 255, 255, 0.22);" +
                            "-fx-background-radius: 20;" +
                            "-fx-border-color: rgba(255, 255, 255, 0.45);" +
                            "-fx-border-radius: 20;" +
                            "-fx-border-width: 2;" +
                            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.5), 20, 0, 0, 8);"
            );
        });

        card.setOnMouseExited(e -> {
            card.setStyle(
                    "-fx-background-color: rgba(255, 255, 255, 0.15);" +
                            "-fx-background-radius: 20;" +
                            "-fx-border-color: rgba(255, 255, 255, 0.3);" +
                            "-fx-border-radius: 20;" +
                            "-fx-border-width: 2;" +
                            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 15, 0, 0, 5);"
            );
        });

        return card;
    }

    private static void addDetailRow(GridPane grid, int row, String icon, String label, String value) {
        HBox labelBox = new HBox(10);
        labelBox.setAlignment(Pos.CENTER_LEFT);

        Label iconLabel = new Label(icon);
        iconLabel.setFont(Font.font(20));

        Label labelText = new Label(label + ":");
        labelText.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        labelText.setTextFill(Color.web("#E0E0E0"));

        labelBox.getChildren().addAll(iconLabel, labelText);

        Label valueLabel = new Label(value);
        valueLabel.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        valueLabel.setTextFill(Color.WHITE);

        grid.add(labelBox, 0, row);
        grid.add(valueLabel, 1, row);
    }

    private static VBox createEmptyState() {
        VBox emptyBox = new VBox(25);
        emptyBox.setAlignment(Pos.CENTER);
        emptyBox.setPadding(new Insets(80));
        emptyBox.setStyle(
                "-fx-background-color: rgba(255, 255, 255, 0.12);" +
                        "-fx-background-radius: 25;" +
                        "-fx-border-color: rgba(255, 255, 255, 0.25);" +
                        "-fx-border-radius: 25;" +
                        "-fx-border-width: 2;"
        );

        Label emptyIcon = new Label("📭");
        emptyIcon.setFont(Font.font(100));
        DropShadow glow = new DropShadow();
        glow.setColor(Color.web("#667eea"));
        glow.setRadius(30);
        emptyIcon.setEffect(glow);

        Label emptyTitle = new Label("No Bookings Yet");
        emptyTitle.setFont(Font.font("Arial", FontWeight.BOLD, 32));
        emptyTitle.setTextFill(Color.WHITE);

        Label emptySubtext = new Label("Start by booking your first service!");
        emptySubtext.setFont(Font.font("Arial", 16));
        emptySubtext.setTextFill(Color.web("#E0E0E0"));

        Button createBtn = new Button("➕ Book Service Now");
        createBtn.setPrefWidth(250);
        createBtn.setPrefHeight(50);
        createBtn.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        createBtn.setTextFill(Color.WHITE);
        createBtn.setStyle(
                "-fx-background-color: linear-gradient(to right, #667eea, #764ba2);" +
                        "-fx-background-radius: 15;" +
                        "-fx-cursor: hand;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 12, 0, 0, 6);"
        );

        createBtn.setOnMouseEntered(e -> {
            ScaleTransition scale = new ScaleTransition(Duration.millis(200), createBtn);
            scale.setToX(1.05);
            scale.setToY(1.05);
            scale.play();
        });

        createBtn.setOnMouseExited(e -> {
            ScaleTransition scale = new ScaleTransition(Duration.millis(200), createBtn);
            scale.setToX(1.0);
            scale.setToY(1.0);
            scale.play();
        });

        createBtn.setOnAction(e -> App.setScene(CreateRequestScreen.getScene()));

        emptyBox.getChildren().addAll(emptyIcon, emptyTitle, emptySubtext, createBtn);

        // Pulse animation
        ScaleTransition pulse = new ScaleTransition(Duration.millis(2000), emptyIcon);
        pulse.setFromX(1.0);
        pulse.setFromY(1.0);
        pulse.setToX(1.1);
        pulse.setToY(1.1);
        pulse.setCycleCount(TranslateTransition.INDEFINITE);
        pulse.setAutoReverse(true);
        pulse.play();

        return emptyBox;
    }

    private static String getServiceIcon(backend.ServiceType type) {
        switch (type) {
            case ELECTRICIAN: return "⚡";
            case PLUMBER: return "🔧";
            case CARPENTER: return "🪚";
            case MECHANIC: return "🔩";
            case MISTRI: return "👷";
            default: return "🔧";
        }
    }
}