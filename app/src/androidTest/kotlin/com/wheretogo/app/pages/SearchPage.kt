package com.wheretogo.app.pages

import androidx.test.espresso.Espresso
import androidx.test.espresso.action.ViewActions
import androidx.test.espresso.assertion.ViewAssertions
import androidx.test.espresso.matcher.ViewMatchers
import com.wheretogo.app.R

class SearchPage {
    fun verifySearchInputDisplayed() {
        Espresso.onView(ViewMatchers.withId(R.id.etSearch))
            .check(ViewAssertions.matches(ViewMatchers.isDisplayed()))
    }

    fun verifyCitySpinnerDisplayed() {
        Espresso.onView(ViewMatchers.withId(R.id.spinnerCity))
            .check(ViewAssertions.matches(ViewMatchers.isDisplayed()))
    }

    fun verifyCategorySpinnerDisplayed() {
        Espresso.onView(ViewMatchers.withId(R.id.spinnerCategory))
            .check(ViewAssertions.matches(ViewMatchers.isDisplayed()))
    }

    fun verify24HoursCheckboxDisplayed() {
        Espresso.onView(ViewMatchers.withId(R.id.cb24Hours))
            .check(ViewAssertions.matches(ViewMatchers.isDisplayed()))
    }

    fun verifySortByRatingCheckboxDisplayed() {
        Espresso.onView(ViewMatchers.withId(R.id.cbSortByRating))
            .check(ViewAssertions.matches(ViewMatchers.isDisplayed()))
    }

    fun verifySearchButtonDisplayed() {
        Espresso.onView(ViewMatchers.withId(R.id.btnSearch))
            .check(ViewAssertions.matches(ViewMatchers.isDisplayed()))
    }

    fun clickSearchButton() {
        Espresso.onView(ViewMatchers.withId(R.id.btnSearch))
            .perform(ViewActions.click())
    }

    fun verifyResultsListDisplayed() {
        Espresso.onView(ViewMatchers.withId(R.id.rvResults))
            .check(ViewAssertions.matches(ViewMatchers.isDisplayed()))
    }
}
