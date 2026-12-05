/*
 * File: App.java
 * Author: Lengyel Péter
 * Copyright: 2026, Lengyel Péter
 * Group: IIE
 * Date: 2026-12-05
 * Github: https://github.com/lepp-sd/
 * Licenc: MIT
 */

package com.example;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * JavaFX App
 */
public class App extends Application {

    private static Scene scene;
    public static Stage currentStage;

    @Override
    public void start(Stage stage) throws IOException {
        currentStage = stage;
        scene = new Scene(loadFXML("mainScene"), 640, 480);
        stage.setTitle("Négyzet alapú gúla térfogata");
        stage.setScene(scene);
        stage.show();
    }

    static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }

    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml + ".fxml"));
        return fxmlLoader.load();
    }

    public static void main(String[] args) {
        launch();
    }

}
