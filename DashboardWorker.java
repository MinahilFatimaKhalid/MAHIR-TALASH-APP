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

public class DashboardWorker {

    public static Scene getScene() {
        StackPane root = new StackPane();

        // Animated background
        Pane backgroundPane = createAnimatedBackground();

        // Main container
        BorderPane mainPane = new BorderPane();
        mainPane.setStyle("-fx-background-color: transparent;");

        // Top bar with glass morphism
        HBox topBar = createPremiumTopBar();

        // Center content with ScrollPane
        ScrollPane scrollPane = new ScrollPane();
        scrollPane.setStyle(
                "-fx-background: transparent;" +
                        "-fx-background-color: transparent;"
        );
        scrollPane.setFitToWidth(true);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);

        VBox contentBox = new VBox(25);
        contentBox.setAlignment(Pos.TOP_CENTER);
        contentBox.setPadding(new Insets(30, 20, 30, 20));

        // Stats cards row
        HBox statsBox = createStatsCards();

        // Requests section
        VBox requestsSection = new VBox(20);
        requestsSection.setMaxWidth(900);
        requestsSection.setAlignment(Pos.TOP_CENTER);

        // Section title
        HBox titleBox = new HBox(15);
        titleBox.setAlignment(Pos.CENTER_LEFT);
        titleBox.setPadding(new Insets(20, 0, 10, 0));

        Label sectionIcon = new Label("📋");
        sectionIcon.setFont(Font.font(32));

        Label sectionTitle = new Label("Your Service Requests");
        sectionTitle.setFont(Font.font("Arial", FontWeight.BOLD, 28));
        sectionTitle.setTextFill(Color.WHITE);
        sectionTitle.setStyle("-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.5), 5, 0, 0, 2);");

        titleBox.getChildren().addAll(sectionIcon, sectionTitle);

        requestsSection.getChildren().add(titleBox);

        // Check for requests and display them
        boolean hasRequests = false;
        int completedCount = 0;
        int pendingCount = 0;

        for (ServiceRequest r : GUIState.dataManager.getRequests()) {
            if (r.getWorker().getId().equals(GUIState.loginPage.getCurrentWorker().getId())) {
                hasRequests = true;
                if (r.isCompleted()) {
                    completedCount++;
                } else {
                    pendingCount++;
                }
                VBox requestCard = createPremiumRequestCard(r);
                requestsSection.getChildren().add(requestCard);

                // Add fade-in animation
                FadeTransition fade = new FadeTransition(Duration.millis(400), requestCard);
                fade.setFromValue(0);
                fade.setToValue(1);
                fade.play();
            }
        }

        if (!hasRequests) {
            VBox emptyState = createEmptyState();
            requestsSection.getChildren().add(emptyState);
        }

        contentBox.getChildren().addAll(statsBox, requestsSection);
        scrollPane.setContent(contentBox);

        mainPane.setTop(topBar);
        mainPane.setCenter(scrollPane);

        root.getChildren().addAll(backgroundPane, mainPane);

        // Fade in animation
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
                new Stop(0, Color.web("#0F2027")),
                new Stop(0.5, Color.web("#203A43")),
                new Stop(1, Color.web("#2C5364"))
        );
        bg.setFill(gradient);

        Circle circle1 = createFloatingCircle(100, 150, 180, Color.web("#4A90E2", 0.15));
        Circle circle2 = createFloatingCircle(850, 400, 220, Color.web("#50E3C2", 0.12));
        Circle circle3 = createFloatingCircle(300, 550, 150, Color.web("#F5A623", 0.1));

        pane.getChildren().addAll(bg, circle1, circle2, circle3);
        return pane;
    }

    private static Circle createFloatingCircle(double x, double y, double radius, Color color) {
        Circle circle = new Circle(x, y, radius);
        circle.setFill(color);
        circle.setEffect(new GaussianBlur(30));

        TranslateTransition trans = new TranslateTransition(Duration.seconds(8), circle);
        trans.setByX(30);
        trans.setByY(40);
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
                "-fx-background-color: rgba(255, 255, 255, 0.1);" +
                        "-fx-border-color: rgba(255, 255, 255, 0.2);" +
                        "-fx-border-width: 0 0 1 0;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 10, 0, 0, 3);"
        );

        // Worker avatar
        Circle avatar = new Circle(25);
        avatar.setFill(Color.web("#4A90E2"));
        avatar.setStroke(Color.WHITE);
        avatar.setStrokeWidth(2);

        // Avatar letter
        StackPane avatarStack = new StackPane();
        Label avatarLetter = new Label(
                GUIState.loginPage.getCurrentWorker().getName().substring(0, 1).toUpperCase()
        );
        avatarLetter.setTextFill(Color.WHITE);
        avatarLetter.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        avatarStack.getChildren().addAll(avatar, avatarLetter);

        // Welcome text
        VBox welcomeBox = new VBox(2);
        welcomeBox.setPadding(new Insets(0, 0, 0, 15));

        Label welcome = new Label("Welcome back,");
        welcome.setTextFill(Color.web("#B0B0B0"));
        welcome.setFont(Font.font("Arial", 13));

        Label workerName = new Label(GUIState.loginPage.getCurrentWorker().getName());
        workerName.setTextFill(Color.WHITE);
        workerName.setFont(Font.font("Arial", FontWeight.BOLD, 18));

        welcomeBox.getChildren().addAll(welcome, workerName);

        // Worker type badge
        Label typeBadge = new Label("⚡ " + GUIState.loginPage.getCurrentWorker().getType());
        typeBadge.setTextFill(Color.WHITE);
        typeBadge.setFont(Font.font("Arial", FontWeight.BOLD, 13));
        typeBadge.setStyle(
                "-fx-background-color: rgba(74, 144, 226, 0.3);" +
                        "-fx-background-radius: 15;" +
                        "-fx-padding: 8 15 8 15;" +
                        "-fx-border-color: rgba(74, 144, 226, 0.5);" +
                        "-fx-border-radius: 15;" +
                        "-fx-border-width: 1;"
        );
        typeBadge.setPadding(new Insets(0, 0, 0, 20));

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        // Logout button
        Button logoutBtn = new Button("🚪 Logout");
        logoutBtn.setTextFill(Color.WHITE);
        logoutBtn.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        logoutBtn.setStyle(
                "-fx-background-color: rgba(255, 59, 48, 0.2);" +
                        "-fx-background-radius: 12;" +
                        "-fx-padding: 10 20 10 20;" +
                        "-fx-border-color: rgba(255, 59, 48, 0.4);" +
                        "-fx-border-radius: 12;" +
                        "-fx-border-width: 1;" +
                        "-fx-cursor: hand;"
        );

        logoutBtn.setOnMouseEntered(e -> {
            logoutBtn.setStyle(
                    "-fx-background-color: rgba(255, 59, 48, 0.4);" +
                            "-fx-background-radius: 12;" +
                            "-fx-padding: 10 20 10 20;" +
                            "-fx-border-color: rgba(255, 59, 48, 0.6);" +
                            "-fx-border-radius: 12;" +
                            "-fx-border-width: 1;" +
                            "-fx-cursor: hand;"
            );
        });

        logoutBtn.setOnMouseExited(e -> {
            logoutBtn.setStyle(
                    "-fx-background-color: rgba(255, 59, 48, 0.2);" +
                            "-fx-background-radius: 12;" +
                            "-fx-padding: 10 20 10 20;" +
                            "-fx-border-color: rgba(255, 59, 48, 0.4);" +
                            "-fx-border-radius: 12;" +
                            "-fx-border-width: 1;" +
                            "-fx-cursor: hand;"
            );
        });

        logoutBtn.setOnAction(e -> {
            GUIState.loginPage.logout();
            App.setScene(LoginScreen.getScene());
        });

        topBar.getChildren().addAll(avatarStack, welcomeBox, typeBadge, spacer, logoutBtn);
        return topBar;
    }

    private static HBox createStatsCards() {
        HBox statsBox = new HBox(20);
        statsBox.setAlignment(Pos.CENTER);
        statsBox.setPadding(new Insets(0, 20, 0, 20));

        // Calculate stats
        int totalRequests = 0;
        int completedRequests = 0;
        int pendingRequests = 0;
        double totalEarnings = 0;

        for (ServiceRequest r : GUIState.dataManager.getRequests()) {
            if (r.getWorker().getId().equals(GUIState.loginPage.getCurrentWorker().getId())) {
                totalRequests++;
                if (r.isCompleted()) {
                    completedRequests++;
                    totalEarnings += r.getPayment().getAmount();
                } else {
                    pendingRequests++;
                }
            }
        }

        VBox card1 = createStatCard("📊", "Total Requests", String.valueOf(totalRequests), "#4A90E2");
        VBox card2 = createStatCard("✅", "Completed", String.valueOf(completedRequests), "#50E3C2");
        VBox card3 = createStatCard("⏳", "Pending", String.valueOf(pendingRequests), "#F5A623");
        VBox card4 = createStatCard("💰", "Earnings", "Rs. " + String.format("%.0f", totalEarnings), "#9013FE");

        statsBox.getChildren().addAll(card1, card2, card3, card4);
        return statsBox;
    }

    private static VBox createStatCard(String icon, String label, String value, String color) {
        VBox card = new VBox(10);
        card.setAlignment(Pos.CENTER);
        card.setPadding(new Insets(20));
        card.setPrefSize(200, 130);
        card.setStyle(
                "-fx-background-color: rgba(255, 255, 255, 0.1);" +
                        "-fx-background-radius: 18;" +
                        "-fx-border-color: rgba(255, 255, 255, 0.2);" +
                        "-fx-border-radius: 18;" +
                        "-fx-border-width: 1;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 10, 0, 0, 5);"
        );

        Label iconLabel = new Label(icon);
        iconLabel.setFont(Font.font(40));
        iconLabel.setStyle("-fx-effect: dropshadow(gaussian, " + color + ", 15, 0.5, 0, 0);");

        Label valueLabel = new Label(value);
        valueLabel.setFont(Font.font("Arial", FontWeight.BOLD, 26));
        valueLabel.setTextFill(Color.web(color));

        Label labelText = new Label(label);
        labelText.setFont(Font.font("Arial", 14));
        labelText.setTextFill(Color.web("#B0B0B0"));

        card.getChildren().addAll(iconLabel, valueLabel, labelText);

        // Hover animation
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

    private static VBox createPremiumRequestCard(ServiceRequest r) {
        VBox card = new VBox(18);
        card.setPadding(new Insets(25));
        card.setMaxWidth(850);
        card.setStyle(
                "-fx-background-color: rgba(255, 255, 255, 0.12);" +
                        "-fx-background-radius: 20;" +
                        "-fx-border-color: rgba(255, 255, 255, 0.25);" +
                        "-fx-border-radius: 20;" +
                        "-fx-border-width: 1.5;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 15, 0, 0, 5);"
        );

        // Header
        HBox header = new HBox(15);
        header.setAlignment(Pos.CENTER_LEFT);

        Label serviceIcon = new Label(getServiceIcon(r.getType()));
        serviceIcon.setFont(Font.font(36));
        DropShadow glow = new DropShadow();
        glow.setColor(r.isCompleted() ? Color.web("#50E3C2") : Color.web("#F5A623"));
        glow.setRadius(20);
        serviceIcon.setEffect(glow);

        VBox titleBox = new VBox(5);
        Label serviceType = new Label(r.getType().toString());
        serviceType.setFont(Font.font("Arial", FontWeight.BOLD, 22));
        serviceType.setTextFill(Color.WHITE);

        Label customerName = new Label("Customer: " + r.getCustomer().getName());
        customerName.setFont(Font.font("Arial", 14));
        customerName.setTextFill(Color.web("#B0B0B0"));

        titleBox.getChildren().addAll(serviceType, customerName);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Label statusBadge = new Label(r.isCompleted() ? "✅ Completed" : "⏳ Pending");
        statusBadge.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        statusBadge.setTextFill(Color.WHITE);

        String badgeColor = r.isCompleted() ? "#50E3C2" : "#F5A623";
        statusBadge.setStyle(
                "-fx-background-color: " + badgeColor + ";" +
                        "-fx-background-radius: 20;" +
                        "-fx-padding: 8 20 8 20;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 5, 0, 0, 2);"
        );

        header.getChildren().addAll(serviceIcon, titleBox, spacer, statusBadge);

        // Details section
        GridPane details = new GridPane();
        details.setHgap(50);
        details.setVgap(15);
        details.setPadding(new Insets(15, 0, 0, 0));

        addDetailRow(details, 0, "📅", "Date", r.getDate());
        addDetailRow(details, 1, "🕐", "Time", r.getTime());
        addDetailRow(details, 2, "💰", "Payment", "Rs. " + r.getPayment().getAmount());

        if (r.isCompleted()) {
            addDetailRow(details, 3, "⭐", "Rating", r.getRating() + "/5 stars");
        }

        // Customer contact section
        HBox contactBox = new HBox(15);
        contactBox.setAlignment(Pos.CENTER_LEFT);
        contactBox.setPadding(new Insets(15, 0, 0, 0));

        Label contactIcon = new Label("📞");
        contactIcon.setFont(Font.font(20));

        Label contactLabel = new Label("Customer Email: " + r.getCustomer().getEmail());
        contactLabel.setFont(Font.font("Arial", 14));
        contactLabel.setTextFill(Color.web("#4A90E2"));

        contactBox.getChildren().addAll(contactIcon, contactLabel);

        card.getChildren().addAll(header, new Separator(), details, contactBox);

        // Hover effect
        card.setOnMouseEntered(e -> {
            card.setStyle(
                    "-fx-background-color: rgba(255, 255, 255, 0.18);" +
                            "-fx-background-radius: 20;" +
                            "-fx-border-color: rgba(255, 255, 255, 0.35);" +
                            "-fx-border-radius: 20;" +
                            "-fx-border-width: 1.5;" +
                            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.5), 20, 0, 0, 8);"
            );
        });

        card.setOnMouseExited(e -> {
            card.setStyle(
                    "-fx-background-color: rgba(255, 255, 255, 0.12);" +
                            "-fx-background-radius: 20;" +
                            "-fx-border-color: rgba(255, 255, 255, 0.25);" +
                            "-fx-border-radius: 20;" +
                            "-fx-border-width: 1.5;" +
                            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 15, 0, 0, 5);"
            );
        });

        return card;
    }

    private static void addDetailRow(GridPane grid, int row, String icon, String label, String value) {
        HBox labelBox = new HBox(8);
        labelBox.setAlignment(Pos.CENTER_LEFT);

        Label iconLabel = new Label(icon);
        iconLabel.setFont(Font.font(18));

        Label labelText = new Label(label + ":");
        labelText.setFont(Font.font("Arial", FontWeight.BOLD, 15));
        labelText.setTextFill(Color.web("#B0B0B0"));

        labelBox.getChildren().addAll(iconLabel, labelText);

        Label valueLabel = new Label(value);
        valueLabel.setFont(Font.font("Arial", FontWeight.BOLD, 15));
        valueLabel.setTextFill(Color.WHITE);

        grid.add(labelBox, 0, row);
        grid.add(valueLabel, 1, row);
    }

    private static VBox createEmptyState() {
        VBox emptyBox = new VBox(25);
        emptyBox.setAlignment(Pos.CENTER);
        emptyBox.setPadding(new Insets(80));
        emptyBox.setStyle(
                "-fx-background-color: rgba(255, 255, 255, 0.08);" +
                        "-fx-background-radius: 20;" +
                        "-fx-border-color: rgba(255, 255, 255, 0.15);" +
                        "-fx-border-radius: 20;" +
                        "-fx-border-width: 1;"
        );

        Label emptyIcon = new Label("📋");
        emptyIcon.setFont(Font.font(100));
        DropShadow glow = new DropShadow();
        glow.setColor(Color.web("#4A90E2"));
        glow.setRadius(30);
        emptyIcon.setEffect(glow);

        Label emptyTitle = new Label("No Requests Yet");
        emptyTitle.setFont(Font.font("Arial", FontWeight.BOLD, 30));
        emptyTitle.setTextFill(Color.WHITE);

        Label emptySubtext = new Label("You'll see customer bookings here when they select you for a service");
        emptySubtext.setFont(Font.font("Arial", 16));
        emptySubtext.setTextFill(Color.web("#B0B0B0"));
        emptySubtext.setWrapText(true);
        emptySubtext.setMaxWidth(500);
        emptySubtext.setAlignment(Pos.CENTER);

        emptyBox.getChildren().addAll(emptyIcon, emptyTitle, emptySubtext);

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