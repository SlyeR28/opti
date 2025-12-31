package org.company.IdleTracker;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.stage.Stage;
import org.company.IdleTracker.View.StageInitializer;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ApplicationContextInitializer;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.GenericApplicationContext;

@SpringBootApplication
public class OptimizationAssigmentApplication extends Application {

    private ConfigurableApplicationContext context;

    @Override
    public void init() {
        ApplicationContextInitializer<GenericApplicationContext> initializer = (context) -> {
            context.registerBean(Application.class, () -> OptimizationAssigmentApplication.this);
            context.registerBean(Parameters.class, this::getParameters);
        };
        this.context = new SpringApplicationBuilder()
                .sources(OptimizationAssigmentApplication.class)
                .initializers(initializer)
                .headless(false)
                .run(getParameters().getRaw().toArray(new String[0]));

    }

    @Override
    public void start(Stage stage) throws Exception {
        this.context.publishEvent(new StageInitializer.StageReadyEvent(stage));

    }

    @Override
    public void stop() throws Exception {
        this.context.close();
        Platform.exit();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
