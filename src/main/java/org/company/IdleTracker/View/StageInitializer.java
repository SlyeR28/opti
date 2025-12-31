package org.company.IdleTracker.View;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationListener;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class StageInitializer implements ApplicationListener<StageInitializer.StageReadyEvent> {

    private final String applicationTitle;
    private final ApplicationContext applicationContext;

    public StageInitializer(@Value("${spring.application.ui.title:Idle Tracker}") String applicationTitle,
            ApplicationContext applicationContext) {
        this.applicationTitle = applicationTitle;
        this.applicationContext = applicationContext;
    }

    @Override
    public void onApplicationEvent(StageReadyEvent event) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(new ClassPathResource("/View/login.fxml").getURL());
            fxmlLoader.setControllerFactory(applicationContext::getBean);
            Parent parent = fxmlLoader.load();

            Stage stage = event.getStage();
            stage.setTitle(applicationTitle);
            stage.setScene(new Scene(parent, 600, 400));
            stage.show();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static class StageReadyEvent extends org.springframework.context.ApplicationEvent {
        private final Stage stage;

        public StageReadyEvent(Stage stage) {
            super(stage);
            this.stage = stage;
        }

        public Stage getStage() {
            return stage;
        }
    }
}
