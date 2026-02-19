package com.wheretogo.app

import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.wheretogo.app.pages.AboutPage
import com.wheretogo.app.pages.CatalogPage
import com.wheretogo.app.pages.LuckyPage
import com.wheretogo.app.pages.NewsPage
import com.wheretogo.app.pages.SearchPage
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class MainActivityTestKotlin {

    @get:Rule
    val activityRule = ActivityScenarioRule(MainActivity::class.java)

    private lateinit var newsPage: NewsPage
    private lateinit var searchPage: SearchPage
    private lateinit var catalogPage: CatalogPage
    private lateinit var luckyPage: LuckyPage
    private lateinit var aboutPage: AboutPage

    @Before
    fun setup() {
        newsPage = NewsPage()
        searchPage = SearchPage()
        catalogPage = CatalogPage()
        luckyPage = LuckyPage()
        aboutPage = AboutPage()
    }

    @Test
    fun testNewsPageDisplayed() {
        newsPage.verifyNewsTitleDisplayed()
        newsPage.verifyNewsListDisplayed()
    }

    @Test
    fun testSearchPageElements() {
        newsPage.navigateToSearch()
        searchPage.verifySearchInputDisplayed()
        searchPage.verifyCitySpinnerDisplayed()
        searchPage.verifyCategorySpinnerDisplayed()
        searchPage.verify24HoursCheckboxDisplayed()
        searchPage.verifySortByRatingCheckboxDisplayed()
        searchPage.verifySearchButtonDisplayed()
    }

    @Test
    fun testSearchFunctionality() {
        newsPage.navigateToSearch()
        searchPage.clickSearchButton()
        searchPage.verifyResultsListDisplayed()
    }

    @Test
    fun testCatalogPageDisplayed() {
        newsPage.navigateToCatalog()
        catalogPage.verifyCatalogTitleDisplayed()
        catalogPage.verifyCategoriesListDisplayed()
    }

    @Test
    fun testLuckyPageDisplayed() {
        newsPage.navigateToLucky()
        luckyPage.verifyLuckyTitleDisplayed()
        luckyPage.verifyCitySpinnerDisplayed()
        luckyPage.verifyCategorySpinnerDisplayed()
        luckyPage.verifyLuckyButtonDisplayed()
    }

    @Test
    fun testLuckyFunctionality() {
        newsPage.navigateToLucky()
        luckyPage.clickLuckyButton()
    }

    @Test
    fun testAboutPageDisplayed() {
        newsPage.navigateToAbout()
        aboutPage.verifyAppNameDisplayed()
        aboutPage.verifyVersionDisplayed()
        aboutPage.verifyAuthorDisplayed()
        aboutPage.verifyGithubDisplayed()
    }
}
