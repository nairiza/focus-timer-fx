package com.nairiza.focustimer.view;

import com.nairiza.focustimer.model.TimerState;
import javafx.animation.ScaleTransition;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.util.Duration;

/**
 * Vista pura de JavaFX.
 * Se encarga unicamente de construir los nodos visuales y reflejar el estado recibido.
 */
public class TimerView {

    private static final String[] STATE_CLASSES = {
        "state-idle", "state-focus", "state-break", "state-paused"
    };

    private final VBox root;
    private final Label titleLabel;
    private final Label stateBadge;
    private final Label timeLabel;
    private final ProgressBar progressBar;
    private final Label sessionsLabel;
    private final Button primaryButton;
    private final Button resetButton;

    public TimerView() {
        this.titleLabel = new Label("FOCUS TIMER");
        this.titleLabel.getStyleClass().add("app-title");

        this.stateBadge = new Label();
        this.stateBadge.getStyleClass().add("state-badge");

        this.timeLabel = new Label("25:00");
        this.timeLabel.getStyleClass().add("timer-display");

        this.progressBar = new ProgressBar(0.0);
        this.progressBar.setMaxWidth(Double.MAX_VALUE);
        this.progressBar.getStyleClass().add("timer-progress");

        this.sessionsLabel = new Label("Sesiones completadas: 0");
        this.sessionsLabel.getStyleClass().add("sessions-label");

        this.primaryButton = new Button("Iniciar");
        this.primaryButton.getStyleClass().addAll("action-button", "primary-button");

        this.resetButton = new Button("Reiniciar");
        this.resetButton.getStyleClass().addAll("action-button", "secondary-button");

        HBox controlsBox = new HBox(12, primaryButton, resetButton);
        controlsBox.setAlignment(Pos.CENTER);

        VBox card = new VBox(20, stateBadge, timeLabel, progressBar, controlsBox, sessionsLabel);
        card.setAlignment(Pos.CENTER);
        card.getStyleClass().add("timer-card");

        this.root = new VBox(18, titleLabel, card);
        this.root.setAlignment(Pos.CENTER);
        this.root.setPadding(new Insets(28));
        this.root.getStyleClass().add("app-root");
    }

    public Parent getRoot() {
        return root;
    }

    public Button getPrimaryButton() {
        return primaryButton;
    }

    public Button getResetButton() {
        return resetButton;
    }

    public void render(String formattedTime, TimerState state, double progress, int completedSessions) {
        timeLabel.setText(formattedTime);
        stateBadge.setText(state.getLabel().toUpperCase());
        progressBar.setProgress(progress);
        sessionsLabel.setText("Sesiones completadas: " + completedSessions);

        String primaryText = switch (state) {
            case IDLE -> "Iniciar";
            case FOCUS, BREAK -> "Pausar";
            case PAUSED -> "Reanudar";
        };
        primaryButton.setText(primaryText);
        resetButton.setDisable(state == TimerState.IDLE);

        applyStateStyle(state);
    }

    public void playPhaseChangeFeedback() {
        ScaleTransition pulse = new ScaleTransition(Duration.millis(180), timeLabel);
        pulse.setFromX(1.0);
        pulse.setFromY(1.0);
        pulse.setToX(1.08);
        pulse.setToY(1.08);
        pulse.setAutoReverse(true);
        pulse.setCycleCount(2);
        pulse.play();
    }

    private void applyStateStyle(TimerState state) {
        root.getStyleClass().removeAll(STATE_CLASSES);
        String activeClass = switch (state) {
            case IDLE -> "state-idle";
            case FOCUS -> "state-focus";
            case BREAK -> "state-break";
            case PAUSED -> "state-paused";
        };
        root.getStyleClass().add(activeClass);
    }
}