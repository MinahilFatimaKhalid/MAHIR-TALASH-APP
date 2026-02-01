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

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CreateRequestScreen {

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

        VBox formBox = new VBox(25);
        formBox.setAlignment(Pos.TOP_CENTER);
        formBox.setPadding(new Insets(30, 20, 30, 20));
        formBox.setMaxWidth(850);

        // Service icons
        Map<ServiceType, String> serviceIcons = new HashMap<>();
        serviceIcons.put(ServiceType.ELECTRICIAN, "⚡");
        serviceIcons.put(ServiceType.PLUMBER, "🔧");
        serviceIcons.put(ServiceType.CARPENTER, "🪚");
        serviceIcons.put(ServiceType.MECHANIC, "🔩");
        serviceIcons.put(ServiceType.MISTRI, "👷");

        // Form card
        VBox card = new VBox(30);
        card.setPadding(new Insets(35));
        card.setStyle(
                "-fx-background-color: rgba(255, 255, 255, 0.12);" +
                        "-fx-background-radius: 25;" +
                        "-fx-border-color: rgba(255, 255, 255, 0.25);" +
                        "-fx-border-radius: 25;" +
                        "-fx-border-width: 2;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 20, 0, 0, 8);"
        );

        // Section 1: Service Type
        VBox serviceSection = new VBox(15);
        Label serviceLabel = new Label("🎯 Select Service Type");
        serviceLabel.setFont(Font.font("Arial", FontWeight.BOLD, 22));
        serviceLabel.setTextFill(Color.WHITE);

        FlowPane serviceTypePane = new FlowPane();
        serviceTypePane.setHgap(15);
        serviceTypePane.setVgap(15);
        serviceTypePane.setAlignment(Pos.CENTER);
        ToggleGroup serviceGroup = new ToggleGroup();

        for (ServiceType type : ServiceType.values()) {
            VBox typeCard = new VBox(10);
            typeCard.setAlignment(Pos.CENTER);
            typeCard.setPadding(new Insets(18));
            typeCard.setPrefSize(140, 130);
            typeCard.setStyle(
                    "-fx-background-color: rgba(255, 255, 255, 0.15);" +
                            "-fx-background-radius: 15;" +
                            "-fx-border-color: rgba(255, 255, 255, 0.25);" +
                            "-fx-border-radius: 15;" +
                            "-fx-border-width: 1.5;" +
                            "-fx-cursor: hand;"
            );

            Label icon = new Label(serviceIcons.get(type));
            icon.setFont(Font.font(38));

            Label name = new Label(type.toString());
            name.setFont(Font.font("Arial", FontWeight.BOLD, 12));
            name.setTextFill(Color.WHITE);

            RadioButton radio = new RadioButton();
            radio.setToggleGroup(serviceGroup);
            radio.setUserData(type);

            typeCard.getChildren().addAll(icon, name, radio);

            typeCard.setOnMouseClicked(e -> radio.setSelected(true));

            radio.selectedProperty().addListener((obs, was, is) -> {
                if (is) {
                    typeCard.setStyle(
                            "-fx-background-color: rgba(102, 126, 234, 0.4);" +
                                    "-fx-background-radius: 15;" +
                                    "-fx-border-color: rgba(102, 126, 234, 0.8);" +
                                    "-fx-border-radius: 15;" +
                                    "-fx-border-width: 2;" +
                                    "-fx-cursor: hand;" +
                                    "-fx-effect: dropshadow(gaussian, rgba(102, 126, 234, 0.6), 15, 0, 0, 5);"
                    );
                    ScaleTransition scale = new ScaleTransition(Duration.millis(200), typeCard);
                    scale.setToX(1.05);
                    scale.setToY(1.05);
                    scale.play();
                } else {
                    typeCard.setStyle(
                            "-fx-background-color: rgba(255, 255, 255, 0.15);" +
                                    "-fx-background-radius: 15;" +
                                    "-fx-border-color: rgba(255, 255, 255, 0.25);" +
                                    "-fx-border-radius: 15;" +
                                    "-fx-border-width: 1.5;" +
                                    "-fx-cursor: hand;"
                    );
                    ScaleTransition scale = new ScaleTransition(Duration.millis(200), typeCard);
                    scale.setToX(1.0);
                    scale.setToY(1.0);
                    scale.play();
                }
            });

            serviceTypePane.getChildren().add(typeCard);
        }

        serviceSection.getChildren().addAll(serviceLabel, serviceTypePane);

        // Section 2: Location
        VBox locationSection = new VBox(12);
        Label locationLabel = new Label("📍 Your Location");
        locationLabel.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        locationLabel.setTextFill(Color.WHITE);

        HBox locationBox = new HBox(15);
        locationBox.setAlignment(Pos.CENTER_LEFT);
        locationBox.setPadding(new Insets(18));
        locationBox.setStyle(
                "-fx-background-color: rgba(74, 144, 226, 0.2);" +
                        "-fx-background-radius: 15;" +
                        "-fx-border-color: rgba(74, 144, 226, 0.4);" +
                        "-fx-border-radius: 15;" +
                        "-fx-border-width: 1.5;"
        );

        Label locIcon = new Label("🗺️");
        locIcon.setFont(Font.font(28));

        VBox locDetails = new VBox(5);
        Label cityInfo = new Label("City: " + GUIState.loginPage.getCurrentCustomer().getCity());
        cityInfo.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        cityInfo.setTextFill(Color.WHITE);

        Label townInfo = new Label("Town: " + GUIState.loginPage.getCurrentCustomer().getTown());
        townInfo.setFont(Font.font("Arial", 14));
        townInfo.setTextFill(Color.web("#E0E0E0"));

        locDetails.getChildren().addAll(cityInfo, townInfo);
        locationBox.getChildren().addAll(locIcon, locDetails);
        locationSection.getChildren().addAll(locationLabel, locationBox);

        // Section 3: Workers
        VBox workersSection = new VBox(15);
        Label workersLabel = new Label("👷 Available Workers");
        workersLabel.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        workersLabel.setTextFill(Color.WHITE);

        ListView<String> workersList = new ListView<>();
        workersList.setPrefHeight(200);
        workersList.setStyle(
                "-fx-background-color: rgba(255, 255, 255, 0.1);" +
                        "-fx-border-color: rgba(255, 255, 255, 0.25);" +
                        "-fx-border-radius: 15;" +
                        "-fx-background-radius: 15;" +
                        "-fx-border-width: 1.5;"
        );

        Button loadBtn = new Button("🔍 Find Workers");
        loadBtn.setPrefWidth(300);
        loadBtn.setPrefHeight(45);
        loadBtn.setFont(Font.font("Arial", FontWeight.BOLD, 15));
        loadBtn.setTextFill(Color.WHITE);
        loadBtn.setStyle(
                "-fx-background-color: linear-gradient(to right, #4A90E2, #50E3C2);" +
                        "-fx-background-radius: 12;" +
                        "-fx-cursor: hand;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 10, 0, 0, 5);"
        );

        loadBtn.setOnMouseEntered(e -> {
            ScaleTransition scale = new ScaleTransition(Duration.millis(150), loadBtn);
            scale.setToX(1.05);
            scale.setToY(1.05);
            scale.play();
        });

        loadBtn.setOnMouseExited(e -> {
            ScaleTransition scale = new ScaleTransition(Duration.millis(150), loadBtn);
            scale.setToX(1.0);
            scale.setToY(1.0);
            scale.play();
        });

        loadBtn.setOnAction(e -> {
            Toggle selected = serviceGroup.getSelectedToggle();
            if (selected == null) {
                showPremiumAlert("Service Type Required", "Please select a service type first!", Alert.AlertType.WARNING);
                return;
            }

            ServiceType type = (ServiceType) selected.getUserData();
            City city = GUIState.loginPage.getCurrentCustomer().getCity();
            List<ServiceWorker> workers = GUIState.dataManager.findWorkersByCityAndType(city, type);

            workersList.getItems().clear();
            if (workers.isEmpty()) {
                showPremiumAlert("No Workers Found", "No workers available in your city for this service.", Alert.AlertType.INFORMATION);
                return;
            }

            for (int i = 0; i < workers.size(); i++) {
                ServiceWorker w = workers.get(i);
                workersList.getItems().add(
                        "👤 " + (i + 1) + ". " + w.getName() +
                                " | Rs." + w.getHourlyRate() + "/hr" +
                                " | " + w.getExperienceYears() + " yrs exp" +
                                " | " + w.getTown()
                );
            }
        });

        workersSection.getChildren().addAll(workersLabel, loadBtn, workersList);

        // Section 4: Booking Details
        VBox bookingSection = new VBox(15);
        Label bookingLabel = new Label("📅 Booking Details");
        bookingLabel.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        bookingLabel.setTextFill(Color.WHITE);

        GridPane inputGrid = new GridPane();
        inputGrid.setHgap(20);
        inputGrid.setVgap(15);
        inputGrid.setAlignment(Pos.CENTER);

        TextField dateField = createPremiumInput("📅", "Date (yyyy-mm-dd)");
        TextField timeField = createPremiumInput("🕐", "Time (hh:mm)");
        TextField hoursField = createPremiumInput("⏱️", "Hours");

        inputGrid.add(dateField, 0, 0);
        inputGrid.add(timeField, 1, 0);
        inputGrid.add(hoursField, 2, 0);

        bookingSection.getChildren().addAll(bookingLabel, inputGrid);

        // Book button
        Button bookBtn = new Button("✅ Confirm Booking");
        bookBtn.setPrefWidth(700);
        bookBtn.setPrefHeight(55);
        bookBtn.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        bookBtn.setTextFill(Color.WHITE);
        bookBtn.setStyle(
                "-fx-background-color: linear-gradient(to right, #667eea, #764ba2);" +
                        "-fx-background-radius: 15;" +
                        "-fx-cursor: hand;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.5), 15, 0, 0, 8);"
        );

        bookBtn.setOnMouseEntered(e -> {
            ScaleTransition scale = new ScaleTransition(Duration.millis(200), bookBtn);
            scale.setToX(1.02);
            scale.setToY(1.02);
            scale.play();
        });

        bookBtn.setOnMouseExited(e -> {
            ScaleTransition scale = new ScaleTransition(Duration.millis(200), bookBtn);
            scale.setToX(1.0);
            scale.setToY(1.0);
            scale.play();
        });

        bookBtn.setOnAction(e -> {
            int selectedIndex = workersList.getSelectionModel().getSelectedIndex();
            if (selectedIndex < 0) {
                showPremiumAlert("Worker Required", "Please select a worker!", Alert.AlertType.WARNING);
                return;
            }

            Toggle selected = serviceGroup.getSelectedToggle();
            if (selected == null) {
                showPremiumAlert("Service Type Required", "Please select a service type!", Alert.AlertType.WARNING);
                return;
            }

            ServiceType type = (ServiceType) selected.getUserData();

            ServiceWorker worker = GUIState.dataManager
                    .findWorkersByCityAndType(GUIState.loginPage.getCurrentCustomer().getCity(), type)
                    .get(selectedIndex);

            double hours;
            try {
                hours = Double.parseDouble(hoursField.getText());
                if (hours <= 0) throw new NumberFormatException();
            } catch (NumberFormatException ex) {
                showPremiumAlert("Invalid Hours", "Please enter valid hours!", Alert.AlertType.WARNING);
                return;
            }

            ServiceRequest r = new ServiceRequest(
                    GUIState.loginPage.getCurrentCustomer(),
                    worker,
                    type,
                    dateField.getText(),
                    timeField.getText(),
                    hours
            );

            GUIState.dataManager.addRequest(r);

            showPremiumAlert("Success! 🎉",
                    "Service booked successfully!\n\n" +
                            "Worker: " + worker.getName() + "\n" +
                            "Service: " + type + "\n" +
                            "Date: " + dateField.getText() + " at " + timeField.getText() + "\n" +
                            "Total Cost: Rs." + r.getPayment().getAmount(),
                    Alert.AlertType.INFORMATION);

            App.setScene(DashboardCustomer.getScene());
        });

        card.getChildren().addAll(serviceSection, locationSection, workersSection, bookingSection, bookBtn);
        formBox.getChildren().add(card);
        scrollPane.setContent(formBox);

        mainPane.setTop(topBar);
        mainPane.setCenter(scrollPane);

        root.getChildren().addAll(backgroundPane, mainPane);

        FadeTransition fadeIn = new FadeTransition(Duration.millis(600), card);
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

        Circle c1 = createCircle(100, 150, 170, Color.web("#ffffff", 0.1));
        Circle c2 = createCircle(850, 500, 200, Color.web("#ffffff", 0.08));
        Circle c3 = createCircle(250, 650, 140, Color.web("#ffffff", 0.12));

        pane.getChildren().addAll(bg, c1, c2, c3);
        return pane;
    }

    private static Circle createCircle(double x, double y, double r, Color c) {
        Circle circle = new Circle(x, y, r);
        circle.setFill(c);
        circle.setEffect(new GaussianBlur(30));

        TranslateTransition trans = new TranslateTransition(Duration.seconds(8), circle);
        trans.setByY(60);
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
            backBtn.setStyle(
                    "-fx-background-color: rgba(255, 255, 255, 0.25);" +
                            "-fx-background-radius: 12;" +
                            "-fx-padding: 10 20 10 20;" +
                            "-fx-border-color: rgba(255, 255, 255, 0.5);" +
                            "-fx-border-radius: 12;" +
                            "-fx-border-width: 1.5;" +
                            "-fx-cursor: hand;"
            );
        });

        backBtn.setOnMouseExited(e -> {
            backBtn.setStyle(
                    "-fx-background-color: rgba(255, 255, 255, 0.15);" +
                            "-fx-background-radius: 12;" +
                            "-fx-padding: 10 20 10 20;" +
                            "-fx-border-color: rgba(255, 255, 255, 0.3);" +
                            "-fx-border-radius: 12;" +
                            "-fx-border-width: 1.5;" +
                            "-fx-cursor: hand;"
            );
        });

        backBtn.setOnAction(e -> App.setScene(DashboardCustomer.getScene()));

        Label title = new Label("Book a Service");
        title.setTextFill(Color.WHITE);
        title.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        title.setPadding(new Insets(0, 0, 0, 20));

        topBar.getChildren().addAll(backBtn, title);
        return topBar;
    }

    private static TextField createPremiumInput(String icon, String prompt) {
        TextField field = new TextField();
        field.setPromptText(icon + " " + prompt);
        field.setPrefWidth(220);
        field.setPrefHeight(45);
        field.setStyle(
                "-fx-background-color: rgba(255, 255, 255, 0.15);" +
                        "-fx-text-fill: white;" +
                        "-fx-prompt-text-fill: rgba(255, 255, 255, 0.5);" +
                        "-fx-font-size: 14px;" +
                        "-fx-border-color: rgba(255, 255, 255, 0.25);" +
                        "-fx-border-radius: 12;" +
                        "-fx-background-radius: 12;" +
                        "-fx-border-width: 1.5;" +
                        "-fx-padding: 10;"
        );

        field.focusedProperty().addListener((obs, was, is) -> {
            if (is) {
                field.setStyle(
                        "-fx-background-color: rgba(255, 255, 255, 0.2);" +
                                "-fx-text-fill: white;" +
                                "-fx-prompt-text-fill: rgba(255, 255, 255, 0.5);" +
                                "-fx-font-size: 14px;" +
                                "-fx-border-color: rgba(102, 126, 234, 0.8);" +
                                "-fx-border-radius: 12;" +
                                "-fx-background-radius: 12;" +
                                "-fx-border-width: 2;" +
                                "-fx-padding: 10;"
                );
            } else {
                field.setStyle(
                        "-fx-background-color: rgba(255, 255, 255, 0.15);" +
                                "-fx-text-fill: white;" +
                                "-fx-prompt-text-fill: rgba(255, 255, 255, 0.5);" +
                                "-fx-font-size: 14px;" +
                                "-fx-border-color: rgba(255, 255, 255, 0.25);" +
                                "-fx-border-radius: 12;" +
                                "-fx-background-radius: 12;" +
                                "-fx-border-width: 1.5;" +
                                "-fx-padding: 10;"
                );
            }
        });

        return field;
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