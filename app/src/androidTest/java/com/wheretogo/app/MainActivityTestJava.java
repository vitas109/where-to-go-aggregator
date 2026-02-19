package com.wheretogo.app;

import static org.junit.Assert.assertNotNull;

import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.filters.LargeTest;

import com.wheretogo.app.pages.AboutPage;
import com.wheretogo.app.pages.CatalogPage;
import com.wheretogo.app.pages.LuckyPage;
import com.wheretogo.app.pages.NewsPage;
import com.wheretogo.app.pages.SearchPage;

import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

@RunWith(AndroidJUnit4.class)
@LargeTest
public class MainActivityTestJava {

    @Rule
    public ActivityScenarioRule<MainActivity> activityRule = 
        new ActivityScenarioRule<>(MainActivity.class);

    private NewsPage newsPage;
    private SearchPage searchPage;
    private CatalogPage catalogPage;
    private LuckyPage luckyPage;
    private AboutPage aboutPage;

    @Before
    public void setup() {
        newsPage = new NewsPage();
        searchPage = new SearchPage();
        catalogPage = new CatalogPage();
        luckyPage = new LuckyPage();
        aboutPage = new AboutPage();
    }

    @Test
    public void testNewsPageDisplayed() {
        newsPage.verifyNewsTitleDisplayed();
        newsPage.verifyNewsListDisplayed();
    }

    @Test
    public void testSearchPageElements() {
        newsPage.navigateToSearch();
        searchPage.verifySearchInputDisplayed();
        searchPage.verifyCitySpinnerDisplayed();
        searchPage.verifyCategorySpinnerDisplayed();
        searchPage.verify24HoursCheckboxDisplayed();
        searchPage.verifySortByRatingCheckboxDisplayed();
        searchPage.verifySearchButtonDisplayed();
    }

    @Test
    public void testSearchFunctionality() {
        newsPage.navigateToSearch();
        searchPage.clickSearchButton();
        searchPage.verifyResultsListDisplayed();
    }

    @Test
    public void testCatalogPageDisplayed() {
        newsPage.navigateToCatalog();
        catalogPage.verifyCatalogTitleDisplayed();
        catalogPage.verifyCategoriesListDisplayed();
    }

    @Test
    public void testLuckyPageDisplayed() {
        newsPage.navigateToLucky();
        luckyPage.verifyLuckyTitleDisplayed();
        luckyPage.verifyCitySpinnerDisplayed();
        luckyPage.verifyCategorySpinnerDisplayed();
        luckyPage.verifyLuckyButtonDisplayed();
    }

    @Test
    public void testLuckyFunctionality() {
        newsPage.navigateToLucky();
        luckyPage.clickLuckyButton();
    }

    @Test
    public void testAboutPageDisplayed() {
        newsPage.navigateToAbout();
        aboutPage.verifyAppNameDisplayed();
        aboutPage.verifyVersionDisplayed();
        aboutPage.verifyAuthorDisplayed();
        aboutPage.verifyGithubDisplayed();
    }
}
