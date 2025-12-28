package org.example.tests.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.example.utils.AppiumDriverManager;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import java.net.MalformedURLException;

public class MobileTestBase {
    protected AndroidDriver driver;

    @BeforeClass
    public void setUp() throws MalformedURLException {
        driver = AppiumDriverManager.getDriver();
    }

    @AfterClass
    public void tearDown() {
        AppiumDriverManager.quitDriver();
    }
}

