package com.wheretogo.app.pages

import androidx.test.espresso.Espresso
import androidx.test.espresso.assertion.ViewAssertions
import androidx.test.espresso.matcher.ViewMatchers
import com.wheretogo.app.R

class AboutPage {
    fun verifyAppNameDisplayed() {
        Espresso.onView(ViewMatchers.withText("Куда сходить"))
            .check(ViewAssertions.matches(ViewMatchers.isDisplayed()))
    }

    fun verifyVersionDisplayed() {
        Espresso.onView(ViewMatchers.withText(R.string.about_version))
            .check(ViewAssertions.matches(ViewMatchers.isDisplayed()))
    }

    fun verifyAuthorDisplayed() {
        Espresso.onView(ViewMatchers.withText(R.string.about_author))
            .check(ViewAssertions.matches(ViewMatchers.isDisplayed()))
    }

    fun verifyGithubDisplayed() {
        Espresso.onView(ViewMatchers.withId(R.id.tvGithub))
            .check(ViewAssertions.matches(ViewMatchers.isDisplayed()))
    }
}
