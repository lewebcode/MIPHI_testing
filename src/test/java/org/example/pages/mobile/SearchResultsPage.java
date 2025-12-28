package org.example.pages.mobile;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import java.time.Duration;
import java.util.List;

public class SearchResultsPage extends BaseMobilePage {

    @AndroidFindBy(id = "org.wikipedia:id/page_list_item_title")
    private List<WebElement> searchResultTitles;

    @AndroidFindBy(id = "org.wikipedia:id/page_list_item_description")
    private List<WebElement> searchResultDescriptions;

    @AndroidFindBy(id = "org.wikipedia:id/search_results_list")
    private WebElement searchResultsList;

    public SearchResultsPage(AndroidDriver driver) {
        super(driver);
        PageFactory.initElements(new AppiumFieldDecorator(driver, Duration.ofSeconds(10)), this);
    }

    public void clickFirstSearchResult() {
        if (!searchResultTitles.isEmpty()) {
            click(searchResultTitles.get(0));
        }
    }

    public String getFirstSearchResultTitle() {
        if (!searchResultTitles.isEmpty()) {
            return getText(searchResultTitles.get(0));
        }
        return "";
    }

    public boolean hasSearchResults() {
        return !searchResultTitles.isEmpty();
    }

    public int getSearchResultsCount() {
        return searchResultTitles.size();
    }

    public boolean isSearchResultsListDisplayed() {
        try {
            return searchResultsList.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}

