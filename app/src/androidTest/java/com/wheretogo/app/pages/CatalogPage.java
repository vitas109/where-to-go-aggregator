package com.wheretogo.app.pages;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;

import com.wheretogo.app.R;

public class CatalogPage {
    public void verifyCatalogTitleDisplayed() {
        onView(withId(R.id.tvTitle)).check(matches(isDisplayed()));
    }

    public void verifyCategoriesListDisplayed() {
        onView(withId(R.id.rvCategories)).check(matches(isDisplayed()));
    }
}
