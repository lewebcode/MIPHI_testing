package org.example.pages.web;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class SearchResultsPage extends BasePage {

    @FindBy(css = "h1.firstHeading")
    private WebElement pageTitle;

    @FindBy(css = "#searchInput")
    private WebElement searchInput;

    @FindBy(css = "button[type='submit']")
    private WebElement searchButton;

    @FindBy(css = ".mw-search-results li")
    private List<WebElement> searchResults;

    @FindBy(css = ".mw-parser-output p")
    private WebElement firstParagraph;

    @FindBy(css = "#p-lang")
    private WebElement languageMenu;

    public SearchResultsPage(WebDriver driver) {
        super(driver);
    }

    public String getPageTitle() {
        waitForElementToBeVisible(pageTitle);
        return getText(pageTitle);
    }

    public boolean isPageTitleDisplayed() {
        return pageTitle.isDisplayed();
    }

    public void searchFor(String query) {
        sendKeys(searchInput, query);
        click(searchButton);
    }

    public int getSearchResultsCount() {
        return searchResults.size();
    }

    public boolean hasSearchResults() {
        return !searchResults.isEmpty();
    }

    public String getFirstParagraphText() {
        waitForElementToBeVisible(firstParagraph);
        return getText(firstParagraph);
    }

    public boolean isLanguageMenuDisplayed() {
        return languageMenu.isDisplayed();
    }
}

