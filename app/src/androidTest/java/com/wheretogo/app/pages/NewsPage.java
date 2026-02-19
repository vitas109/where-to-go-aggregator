package com.wheretogo.app.pages;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;

import com.wheretogo.app.R;

public class NewsPage {
    public void verifyNewsTitleDisplayed() {
        onView(withId(R.id.tvTitle)).check(matches(isDisplayed()));
    }

    public void verifyNewsListDisplayed() {
        onView(withId(R.id.rvNews)).check(matches(isDisplayed()));
    }

    public void navigateToSearch() {
        onView(withId(R.id.searchFragment)).check(matches(isDisplayed()));
    }

    public void navigateToCatalog() {
        onView(withId(R.id.catalogFragment)).check(matches(isDisplayed()));
    }

    public void navigateToLucky() {
        onView(withId(R.id.luckyFragment)).check(matches(isDisplayed()));
    }

    public void navigateToAbout() {
        onView(withId(R.id.aboutFragment)).check(matches(isDisplayed()));
    }
}
