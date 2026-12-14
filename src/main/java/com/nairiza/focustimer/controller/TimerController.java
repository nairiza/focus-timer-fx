package com.nairiza.focustimer.controller;

import com.nairiza.focustimer.model.PomodoroEngine;
import com.nairiza.focustimer.model.TimerState;
import com.nairiza.focustimer.view.TimerView;
import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;

import java.util.Objects;

/**
 * Controlador MVC.
 * Traduce eventos de la interfaz en acciones sobre PomodoroEngine y coordina el reloj.
 */
public class TimerController {

    private final PomodoroEngine engine;
    private final TimerView view;
    private final Timeline timeline;

    public TimerController(PomodoroEngine engine, TimerView view) {
        this.engine = Objects.requireNonNull(engine, "PomodoroEngine no puede ser nulo.");
        this.view = Objects.requireNonNull(view, "TimerView no puede ser nulo.");

        this.timeline = new Timeline(new KeyFrame(Duration.seconds(1), event -> handleTick()));
        this.timeline.setCycleCount(Animation.INDEFINITE);

        bindEvents();
        syncView();
    }

    private void bindEvents() {
        view.getPrimaryButton().setOnAction(event -> handleStartOrPause());
        view.getResetButton().setOnAction(event -> handleReset());
    }

    private void handleStartOrPause() {
        TimerState currentState = engine.getState();

        if (currentState == TimerState.FOCUS || currentState == TimerState.BREAK) {
            if (engine.pause()) {
                timeline.stop();
            }
        } else if (engine.start()) {
            timeline.playFromStart();
        }

        syncView();
    }

    private void handleReset() {
        timeline.stop();
        engine.reset();
        syncView();
    }

    private void handleTick() {
        boolean phaseChanged = engine.tick();
        syncView();

        if (phaseChanged) {
            view.playPhaseChangeFeedback();
        }
    }

    private void syncView() {
        view.render(
            engine.getFormattedTime(),
            engine.getState(),
            engine.getProgress(),
            engine.getCompletedFocusSessions()
        );
    }

    public void shutdown() {
        timeline.stop();
    }
}