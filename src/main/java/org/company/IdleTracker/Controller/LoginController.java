package org.company.IdleTracker.Controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class LoginController {

    private final ApplicationContext applicationContext;

    @FXML
    public TextField usernameField;
    @FXML
    public TextField passwordField;

    public LoginController(ApplicationContext applicationContext) {
        this.applicationContext = applicationContext;
    }

    @FXML
    public void handleLogin() {
        String username = usernameField.getText();
        String password = passwordField.getText();

        // Hardcoded credentials
        if ("admin".equals(username) && "password".equals(password)) {
            System.out.println("Login Successful");
            openDashboard();
        } else {
            System.out.println("Login Failed");
            // Show error alert if needed
        }
    }

    private void openDashboard() {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/View/dashboard.fxml"));
            fxmlLoader.setControllerFactory(applicationContext::getBean);
            Parent parent = fxmlLoader.load();

            Stage stage = (Stage) usernameField.getScene().getWindow();
            stage.setTitle("Idle Tracker Dashboard");
            stage.setScene(new Scene(parent, 600, 400));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
