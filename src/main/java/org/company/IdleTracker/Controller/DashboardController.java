package org.company.IdleTracker.Controller;


import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.Alert;

import org.company.IdleTracker.service.ApiService;
import org.company.IdleTracker.service.IdleDetectionService;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.LocalTime;
import java.util.Timer;
import java.util.TimerTask;

@Component
public class DashboardController {

    private final IdleDetectionService idleDetectionService;
    private final ApiService apiService;

    @FXML
    public Label timerLabel;

    private Timer appTimer;
    private LocalTime startTime;
    private volatile boolean isMonitoring = false;
    private Thread monitoringThread;

    public DashboardController(IdleDetectionService idleDetectionService, ApiService apiService) {
        this.idleDetectionService = idleDetectionService;
        this.apiService = apiService;
    }

    @FXML
    public void initialize() {
        startTimer();
    }

    private void startTimer() {
        startTime = LocalTime.now();
        appTimer = new Timer(true);
        appTimer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                Platform.runLater(() -> {
                    Duration duration = Duration.between(startTime, LocalTime.now());
                    long seconds = duration.getSeconds();
                    timerLabel.setText(
                            String.format("%02d:%02d:%02d", seconds / 3600, (seconds % 3600) / 60, seconds % 60));
                });
            }
        }, 0, 1000);
    }

    @FXML
    public void handleStart() {
        if (isMonitoring)
            return;

        isMonitoring = true;
        System.out.println("Starting Idle Monitoring...");

        monitoringThread = new Thread(() -> {
            boolean isIdle = idleDetectionService.checkIdle(10);

            if (isIdle && isMonitoring) {
                Platform.runLater(() -> {
                    showIdleNotification();
                    apiService.notifyIdleState();
                });
                isMonitoring = false;
            }
        });
        monitoringThread.setDaemon(true);
        monitoringThread.start();
    }

    @FXML
    public void handleStop() {
        isMonitoring = false;
        if (monitoringThread != null) {
            monitoringThread.interrupt();
        }
        System.out.println("Stopped Monitoring.");
    }

    private void showIdleNotification() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Idle Notification");
        alert.setHeaderText(null);
        alert.setContentText("Desktop is in idle state");
        alert.show();
    }
}
