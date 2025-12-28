package org.example.pages.web;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ArticlePage extends BasePage {

    @FindBy(css = "h1.firstHeading")
    private WebElement articleTitle;

    @FindBy(css = "#mw-content-text .mw-parser-output p")
    private WebElement firstParagraph;

    @FindBy(css = "#p-lang")
    private WebElement languageMenu;

    @FindBy(css = "#searchInput")
    private WebElement searchInput;

    @FindBy(css = "a[href*='/wiki/']")
    private WebElement firstInternalLink;

    public ArticlePage(WebDriver driver) {
        super(driver);
    }

    public String getArticleTitle() {
        waitForElementToBeVisible(articleTitle);
        return getText(articleTitle);
    }

    public boolean isArticleTitleDisplayed() {
        return articleTitle.isDisplayed();
    }

    public String getFirstParagraphText() {
        waitForElementToBeVisible(firstParagraph);
        return getText(firstParagraph);
    }

    public boolean isFirstParagraphDisplayed() {
        return firstParagraph.isDisplayed();
    }

    public void clickFirstInternalLink() {
        click(firstInternalLink);
    }

    public void searchFor(String query) {
        sendKeys(searchInput, query);
        searchInput.submit();
    }
}

