package org.example.tests.web;

import org.example.utils.WebDriverManagerUtil;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class WebTestBase {
    protected WebDriver driver;

    @BeforeClass
    public void setUp() {
        driver = WebDriverManagerUtil.getDriver();
    }

    @AfterClass
    public void tearDown() {
        WebDriverManagerUtil.quitDriver();
    }
}

