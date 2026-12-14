package com.nairiza.focustimer;

import com.nairiza.focustimer.controller.TimerController;
import com.nairiza.focustimer.model.PomodoroEngine;
import com.nairiza.focustimer.view.TimerView;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.net.URL;

/**
 * Punto de entrada de la aplicacion JavaFX.
 */
public class App extends Application {

    private static final double WINDOW_WIDTH = 400;
    private static final double WINDOW_HEIGHT = 440;
    private static final String STYLESHEET_PATH = "/styles/dark-theme.css";

    private TimerController controller;

    @Override
    public void start(Stage stage) {
        PomodoroEngine engine = new PomodoroEngine();
        TimerView view = new TimerView();
        this.controller = new TimerController(engine, view);

        Scene scene = new Scene(view.getRoot(), WINDOW_WIDTH, WINDOW_HEIGHT);
        applyStylesheet(scene);

        stage.setTitle("Focus Timer FX");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.setOnCloseRequest(event -> controller.shutdown());
        stage.show();
    }

    @Override
    public void stop() {
        if (controller != null) {
            controller.shutdown();
        }
    }

    private void applyStylesheet(Scene scene) {
        URL cssUrl = getClass().getResource(STYLESHEET_PATH);
        if (cssUrl != null) {
            scene.getStylesheets().add(cssUrl.toExternalForm());
        } else {
            System.err.println("Advertencia: no se encontro la hoja de estilos " + STYLESHEET_PATH);
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}