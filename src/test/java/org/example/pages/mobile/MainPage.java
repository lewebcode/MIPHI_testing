package org.example.pages.mobile;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import java.time.Duration;

public class MainPage extends BaseMobilePage {

    @AndroidFindBy(id = "org.wikipedia:id/search_container")
    private WebElement searchContainer;

    @AndroidFindBy(id = "org.wikipedia:id/search_src_text")
    private WebElement searchInput;

    @AndroidFindBy(id = "org.wikipedia:id/search_close_btn")
    private WebElement searchCloseButton;

    @AndroidFindBy(id = "org.wikipedia:id/main_toolbar")
    private WebElement mainToolbar;

    public MainPage(AndroidDriver driver) {
        super(driver);
        PageFactory.initElements(new AppiumFieldDecorator(driver, Duration.ofSeconds(10)), this);
    }

    public void clickSearchContainer() {
        click(searchContainer);
    }

    public void enterSearchQuery(String query) {
        waitForElementToBeVisible(searchInput);
        sendKeys(searchInput, query);
    }

    public boolean isSearchInputDisplayed() {
        try {
            return searchInput.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isMainToolbarDisplayed() {
        try {
            return mainToolbar.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}

