package com.nairiza.focustimer.model;

/**
 * Estados validos de la maquina de estados del temporizador Pomodoro.
 */
public enum TimerState {
    IDLE("Listo"),
    FOCUS("Enfoque"),
    BREAK("Descanso"),
    PAUSED("Pausado");

    private final String label;

    TimerState(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}