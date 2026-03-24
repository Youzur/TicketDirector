package com.app.jimldirector;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class JIMLDirectorApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(JIMLDirectorApplication.class.getResource("menu-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load());

        MenuController menuController = new MenuController();
        menuController.init();

        stage.setTitle("JIML Folder Director");
        stage.setScene(scene);
        stage.show();
        stage.setResizable(false);
    }

    public static void main(String[] args) {
        launch();
    }
}