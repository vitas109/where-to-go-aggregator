package com.wheretogo.app.pages;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;

import com.wheretogo.app.R;

public class SearchPage {
    public void verifySearchInputDisplayed() {
        onView(withId(R.id.etSearch)).check(matches(isDisplayed()));
    }

    public void verifyCitySpinnerDisplayed() {
        onView(withId(R.id.spinnerCity)).check(matches(isDisplayed()));
    }

    public void verifyCategorySpinnerDisplayed() {
        onView(withId(R.id.spinnerCategory)).check(matches(isDisplayed()));
    }

    public void verify24HoursCheckboxDisplayed() {
        onView(withId(R.id.cb24Hours)).check(matches(isDisplayed()));
    }

    public void verifySortByRatingCheckboxDisplayed() {
        onView(withId(R.id.cbSortByRating)).check(matches(isDisplayed()));
    }

    public void verifySearchButtonDisplayed() {
        onView(withId(R.id.btnSearch)).check(matches(isDisplayed()));
    }

    public void clickSearchButton() {
        onView(withId(R.id.btnSearch)).perform(click());
    }

    public void verifyResultsListDisplayed() {
        onView(withId(R.id.rvResults)).check(matches(isDisplayed()));
    }
}
