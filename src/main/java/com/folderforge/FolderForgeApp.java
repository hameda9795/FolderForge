package com.folderforge;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.DirectoryChooser;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.scene.paint.Color;
import javafx.scene.effect.DropShadow;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;

/**
 * FolderForge - A beautiful desktop application for organized file storage
 *
 * Features:
 * - Set a master path for file organization
 * - Create named folders
 * - Upload and organize multiple files
 * - Modern and intuitive UI/UX
 */
public class FolderForgeApp extends Application {

    private TextField masterPathField;
    private TextField folderNameField;
    private ListView<String> fileListView;
    private List<File> selectedFiles;
    private Label statusLabel;

    @Override
    public void start(Stage primaryStage) {
        selectedFiles = new ArrayList<>();

        // Main container
        VBox root = new VBox(20);
        root.setPadding(new Insets(30));
        root.setStyle("-fx-background-color: linear-gradient(to bottom, #667eea 0%, #764ba2 100%);");

        // Title
        Label titleLabel = new Label("FolderForge");
        titleLabel.setStyle("-fx-font-size: 36px; -fx-font-weight: bold; -fx-text-fill: white;");

        Label subtitleLabel = new Label("Organize your files with style");
        subtitleLabel.setStyle("-fx-font-size: 14px; -fx-text-fill: rgba(255, 255, 255, 0.8);");

        VBox headerBox = new VBox(5, titleLabel, subtitleLabel);
        headerBox.setAlignment(Pos.CENTER);

        // Main content card
        VBox contentCard = new VBox(20);
        contentCard.setPadding(new Insets(30));
        contentCard.setStyle(
            "-fx-background-color: white; " +
            "-fx-background-radius: 15; " +
            "-fx-effect: dropshadow(gaussian, rgba(0, 0, 0, 0.2), 20, 0, 0, 5);"
        );

        // Master Path Section
        VBox masterPathSection = createMasterPathSection(primaryStage);

        // Separator
        Separator separator1 = new Separator();
        separator1.setPadding(new Insets(10, 0, 10, 0));

        // Folder Name Section
        VBox folderNameSection = createFolderNameSection();

        // Separator
        Separator separator2 = new Separator();
        separator2.setPadding(new Insets(10, 0, 10, 0));

        // File Upload Section
        VBox fileUploadSection = createFileUploadSection(primaryStage);

        // Save Button
        Button saveButton = new Button("Save Files");
        saveButton.setStyle(
            "-fx-background-color: linear-gradient(to right, #667eea, #764ba2); " +
            "-fx-text-fill: white; " +
            "-fx-font-size: 16px; " +
            "-fx-font-weight: bold; " +
            "-fx-padding: 15 40; " +
            "-fx-background-radius: 25; " +
            "-fx-cursor: hand;"
        );
        saveButton.setMaxWidth(Double.MAX_VALUE);
        saveButton.setOnAction(e -> handleSave());

        // Add hover effect
        saveButton.setOnMouseEntered(e ->
            saveButton.setStyle(
                "-fx-background-color: linear-gradient(to right, #764ba2, #667eea); " +
                "-fx-text-fill: white; " +
                "-fx-font-size: 16px; " +
                "-fx-font-weight: bold; " +
                "-fx-padding: 15 40; " +
                "-fx-background-radius: 25; " +
                "-fx-cursor: hand; " +
                "-fx-effect: dropshadow(gaussian, rgba(0, 0, 0, 0.3), 10, 0, 0, 3);"
            )
        );
        saveButton.setOnMouseExited(e ->
            saveButton.setStyle(
                "-fx-background-color: linear-gradient(to right, #667eea, #764ba2); " +
                "-fx-text-fill: white; " +
                "-fx-font-size: 16px; " +
                "-fx-font-weight: bold; " +
                "-fx-padding: 15 40; " +
                "-fx-background-radius: 25; " +
                "-fx-cursor: hand;"
            )
        );

        // Status Label
        statusLabel = new Label("");
        statusLabel.setStyle("-fx-font-size: 12px; -fx-text-fill: #666;");
        statusLabel.setAlignment(Pos.CENTER);
        statusLabel.setMaxWidth(Double.MAX_VALUE);

        // Add all sections to content card
        contentCard.getChildren().addAll(
            masterPathSection,
            separator1,
            folderNameSection,
            separator2,
            fileUploadSection,
            saveButton,
            statusLabel
        );

        // Add to root
        root.getChildren().addAll(headerBox, contentCard);

        // Scene setup
        Scene scene = new Scene(root, 700, 800);
        primaryStage.setTitle("FolderForge - File Organization Made Beautiful");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private VBox createMasterPathSection(Stage stage) {
        Label label = new Label("Master Path");
        label.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-text-fill: #333;");

        masterPathField = new TextField();
        masterPathField.setPromptText("Select the master directory path...");
        masterPathField.setEditable(false);
        masterPathField.setStyle(
            "-fx-font-size: 13px; " +
            "-fx-padding: 10; " +
            "-fx-background-radius: 5; " +
            "-fx-border-color: #ddd; " +
            "-fx-border-radius: 5;"
        );

        Button browseButton = new Button("Browse");
        browseButton.setStyle(
            "-fx-background-color: #667eea; " +
            "-fx-text-fill: white; " +
            "-fx-font-size: 13px; " +
            "-fx-padding: 10 20; " +
            "-fx-background-radius: 5; " +
            "-fx-cursor: hand;"
        );
        browseButton.setOnAction(e -> {
            DirectoryChooser directoryChooser = new DirectoryChooser();
            directoryChooser.setTitle("Select Master Directory");
            File selectedDirectory = directoryChooser.showDialog(stage);
            if (selectedDirectory != null) {
                masterPathField.setText(selectedDirectory.getAbsolutePath());
            }
        });

        HBox pathBox = new HBox(10, masterPathField, browseButton);
        HBox.setHgrow(masterPathField, Priority.ALWAYS);

        VBox section = new VBox(10, label, pathBox);
        return section;
    }

    private VBox createFolderNameSection() {
        Label label = new Label("Folder Name");
        label.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-text-fill: #333;");

        folderNameField = new TextField();
        folderNameField.setPromptText("Enter folder name...");
        folderNameField.setStyle(
            "-fx-font-size: 13px; " +
            "-fx-padding: 10; " +
            "-fx-background-radius: 5; " +
            "-fx-border-color: #ddd; " +
            "-fx-border-radius: 5;"
        );

        VBox section = new VBox(10, label, folderNameField);
        return section;
    }

    private VBox createFileUploadSection(Stage stage) {
        Label label = new Label("Files to Upload");
        label.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-text-fill: #333;");

        fileListView = new ListView<>();
        fileListView.setPrefHeight(200);
        fileListView.setStyle(
            "-fx-background-radius: 5; " +
            "-fx-border-color: #ddd; " +
            "-fx-border-radius: 5;"
        );

        Button addFilesButton = new Button("Add Files");
        addFilesButton.setStyle(
            "-fx-background-color: #667eea; " +
            "-fx-text-fill: white; " +
            "-fx-font-size: 13px; " +
            "-fx-padding: 10 20; " +
            "-fx-background-radius: 5; " +
            "-fx-cursor: hand;"
        );
        addFilesButton.setOnAction(e -> {
            FileChooser fileChooser = new FileChooser();
            fileChooser.setTitle("Select Files to Upload");
            List<File> files = fileChooser.showOpenMultipleDialog(stage);
            if (files != null && !files.isEmpty()) {
                selectedFiles.addAll(files);
                updateFileList();
            }
        });

        Button removeButton = new Button("Remove Selected");
        removeButton.setStyle(
            "-fx-background-color: #e74c3c; " +
            "-fx-text-fill: white; " +
            "-fx-font-size: 13px; " +
            "-fx-padding: 10 20; " +
            "-fx-background-radius: 5; " +
            "-fx-cursor: hand;"
        );
        removeButton.setOnAction(e -> {
            String selected = fileListView.getSelectionModel().getSelectedItem();
            if (selected != null) {
                selectedFiles.removeIf(file -> file.getName().equals(selected));
                updateFileList();
            }
        });

        Button clearButton = new Button("Clear All");
        clearButton.setStyle(
            "-fx-background-color: #95a5a6; " +
            "-fx-text-fill: white; " +
            "-fx-font-size: 13px; " +
            "-fx-padding: 10 20; " +
            "-fx-background-radius: 5; " +
            "-fx-cursor: hand;"
        );
        clearButton.setOnAction(e -> {
            selectedFiles.clear();
            updateFileList();
        });

        HBox buttonBox = new HBox(10, addFilesButton, removeButton, clearButton);

        VBox section = new VBox(10, label, fileListView, buttonBox);
        return section;
    }

    private void updateFileList() {
        fileListView.getItems().clear();
        for (File file : selectedFiles) {
            fileListView.getItems().add(file.getName());
        }
    }

    private void handleSave() {
        // Validate inputs
        String masterPath = masterPathField.getText();
        String folderName = folderNameField.getText();

        if (masterPath.isEmpty()) {
            showError("Please select a master path");
            return;
        }

        if (folderName.isEmpty()) {
            showError("Please enter a folder name");
            return;
        }

        if (selectedFiles.isEmpty()) {
            showError("Please add at least one file");
            return;
        }

        try {
            // Create the new folder
            Path targetPath = Path.of(masterPath, folderName);
            Files.createDirectories(targetPath);

            // Copy files to the new folder
            int successCount = 0;
            for (File file : selectedFiles) {
                Path source = file.toPath();
                Path destination = targetPath.resolve(file.getName());
                Files.copy(source, destination, StandardCopyOption.REPLACE_EXISTING);
                successCount++;
            }

            // Show success message
            showSuccess(String.format("Successfully saved %d file(s) to: %s",
                successCount, targetPath.toString()));

            // Clear the form
            folderNameField.clear();
            selectedFiles.clear();
            updateFileList();

        } catch (IOException e) {
            showError("Error saving files: " + e.getMessage());
        }
    }

    private void showError(String message) {
        statusLabel.setStyle("-fx-font-size: 12px; -fx-text-fill: #e74c3c; -fx-font-weight: bold;");
        statusLabel.setText("❌ " + message);
    }

    private void showSuccess(String message) {
        statusLabel.setStyle("-fx-font-size: 12px; -fx-text-fill: #27ae60; -fx-font-weight: bold;");
        statusLabel.setText("✅ " + message);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
