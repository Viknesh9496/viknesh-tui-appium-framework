package com.tui.challenge.steps;

import com.tui.challenge.driver.DriverManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;

public class Hooks {
    @Before
    public void startApp() {
        DriverManager.start();
    }

    @After
    public void stopApp(Scenario scenario) {
        try {
            if (DriverManager.get() != null) {
                byte[] screenshot = DriverManager.get().getScreenshotAs(OutputType.BYTES);
                scenario.attach(screenshot, "image/png", scenario.getName());
            }
        } finally {
            DriverManager.quit();
        }
    }
}
