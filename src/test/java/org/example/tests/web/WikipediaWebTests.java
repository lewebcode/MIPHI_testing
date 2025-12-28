package org.example.tests.web;

import org.example.pages.web.ArticlePage;
import org.example.pages.web.HomePage;
import org.example.pages.web.SearchResultsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class WikipediaWebTests extends WebTestBase {

    @Test(priority = 1, description = "Проверка открытия главной страницы Wikipedia")
    public void testHomePageOpens() {
        HomePage homePage = new HomePage(driver);
        homePage.open();
        
        Assert.assertTrue(homePage.isSearchInputDisplayed(), 
            "Поле поиска должно отображаться на главной странице");
        Assert.assertTrue(homePage.isLanguageSectionDisplayed(), 
            "Секция языков должна отображаться на главной странице");
    }

    @Test(priority = 2, description = "Проверка поиска статьи по ключевому слову")
    public void testSearchArticle() {
        HomePage homePage = new HomePage(driver);
        homePage.open();
        homePage.searchFor("Java");
        
        SearchResultsPage searchResultsPage = new SearchResultsPage(driver);
        Assert.assertTrue(searchResultsPage.isPageTitleDisplayed(), 
            "Заголовок страницы должен отображаться после поиска");
        
        String title = searchResultsPage.getPageTitle();
        Assert.assertNotNull(title, "Заголовок страницы не должен быть null");
        Assert.assertFalse(title.isEmpty(), "Заголовок страницы не должен быть пустым");
    }

    @Test(priority = 3, description = "Проверка открытия статьи и отображения контента")
    public void testArticleContentDisplay() {
        HomePage homePage = new HomePage(driver);
        homePage.open();
        homePage.searchFor("Selenium");
        
        ArticlePage articlePage = new ArticlePage(driver);
        Assert.assertTrue(articlePage.isArticleTitleDisplayed(), 
            "Заголовок статьи должен отображаться");
        Assert.assertTrue(articlePage.isFirstParagraphDisplayed(), 
            "Первый абзац статьи должен отображаться");
        
        String paragraphText = articlePage.getFirstParagraphText();
        Assert.assertNotNull(paragraphText, "Текст абзаца не должен быть null");
        Assert.assertFalse(paragraphText.isEmpty(), "Текст абзаца не должен быть пустым");
    }

    @Test(priority = 4, description = "Проверка навигации по внутренним ссылкам")
    public void testInternalLinkNavigation() {
        HomePage homePage = new HomePage(driver);
        homePage.open();
        homePage.searchFor("TestNG");
        
        ArticlePage articlePage = new ArticlePage(driver);
        String initialTitle = articlePage.getArticleTitle();
        
        articlePage.clickFirstInternalLink();
        
        // Проверяем, что произошел переход на другую страницу
        ArticlePage newArticlePage = new ArticlePage(driver);
        String newTitle = newArticlePage.getArticleTitle();
        
        Assert.assertNotEquals(initialTitle, newTitle, 
            "После клика по внутренней ссылке должна открыться другая статья");
    }

    @Test(priority = 5, description = "Проверка поиска с разных страниц")
    public void testSearchFromArticlePage() {
        HomePage homePage = new HomePage(driver);
        homePage.open();
        homePage.searchFor("Maven");
        
        ArticlePage articlePage = new ArticlePage(driver);
        String initialTitle = articlePage.getArticleTitle();
        
        articlePage.searchFor("Gradle");
        
        ArticlePage newArticlePage = new ArticlePage(driver);
        String newTitle = newArticlePage.getArticleTitle();
        
        Assert.assertNotEquals(initialTitle, newTitle, 
            "После нового поиска должна открыться другая статья");
        Assert.assertTrue(newTitle.toLowerCase().contains("gradle") || 
            newTitle.toLowerCase().contains("gradle"), 
            "Новая статья должна быть связана с поисковым запросом");
    }

    @Test(priority = 6, description = "Проверка корректности заголовка страницы")
    public void testPageTitleCorrectness() {
        HomePage homePage = new HomePage(driver);
        homePage.open();
        homePage.searchFor("Appium");
        
        ArticlePage articlePage = new ArticlePage(driver);
        String articleTitle = articlePage.getArticleTitle();
        String pageTitle = driver.getTitle();
        
        Assert.assertNotNull(articleTitle, "Заголовок статьи не должен быть null");
        Assert.assertNotNull(pageTitle, "Заголовок страницы браузера не должен быть null");
        Assert.assertTrue(pageTitle.contains(articleTitle) || 
            articleTitle.contains("Appium"), 
            "Заголовок страницы должен соответствовать статье");
    }
}

