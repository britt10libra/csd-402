/*
 * Brittany Smith
 * CSD 402 - Java for Programmers
 * Module 11.2 Assignment
 * Purpose: Demonstrates JavaFX HBox and VBox
 * layout panes using an insurance claim interface.
 */

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.ComboBox;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.layout.Priority;
import javafx.stage.Stage;

public class HBoxVBoxDemo extends Application {

    @Override
    public void start(Stage primaryStage) {

        // Create the application heading.
        Label heading = new Label("Insurance Claim Management");
        heading.setStyle(
            "-fx-font-size: 20px; -fx-font-weight: bold;"
        );

        // Create claim information fields.
        Label claimLabel = new Label("Claim Number:");
        TextField claimNumber = new TextField();
        claimNumber.setPromptText("Enter claim number");

        Label nameLabel = new Label("Policyholder Name:");
        TextField policyholderName = new TextField();
        policyholderName.setPromptText("Enter policyholder name");

        Label statusLabel = new Label("Claim Status:");
        ComboBox<String> claimStatus = new ComboBox<>();

        claimStatus.getItems().addAll(
            "Open", "Under Review", "Closed"
        );
        claimStatus.setValue("Open");
        claimStatus.setMaxWidth(Double.MAX_VALUE);

        // Create action buttons and a feedback label.
        Button saveButton = new Button("Save");
        Button clearButton = new Button("Clear");
        Button exitButton = new Button("Exit");

        Label feedback = new Label();
        feedback.setWrapText(true);

        // Validate required fields before confirming input.
        saveButton.setOnAction(event -> {
            if (claimNumber.getText().trim().isEmpty()
                    || policyholderName.getText().trim().isEmpty()) {

                feedback.setText(
                    "Please complete all required fields."
                );
            } else {
                feedback.setText(
                    "Claim information accepted: "
                    + claimNumber.getText().trim()
                );
            }
        });

        // Reset all fields to their original values.
        clearButton.setOnAction(event -> {
            claimNumber.clear();
            policyholderName.clear();
            claimStatus.setValue("Open");
            feedback.setText("");
            claimNumber.requestFocus();
        });

        // Close the application window.
        exitButton.setOnAction(event -> primaryStage.close());

        // HBox arranges the buttons horizontally.
        // Spacing separates the individual buttons.
        HBox buttonBox = new HBox(
            10, saveButton, clearButton, exitButton
        );
        buttonBox.setAlignment(Pos.CENTER);

        // Allow buttons to share additional horizontal space.
        HBox.setHgrow(saveButton, Priority.ALWAYS);
        HBox.setHgrow(clearButton, Priority.ALWAYS);
        HBox.setHgrow(exitButton, Priority.ALWAYS);

        saveButton.setMaxWidth(Double.MAX_VALUE);
        clearButton.setMaxWidth(Double.MAX_VALUE);
        exitButton.setMaxWidth(Double.MAX_VALUE);

        // VBox arranges the form components vertically.
        // Padding creates space around the interface.
        VBox mainLayout = new VBox(
            10,
            heading,
            claimLabel,
            claimNumber,
            nameLabel,
            policyholderName,
            statusLabel,
            claimStatus,
            buttonBox,
            feedback
        );

        mainLayout.setPadding(new Insets(20));
        mainLayout.setAlignment(Pos.TOP_LEFT);
        mainLayout.setFillWidth(true);

        // Create the scene and display the application.
        Scene scene = new Scene(mainLayout, 420, 380);

        primaryStage.setTitle("HBox and VBox Demonstration");
        primaryStage.setScene(scene);
        primaryStage.setMinWidth(360);
        primaryStage.setMinHeight(380);
        primaryStage.show();
    }

    // Launch the JavaFX application.
    public static void main(String[] args) {
        launch(args);
    }
}
