package com.wheretogo.app.pages

import androidx.test.espresso.Espresso
import androidx.test.espresso.action.ViewActions
import androidx.test.espresso.assertion.ViewAssertions
import androidx.test.espresso.matcher.ViewMatchers
import com.wheretogo.app.R

class LuckyPage {
    fun verifyLuckyTitleDisplayed() {
        Espresso.onView(ViewMatchers.withId(R.id.tvTitle))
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

    fun verifyLuckyButtonDisplayed() {
        Espresso.onView(ViewMatchers.withId(R.id.btnLucky))
            .check(ViewAssertions.matches(ViewMatchers.isDisplayed()))
    }

    fun clickLuckyButton() {
        Espresso.onView(ViewMatchers.withId(R.id.btnLucky))
            .perform(ViewActions.click())
    }

    fun verifyResultCardDisplayed() {
        Espresso.onView(ViewMatchers.withId(R.id.cardResult))
            .check(ViewAssertions.matches(ViewMatchers.isDisplayed()))
    }
}
