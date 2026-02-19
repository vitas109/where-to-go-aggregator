package com.wheretogo.app.pages

import androidx.test.espresso.Espresso
import androidx.test.espresso.assertion.ViewAssertions
import androidx.test.espresso.matcher.ViewMatchers
import com.wheretogo.app.R

class NewsPage {
    fun verifyNewsTitleDisplayed() {
        Espresso.onView(ViewMatchers.withId(R.id.tvTitle))
            .check(ViewAssertions.matches(ViewMatchers.isDisplayed()))
    }

    fun verifyNewsListDisplayed() {
        Espresso.onView(ViewMatchers.withId(R.id.rvNews))
            .check(ViewAssertions.matches(ViewMatchers.isDisplayed()))
    }

    fun navigateToSearch() {
        Espresso.onView(ViewMatchers.withId(R.id.searchFragment))
            .perform(ViewAssertions.matches(ViewMatchers.isDisplayed()))
    }

    fun navigateToCatalog() {
        Espresso.onView(ViewMatchers.withId(R.id.catalogFragment))
            .perform(ViewAssertions.matches(ViewMatchers.isDisplayed()))
    }

    fun navigateToLucky() {
        Espresso.onView(ViewMatchers.withId(R.id.luckyFragment))
            .perform(ViewAssertions.matches(ViewMatchers.isDisplayed()))
    }

    fun navigateToAbout() {
        Espresso.onView(ViewMatchers.withId(R.id.aboutFragment))
            .perform(ViewAssertions.matches(ViewMatchers.isDisplayed()))
    }
}
