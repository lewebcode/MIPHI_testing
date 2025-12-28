package org.example.pages.web;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {
    private static final String BASE_URL = "https://www.wikipedia.org";

    @FindBy(id = "searchInput")
    private WebElement searchInput;

    @FindBy(css = "button[type='submit']")
    private WebElement searchButton;

    @FindBy(css = "a[href*='/wiki/']")
    private WebElement firstLink;

    @FindBy(css = ".central-featured-lang")
    private WebElement languageSection;

    @FindBy(css = "a[href*='/wiki/Main_Page']")
    private WebElement mainPageLink;

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get(BASE_URL);
    }

    public void searchFor(String query) {
        sendKeys(searchInput, query);
        click(searchButton);
    }

    public boolean isSearchInputDisplayed() {
        return searchInput.isDisplayed();
    }

    public boolean isLanguageSectionDisplayed() {
        return languageSection.isDisplayed();
    }

    public void clickMainPageLink() {
        click(mainPageLink);
    }
}

