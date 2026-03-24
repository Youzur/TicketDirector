package com.app.jimldirector;

import java.awt.Desktop;
import java.io.FileWriter;
import java.io.IOException;

import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;

import java.io.File;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.ResourceBundle;

public class MenuController implements Initializable {

    // TextFields
    @FXML
    private TextField locationTextField;
    @FXML
    private TextField ticketTextField;

    // ListViews
    @FXML
    private ListView ticketListView;

    // Variables
    static private String directoryPath;
    static private String selectedFolder;
    static private List<String> folders = new ArrayList<>();
    static private ObservableList<String> observableList;
    static private ObservableList<String> filteredObservableList;
    static private String filePath = "path.txt";

    @Override
    public void initialize(URL location, ResourceBundle resources) {

        // Load cache of previously entered Folder Path
        observableList = FXCollections.observableArrayList(folders);
        try {
            locationTextField.setText(new String(Files.readAllBytes(Paths.get(filePath))));
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Listener to when entering new Folder Path
        locationTextField.textProperty().addListener(new ChangeListener<String>() {
            @Override
            public void changed(ObservableValue<? extends String> observableValue, String s, String t1) {
                cacheLocationPath();
            }
        });

        // Filter ListView according to ticket in search TextField
        ticketTextField.textProperty().addListener(new ChangeListener<String>() {
            @Override
            public void changed(ObservableValue<? extends String> observableValue, String s, String t1) {
                List<String> filteredList;
                if (folders.contains(t1)) {
                    filteredList = new ArrayList<>();
                    filteredList.add(t1);
                } else {
                    filteredList = folders;
                }
                observableList = FXCollections.observableArrayList(filteredList);
                ticketListView.setItems(observableList);
            }
        });

        // Selectable item in ListView
        ticketListView.setOnMouseClicked(event -> {
            selectedFolder = (String) ticketListView.getSelectionModel().getSelectedItem();
        });
    }

    @FXML
    void handleRefresh() {
        folders = new ArrayList<>();
        directoryPath = locationTextField.getText().replace("/", "\\");

        if (locationTextField.getText() != null) {
            File directory = new File(directoryPath);
            if (directory.isDirectory()) {
                File[] filesAndDirs = directory.listFiles();

                for (File fileOrDir : filesAndDirs) {
                    if (fileOrDir.isDirectory()) {
                        folders.add(fileOrDir.getName());
                    }
                }
                observableList = FXCollections.observableArrayList(folders);
                ticketListView.setItems(observableList);
            } else {
                System.out.println("The specified path is not a directory");
            }
        }
        ticketTextField.setText("");
    }

    @FXML
    void openFolder() {
        // Specify the path to the folder you want to open
        String folderPath = directoryPath + "\\" + selectedFolder;
        System.out.println(folderPath);

        // Create a File object representing the folder
        File folder = new File(folderPath);

        // Check if the Desktop is supported
        if (Desktop.isDesktopSupported()) {
            Desktop desktop = Desktop.getDesktop();
            try {
                // Open the folder using the default system file manager
                desktop.open(folder);
            } catch (IOException e) {
                e.printStackTrace();
            }
        } else {
            // Desktop is not supported, handle this case accordingly
            System.out.println("Desktop is not supported on this platform.");
        }
    }

    @FXML
    void externalPage() {
        String websiteUTL = "https://jira.ajdc.sony.co.jp/browse/" + selectedFolder;

        try {
            // Create a URI object from the website URL
            URI uri = new URI(websiteUTL);

            // Check if the Desktop class is supported (available)
            if (Desktop.isDesktopSupported()) {
                // Get the Desktop instance
                Desktop desktop = Desktop.getDesktop();

                // Open the default web browser and navigate to the URL
                desktop.browse(uri);
            } else {
                System.out.println("Desktop not supported. Please open the website manually.");
            }
        } catch (IOException | URISyntaxException e) {
            e.printStackTrace();
        }
    }

    private void cacheLocationPath() {
        try {
            FileWriter fileWriter = new FileWriter(filePath);
            fileWriter.write(locationTextField.getText());
            fileWriter.close();
        } catch (IOException ioException) {
            ioException.printStackTrace();
        }
    }

    public void init() {
        try {
            directoryPath = Arrays.toString(Files.readAllBytes(Paths.get(filePath))).replace("/", "\\");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        File directory = new File(directoryPath);
        if (directory.isDirectory()) {
            File[] filesAndDirs = directory.listFiles();

            for (File fileOrDir : filesAndDirs) {
                if (fileOrDir.isDirectory()) {
                    folders.add(fileOrDir.getName());
                }
            }
            observableList = FXCollections.observableArrayList(folders);
            ticketListView.setItems(observableList);
        } else {
            System.out.println("The specified path is not a directory");
        }
    }
}
