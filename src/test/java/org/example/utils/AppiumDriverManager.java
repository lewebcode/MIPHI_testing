package org.example.utils;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class AppiumDriverManager {
    private static AndroidDriver driver;
    private static final String APPIUM_SERVER_URL = "http://127.0.0.1:4723";
    private static final String WIKIPEDIA_PACKAGE = "org.wikipedia";
    private static final String WIKIPEDIA_ACTIVITY = ".main.MainActivity";

    public static AndroidDriver getDriver() throws MalformedURLException {
        if (driver == null) {
            UiAutomator2Options options = new UiAutomator2Options();
            options.setPlatformName("Android");
            options.setDeviceName("emulator-5554"); // Измените на имя вашего устройства/эмулятора
            options.setAppPackage(WIKIPEDIA_PACKAGE);
            options.setAppActivity(WIKIPEDIA_ACTIVITY);
            options.setAutomationName("UiAutomator2");
            options.setNoReset(true);
            options.setFullReset(false);
            
            // Альтернативный вариант: использовать путь к APK
            // String apkPath = System.getProperty("user.dir") + "/src/test/resources/wikipedia.apk";
            // options.setApp(apkPath);

            driver = new AndroidDriver(new URL(APPIUM_SERVER_URL), options);
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        }
        return driver;
    }

    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}

