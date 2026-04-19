import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BackgroundPosition;
import javafx.scene.layout.BackgroundRepeat;
import javafx.scene.layout.BackgroundSize;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class CarHireGUI extends Application {

    private CarHireSystem system = new CarHireSystem();

    private BorderPane root = new BorderPane();
    private TextArea outputArea = new TextArea();
    private Label outputLabel = new Label("Output");

    @Override
    public void start(Stage stage) {

        Label title = new Label("Luxury Car Hire System");
        title.setStyle(
                "-fx-font-size: 30px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: white;"
        );

        Button homeBtn = new Button("Home");
        Button addCarBtn = new Button("Add Car");
        Button bookCarBtn = new Button("Book Car");
        Button viewBtn = new Button("View Data");
        Button statusBtn = new Button("Status / Return");
        Button saveBtn = new Button("Save Data");
        Button exitBtn = new Button("Exit");

        styleNavButton(homeBtn, "#2563eb");
        styleNavButton(addCarBtn, "#16a34a");
        styleNavButton(bookCarBtn, "#f59e0b");
        styleNavButton(viewBtn, "#7c3aed");
        styleNavButton(statusBtn, "#ef4444");
        styleNavButton(saveBtn, "#06b6d4");
        styleNavButton(exitBtn, "#374151");

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        HBox topBar = new HBox(12, title, spacer, homeBtn, addCarBtn, bookCarBtn, viewBtn, statusBtn, saveBtn, exitBtn);
        topBar.setAlignment(Pos.CENTER_LEFT);
        topBar.setPadding(new Insets(15));
        topBar.setStyle("-fx-background-color: linear-gradient(to right, #0f172a, #1d4ed8, #0f766e);");

        outputArea.setEditable(false);
        outputArea.setWrapText(true);
        outputArea.setPrefHeight(180);
        outputArea.setStyle(
                "-fx-font-size: 15px;" +
                "-fx-font-weight: bold;" +
                "-fx-control-inner-background: #eff6ff;" +
                "-fx-border-color: #60a5fa;" +
                "-fx-border-width: 2;" +
                "-fx-background-radius: 10;" +
                "-fx-border-radius: 10;"
        );

        outputLabel.setStyle(
                "-fx-font-size: 18px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: #1e3a8a;"
        );

        VBox bottomBox = new VBox(10, outputLabel, outputArea);
        bottomBox.setPadding(new Insets(12));
        bottomBox.setStyle("-fx-background-color: linear-gradient(to right, #dbeafe, #e0f2fe);");

        root.setTop(topBar);
        root.setBottom(bottomBox);
        root.setCenter(createHomePage());

        homeBtn.setOnAction(e -> {
            setOutputTheme("#1e3a8a", "#eff6ff", "#60a5fa", "#dbeafe", "#e0f2fe");
            root.setCenter(createHomePage());
        });

        addCarBtn.setOnAction(e -> {
            setOutputTheme("#166534", "#ecfdf5", "#22c55e", "#dcfce7", "#bbf7d0");
            root.setCenter(createAddCarPage());
        });

        bookCarBtn.setOnAction(e -> {
            setOutputTheme("#92400e", "#fffbeb", "#f59e0b", "#fef3c7", "#fde68a");
            root.setCenter(createBookCarPage());
        });

        viewBtn.setOnAction(e -> {
            setOutputTheme("#5b21b6", "#f5f3ff", "#8b5cf6", "#ede9fe", "#ddd6fe");
            root.setCenter(createViewPage());
        });

        statusBtn.setOnAction(e -> {
            setOutputTheme("#991b1b", "#fef2f2", "#ef4444", "#fee2e2", "#fecaca");
            root.setCenter(createStatusPage());
        });

        saveBtn.setOnAction(e -> {
            String result = captureOutput(() -> system.saveAllData());
            outputArea.appendText(result + "\n\n");
        });

        exitBtn.setOnAction(e -> {
            system.saveAllData();
            stage.close();
        });

        Scene scene = new Scene(root, 1250, 780);
        stage.setTitle("Car Hire System");
        stage.setScene(scene);
        stage.show();
    }

    private StackPane createHomePage() {
        VBox content = new VBox(22);
        content.setPadding(new Insets(40));
        content.setAlignment(Pos.CENTER_LEFT);
        content.setMaxWidth(700);

        content.setStyle(
                "-fx-background-color: rgba(15,23,42,0.72);" +
                "-fx-background-radius: 22;"
        );

        Label heading = new Label("Luxury Car Hire System");
        heading.setStyle(
                "-fx-font-size: 36px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: #ffffff;"
        );

        Label welcomeTitle = new Label("Welcome to Our Car Hire System");
        welcomeTitle.setStyle(
                "-fx-font-size: 28px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: #facc15;"
        );

        Label info = new Label(
                "Welcome! We are glad to have you here.\n\n" +
                "Our Car Hire System makes it easy for you to find and book the perfect car for your journey.\n" +
                "Browse our fleet, check availability, and book your vehicle quickly and conveniently.\n\n" +
                "We aim to provide a smooth, reliable, and comfortable car rental experience for every customer. 🚗"
        );

        info.setWrapText(true);
        info.setStyle(
                "-fx-font-size: 20px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: #f8fafc;" +
                "-fx-line-spacing: 8;"
        );

        content.getChildren().addAll(heading, welcomeTitle, info);

        StackPane page = new StackPane(content);
        page.setAlignment(Pos.CENTER_LEFT);
        page.setPadding(new Insets(30));
        setMixedBackground(
                page,
                "https://images.unsplash.com/photo-1503376780353-7e6692767b70",
                "#dbeafe",
                "#bfdbfe"
        );

        return page;
    }

    private StackPane createAddCarPage() {
        Label heading = new Label("Add Super Car");
        heading.setStyle(
                "-fx-font-size: 30px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: #14532d;"
        );

        TextField carIdField = new TextField();
        TextField modelField = new TextField();
        TextField brandField = new TextField();

        styleTextField(carIdField, "Enter Car ID");
        styleTextField(modelField, "Enter Model");
        styleTextField(brandField, "Enter Brand");

        Label carIdLabel = createFormLabel("Car ID:");
        Label modelLabel = createFormLabel("Model:");
        Label brandLabel = createFormLabel("Brand:");

        Button addBtn = new Button("Add Car");
        styleActionButton(addBtn, "#22c55e");

        addBtn.setOnAction(e -> {
            String result = captureOutput(() ->
                    system.addCar(
                            carIdField.getText().trim(),
                            modelField.getText().trim(),
                            brandField.getText().trim()
                    )
            );
            outputArea.appendText(result + "\n\n");
            carIdField.clear();
            modelField.clear();
            brandField.clear();
        });

        GridPane grid = createFormGrid();
        grid.add(carIdLabel, 0, 0);
        grid.add(carIdField, 1, 0);
        grid.add(modelLabel, 0, 1);
        grid.add(modelField, 1, 1);
        grid.add(brandLabel, 0, 2);
        grid.add(brandField, 1, 2);
        grid.add(addBtn, 1, 3);

        VBox card = createCardBox("rgba(255,255,255,0.86)");
        card.getChildren().addAll(heading, grid);

        StackPane page = new StackPane(card);
        page.setAlignment(Pos.CENTER_LEFT);
        page.setPadding(new Insets(30));
        setMixedBackground(
                page,
                "https://images.unsplash.com/photo-1492144534655-ae79c964c9d7",
                "#dcfce7",
                "#bbf7d0"
        );

        return page;
    }

    private StackPane createBookCarPage() {
        Label heading = new Label("Book a Car");
        heading.setStyle(
                "-fx-font-size: 30px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: #9a3412;"
        );

        TextField bookingIdField = new TextField();
        TextField carIdField = new TextField();
        TextField customerField = new TextField();
        TextField startDateField = new TextField();
        TextField returnDateField = new TextField();

        styleTextField(bookingIdField, "Enter Booking ID");
        styleTextField(carIdField, "Enter Car ID");
        styleTextField(customerField, "Enter Customer Name");
        styleTextField(startDateField, "Enter Start Date");
        styleTextField(returnDateField, "Enter Return Date");

        Button bookBtn = new Button("Book Car");
        styleActionButton(bookBtn, "#f59e0b");

        bookBtn.setOnAction(e -> {
            String result = captureOutput(() ->
                    system.bookCar(
                            bookingIdField.getText().trim(),
                            carIdField.getText().trim(),
                            customerField.getText().trim(),
                            startDateField.getText().trim(),
                            returnDateField.getText().trim()
                    )
            );
            outputArea.appendText(result + "\n\n");
            bookingIdField.clear();
            carIdField.clear();
            customerField.clear();
            startDateField.clear();
            returnDateField.clear();
        });

        GridPane grid = createFormGrid();
        grid.add(createFormLabel("Booking ID:"), 0, 0);
        grid.add(bookingIdField, 1, 0);
        grid.add(createFormLabel("Car ID:"), 0, 1);
        grid.add(carIdField, 1, 1);
        grid.add(createFormLabel("Customer Name:"), 0, 2);
        grid.add(customerField, 1, 2);
        grid.add(createFormLabel("Start Date:"), 0, 3);
        grid.add(startDateField, 1, 3);
        grid.add(createFormLabel("Return Date:"), 0, 4);
        grid.add(returnDateField, 1, 4);
        grid.add(bookBtn, 1, 5);

        VBox card = createCardBox("rgba(255,255,255,0.86)");
        card.getChildren().addAll(heading, grid);

        StackPane page = new StackPane(card);
        page.setAlignment(Pos.CENTER_LEFT);
        page.setPadding(new Insets(30));
        setMixedBackground(
                page,
                "https://images.unsplash.com/photo-1544636331-e26879cd4d9b",
                "#fef3c7",
                "#fde68a"
        );

        return page;
    }

    private StackPane createViewPage() {
        Label heading = new Label("View Records");
        heading.setStyle(
                "-fx-font-size: 30px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: #5b21b6;"
        );

        Button viewCarsBtn = new Button("View All Cars");
        Button viewBookingsBtn = new Button("View All Bookings");
        Button clearOutputBtn = new Button("Clear Output");

        styleActionButton(viewCarsBtn, "#3b82f6");
        styleActionButton(viewBookingsBtn, "#8b5cf6");
        styleActionButton(clearOutputBtn, "#6b7280");

        viewCarsBtn.setOnAction(e -> {
            String result = captureOutput(() -> system.viewAllCars());
            outputArea.appendText(result + "\n\n");
        });

        viewBookingsBtn.setOnAction(e -> {
            String result = captureOutput(() -> system.viewAllBookings());
            outputArea.appendText(result + "\n\n");
        });

        clearOutputBtn.setOnAction(e -> outputArea.clear());

        HBox buttons = new HBox(20, viewCarsBtn, viewBookingsBtn, clearOutputBtn);
        buttons.setAlignment(Pos.CENTER_LEFT);

        VBox card = createCardBox("rgba(255,255,255,0.86)");
        card.getChildren().addAll(heading, buttons);

        StackPane page = new StackPane(card);
        page.setAlignment(Pos.CENTER_LEFT);
        page.setPadding(new Insets(30));
        setMixedBackground(
                page,
                "https://images.unsplash.com/photo-1553440569-bcc63803a83d",
                "#ede9fe",
                "#ddd6fe"
        );

        return page;
    }

    private StackPane createStatusPage() {
        Label heading = new Label("Status and Return");
        heading.setStyle(
                "-fx-font-size: 30px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: #991b1b;"
        );

        TextField statusCarIdField = new TextField();
        TextField returnBookingIdField = new TextField();

        styleTextField(statusCarIdField, "Enter Car ID");
        styleTextField(returnBookingIdField, "Enter Booking ID");

        Button checkBtn = new Button("Check Car Status");
        Button returnBtn = new Button("Return Car");

        styleActionButton(checkBtn, "#ef4444");
        styleActionButton(returnBtn, "#dc2626");

        checkBtn.setOnAction(e -> {
            String result = captureOutput(() ->
                    system.checkCarStatus(statusCarIdField.getText().trim())
            );
            outputArea.appendText(result + "\n\n");
            statusCarIdField.clear();
        });

        returnBtn.setOnAction(e -> {
            String result = captureOutput(() ->
                    system.returnCar(returnBookingIdField.getText().trim())
            );
            outputArea.appendText(result + "\n\n");
            returnBookingIdField.clear();
        });

        GridPane grid = createFormGrid();
        grid.add(createFormLabel("Car ID:"), 0, 0);
        grid.add(statusCarIdField, 1, 0);
        grid.add(checkBtn, 1, 1);
        grid.add(createFormLabel("Booking ID:"), 0, 3);
        grid.add(returnBookingIdField, 1, 3);
        grid.add(returnBtn, 1, 4);

        VBox card = createCardBox("rgba(255,255,255,0.86)");
        card.getChildren().addAll(heading, grid);

        StackPane page = new StackPane(card);
        page.setAlignment(Pos.CENTER_LEFT);
        page.setPadding(new Insets(30));
        setMixedBackground(
                page,
                "https://images.unsplash.com/photo-1511919884226-fd3cad34687c",
                "#fee2e2",
                "#fecaca"
        );

        return page;
    }

    private Label createFormLabel(String text) {
        Label label = new Label(text);
        label.setStyle(
                "-fx-font-size: 20px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: #1f2937;"
        );
        return label;
    }

    private GridPane createFormGrid() {
        GridPane grid = new GridPane();
        grid.setHgap(18);
        grid.setVgap(18);
        return grid;
    }

    private VBox createCardBox(String color) {
        VBox box = new VBox(24);
        box.setPadding(new Insets(32));
        box.setMaxWidth(560);
        box.setStyle(
                "-fx-background-color: " + color + ";" +
                "-fx-background-radius: 24;"
        );
        return box;
    }

    private void styleNavButton(Button button, String color) {
        button.setPrefHeight(48);
        button.setPrefWidth(130);
        button.setStyle(
                "-fx-background-color:" + color + ";" +
                "-fx-text-fill:white;" +
                "-fx-font-size:18px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:12;"
        );
    }

    private void styleActionButton(Button button, String color) {
        button.setStyle(
                "-fx-background-color:" + color + ";" +
                "-fx-text-fill:white;" +
                "-fx-font-size:18px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:12;" +
                "-fx-padding:10 20 10 20;"
        );
    }

    private void styleTextField(TextField field, String prompt) {
        field.setPromptText(prompt);
        field.setPrefWidth(260);
        field.setPrefHeight(42);
        field.setStyle(
                "-fx-font-size:16px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:12;" +
                "-fx-border-radius:12;" +
                "-fx-border-color:#94a3b8;" +
                "-fx-border-width:2;" +
                "-fx-padding:8;"
        );
    }

    private void setMixedBackground(StackPane pane, String imageUrl, String color1, String color2) {
        BackgroundFill fill = new BackgroundFill(
                Color.web(color2),
                CornerRadii.EMPTY,
                Insets.EMPTY
        );

        BackgroundImage bg = new BackgroundImage(
                new Image(imageUrl, 1250, 780, false, true),
                BackgroundRepeat.NO_REPEAT,
                BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.CENTER,
                new BackgroundSize(72, 100, true, true, true, false)
        );

        pane.setBackground(new Background(
                new BackgroundFill[]{fill},
                new BackgroundImage[]{bg}
        ));
    }

    private void setOutputTheme(String titleColor, String areaBg, String borderColor, String box1, String box2) {
        outputLabel.setStyle(
                "-fx-font-size: 18px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: " + titleColor + ";"
        );

        outputArea.setStyle(
                "-fx-font-size: 15px;" +
                "-fx-font-weight: bold;" +
                "-fx-control-inner-background: " + areaBg + ";" +
                "-fx-border-color: " + borderColor + ";" +
                "-fx-border-width: 2;" +
                "-fx-background-radius: 10;" +
                "-fx-border-radius: 10;"
        );

        VBox bottomBox = new VBox(10, outputLabel, outputArea);
        bottomBox.setPadding(new Insets(12));
        bottomBox.setStyle("-fx-background-color: linear-gradient(to right, " + box1 + ", " + box2 + ");");
        root.setBottom(bottomBox);
    }

    private String captureOutput(Runnable action) {
        PrintStream oldOut = System.out;
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        PrintStream tempOut = new PrintStream(outputStream);

        System.setOut(tempOut);

        try {
            action.run();
        } finally {
            System.out.flush();
            System.setOut(oldOut);
        }

        String result = outputStream.toString().trim();

        if (result.equals("")) {
            return "Action completed.";
        }

        return result;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
