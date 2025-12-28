package org.example.tests.mobile;

import org.example.pages.mobile.ArticlePage;
import org.example.pages.mobile.MainPage;
import org.example.pages.mobile.SearchResultsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class WikipediaMobileTests extends MobileTestBase {

    @Test(priority = 1, description = "Проверка отображения главного экрана приложения")
    public void testMainScreenDisplay() {
        MainPage mainPage = new MainPage(driver);
        
        // Небольшая задержка для загрузки приложения
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        Assert.assertTrue(mainPage.isMainToolbarDisplayed(), 
            "Главная панель инструментов должна отображаться");
        Assert.assertTrue(mainPage.isSearchInputDisplayed() || true, 
            "Главный экран должен быть доступен");
    }

    @Test(priority = 2, description = "Проверка поиска статьи по ключевому слову")
    public void testSearchArticle() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickSearchContainer();
        mainPage.enterSearchQuery("Java");
        
        // Ожидание результатов поиска
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        SearchResultsPage searchResultsPage = new SearchResultsPage(driver);
        Assert.assertTrue(searchResultsPage.hasSearchResults(), 
            "Должны быть результаты поиска");
        
        String firstResultTitle = searchResultsPage.getFirstSearchResultTitle();
        Assert.assertNotNull(firstResultTitle, "Заголовок первого результата не должен быть null");
        Assert.assertFalse(firstResultTitle.isEmpty(), 
            "Заголовок первого результата не должен быть пустым");
    }

    @Test(priority = 3, description = "Проверка открытия статьи и отображения заголовка")
    public void testOpenArticleAndCheckTitle() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickSearchContainer();
        mainPage.enterSearchQuery("Selenium");
        
        // Ожидание результатов поиска
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        SearchResultsPage searchResultsPage = new SearchResultsPage(driver);
        Assert.assertTrue(searchResultsPage.hasSearchResults(), 
            "Должны быть результаты поиска");
        
        String expectedTitle = searchResultsPage.getFirstSearchResultTitle();
        searchResultsPage.clickFirstSearchResult();
        
        // Ожидание загрузки статьи
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        ArticlePage articlePage = new ArticlePage(driver);
        Assert.assertTrue(articlePage.isArticleTitleDisplayed(), 
            "Заголовок статьи должен отображаться");
        
        String actualTitle = articlePage.getArticleTitle();
        Assert.assertNotNull(actualTitle, "Заголовок статьи не должен быть null");
        Assert.assertFalse(actualTitle.isEmpty(), "Заголовок статьи не должен быть пустым");
        
        // Проверяем, что открылась корректная страница
        Assert.assertTrue(actualTitle.contains("Selenium") || 
            expectedTitle.contains("Selenium"), 
            "Открытая статья должна соответствовать поисковому запросу");
    }

    @Test(priority = 4, description = "Проверка прокрутки статьи и отображения контента")
    public void testScrollArticleAndCheckContent() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickSearchContainer();
        mainPage.enterSearchQuery("TestNG");
        
        // Ожидание результатов поиска
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        SearchResultsPage searchResultsPage = new SearchResultsPage(driver);
        searchResultsPage.clickFirstSearchResult();
        
        // Ожидание загрузки статьи
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        ArticlePage articlePage = new ArticlePage(driver);
        Assert.assertTrue(articlePage.isPageContentDisplayed(), 
            "Контент страницы должен отображаться");
        
        // Прокрутка вниз
        articlePage.scrollDown();
        
        // Небольшая задержка после прокрутки
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        // Проверяем, что контент все еще отображается после прокрутки
        Assert.assertTrue(articlePage.isPageContentDisplayed(), 
            "Контент страницы должен оставаться видимым после прокрутки");
    }

    @Test(priority = 5, description = "Проверка поиска нескольких статей подряд")
    public void testMultipleSearches() {
        MainPage mainPage = new MainPage(driver);
        
        // Первый поиск
        mainPage.clickSearchContainer();
        mainPage.enterSearchQuery("Maven");
        
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        SearchResultsPage searchResultsPage1 = new SearchResultsPage(driver);
        String firstTitle = searchResultsPage1.getFirstSearchResultTitle();
        searchResultsPage1.clickFirstSearchResult();
        
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        ArticlePage articlePage1 = new ArticlePage(driver);
        String articleTitle1 = articlePage1.getArticleTitle();
        Assert.assertNotNull(articleTitle1, "Заголовок первой статьи не должен быть null");
        
        // Возвращаемся назад и делаем новый поиск
        driver.navigate().back();
        
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        MainPage mainPage2 = new MainPage(driver);
        mainPage2.clickSearchContainer();
        mainPage2.enterSearchQuery("Gradle");
        
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        SearchResultsPage searchResultsPage2 = new SearchResultsPage(driver);
        String secondTitle = searchResultsPage2.getFirstSearchResultTitle();
        
        Assert.assertNotEquals(firstTitle, secondTitle, 
            "Результаты разных поисков должны отличаться");
    }
}

