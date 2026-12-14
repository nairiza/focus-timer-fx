package com.nairiza.focustimer.model;

/**
 * Motor puro de logica Pomodoro.
 * No depende de JavaFX: controla transiciones, validaciones y progreso de forma aislada.
 */
public class PomodoroEngine {

    public static final int MIN_MINUTES = 1;
    public static final int MAX_MINUTES = 180;
    public static final int DEFAULT_FOCUS_MINUTES = 25;
    public static final int DEFAULT_BREAK_MINUTES = 5;

    private final int focusDurationSeconds;
    private final int breakDurationSeconds;

    private TimerState state;
    private TimerState stateBeforePause;
    private int remainingSeconds;
    private int completedFocusSessions;

    public PomodoroEngine() {
        this(DEFAULT_FOCUS_MINUTES, DEFAULT_BREAK_MINUTES);
    }

    public PomodoroEngine(int focusMinutes, int breakMinutes) {
        validateMinutes(focusMinutes, "Tiempo de enfoque");
        validateMinutes(breakMinutes, "Tiempo de descanso");

        this.focusDurationSeconds = focusMinutes * 60;
        this.breakDurationSeconds = breakMinutes * 60;
        this.state = TimerState.IDLE;
        this.stateBeforePause = null;
        this.remainingSeconds = this.focusDurationSeconds;
        this.completedFocusSessions = 0;
    }

    private static void validateMinutes(int minutes, String fieldName) {
        if (minutes < MIN_MINUTES || minutes > MAX_MINUTES) {
            throw new IllegalArgumentException(
                String.format(
                    "%s debe estar entre %d y %d minutos (recibido: %d).",
                    fieldName, MIN_MINUTES, MAX_MINUTES, minutes
                )
            );
        }
    }

    public boolean start() {
        if (state == TimerState.IDLE) {
            state = TimerState.FOCUS;
            remainingSeconds = focusDurationSeconds;
            return true;
        }
        if (state == TimerState.PAUSED) {
            return resume();
        }
        return false;
    }

    public boolean pause() {
        if (state != TimerState.FOCUS && state != TimerState.BREAK) {
            return false;
        }
        stateBeforePause = state;
        state = TimerState.PAUSED;
        return true;
    }

    public boolean resume() {
        if (state != TimerState.PAUSED || stateBeforePause == null) {
            return false;
        }
        state = stateBeforePause;
        stateBeforePause = null;
        return true;
    }

    public void reset() {
        state = TimerState.IDLE;
        stateBeforePause = null;
        remainingSeconds = focusDurationSeconds;
    }

    /**
     * Avanza el temporizador exactamente 1 segundo.
     *
     * @return true si el segundo provoco un cambio de fase (FOCUS <-> BREAK), false en caso contrario.
     */
    public boolean tick() {
        if (state != TimerState.FOCUS && state != TimerState.BREAK) {
            return false;
        }

        remainingSeconds--;

        if (remainingSeconds <= 0) {
            if (state == TimerState.FOCUS) {
                completedFocusSessions++;
                state = TimerState.BREAK;
                remainingSeconds = breakDurationSeconds;
            } else {
                state = TimerState.FOCUS;
                remainingSeconds = focusDurationSeconds;
            }
            return true;
        }

        return false;
    }

    public TimerState getState() {
        return state;
    }

    public int getRemainingSeconds() {
        return remainingSeconds;
    }

    public int getCompletedFocusSessions() {
        return completedFocusSessions;
    }

    public int getFocusDurationSeconds() {
        return focusDurationSeconds;
    }

    public int getBreakDurationSeconds() {
        return breakDurationSeconds;
    }

    public String getFormattedTime() {
        int minutes = remainingSeconds / 60;
        int seconds = remainingSeconds % 60;
        return String.format("%02d:%02d", minutes, seconds);
    }

    public double getProgress() {
        if (state == TimerState.IDLE) {
            return 0.0;
        }
        TimerState referenceState = (state == TimerState.PAUSED) ? stateBeforePause : state;
        int totalSeconds = (referenceState == TimerState.BREAK) ? breakDurationSeconds : focusDurationSeconds;
        double elapsed = totalSeconds - remainingSeconds;
        return Math.clamp(elapsed / totalSeconds, 0.0, 1.0);
    }
}