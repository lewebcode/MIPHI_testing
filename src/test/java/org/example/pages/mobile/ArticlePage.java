package org.example.pages.mobile;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import java.time.Duration;

public class ArticlePage extends BaseMobilePage {

    @AndroidFindBy(id = "org.wikipedia:id/view_page_title_text")
    private WebElement articleTitle;

    @AndroidFindBy(id = "org.wikipedia:id/view_page_subtitle_text")
    private WebElement articleSubtitle;

    @AndroidFindBy(id = "org.wikipedia:id/page_contents_container")
    private WebElement pageContentContainer;

    @AndroidFindBy(id = "org.wikipedia:id/view_page_header_image")
    private WebElement headerImage;

    public ArticlePage(AndroidDriver driver) {
        super(driver);
        PageFactory.initElements(new AppiumFieldDecorator(driver, Duration.ofSeconds(10)), this);
    }

    public String getArticleTitle() {
        waitForElementToBeVisible(articleTitle);
        return getText(articleTitle);
    }

    public boolean isArticleTitleDisplayed() {
        try {
            return articleTitle.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isPageContentDisplayed() {
        try {
            return pageContentContainer.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void scrollDown() {
        // Прокрутка вниз
        driver.executeScript("mobile: scrollGesture", 
            "{\"left\": 500, \"top\": 1000, \"width\": 500, \"height\": 500, \"direction\": \"down\", \"percent\": 0.5}");
    }

    public void scrollToHeaderImage() {
        if (headerImage != null) {
            try {
                scrollToElement(headerImage);
            } catch (Exception e) {
                // Игнорируем, если элемент не найден
            }
        }
    }
}

