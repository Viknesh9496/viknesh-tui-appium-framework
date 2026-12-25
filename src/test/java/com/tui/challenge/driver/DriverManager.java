package com.tui.challenge.driver;

import com.tui.challenge.config.Config;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.nio.file.Path;
import java.time.Duration;

public final class DriverManager {
    private static final Logger LOG = LoggerFactory.getLogger(DriverManager.class);
    private static final ThreadLocal<AndroidDriver> DRIVER = new ThreadLocal<>();

    private DriverManager() { }

    public static void start() {
        UiAutomator2Options options = new UiAutomator2Options()
                .setDeviceName(Config.get("device.name"))
                .setApp(Path.of(Config.get("app.path")).toAbsolutePath().toString())
                .setUiautomator2ServerInstallTimeout(Duration.ofSeconds(120))
                .setAdbExecTimeout(Duration.ofSeconds(120));
        try {
            URL server = URI.create(Config.get("appium.url")).toURL();
            DRIVER.set(new AndroidDriver(server, options));
            LOG.info("Appium session started");
        } catch (MalformedURLException e) {
            throw new IllegalStateException("Invalid appium.url", e);
        }
    }

    public static AndroidDriver get() {
        return DRIVER.get();
    }

    public static void quit() {
        if (DRIVER.get() != null) {
            DRIVER.get().quit();
            DRIVER.remove();
            LOG.info("Appium session closed");
        }
    }
}
