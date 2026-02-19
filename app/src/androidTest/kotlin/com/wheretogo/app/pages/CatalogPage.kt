package com.wheretogo.app.pages

import androidx.test.espresso.Espresso
import androidx.test.espresso.assertion.ViewAssertions
import androidx.test.espresso.matcher.ViewMatchers
import com.wheretogo.app.R

class CatalogPage {
    fun verifyCatalogTitleDisplayed() {
        Espresso.onView(ViewMatchers.withId(R.id.tvTitle))
            .check(ViewAssertions.matches(ViewMatchers.isDisplayed()))
    }

    fun verifyCategoriesListDisplayed() {
        Espresso.onView(ViewMatchers.withId(R.id.rvCategories))
            .check(ViewAssertions.matches(ViewMatchers.isDisplayed()))
    }
}
