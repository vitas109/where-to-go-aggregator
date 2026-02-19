package com.wheretogo.app.pages;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;

import com.wheretogo.app.R;

public class LuckyPage {
    public void verifyLuckyTitleDisplayed() {
        onView(withId(R.id.tvTitle)).check(matches(isDisplayed()));
    }

    public void verifyCitySpinnerDisplayed() {
        onView(withId(R.id.spinnerCity)).check(matches(isDisplayed()));
    }

    public void verifyCategorySpinnerDisplayed() {
        onView(withId(R.id.spinnerCategory)).check(matches(isDisplayed()));
    }

    public void verifyLuckyButtonDisplayed() {
        onView(withId(R.id.btnLucky)).check(matches(isDisplayed()));
    }

    public void clickLuckyButton() {
        onView(withId(R.id.btnLucky)).perform(click());
    }

    public void verifyResultCardDisplayed() {
        onView(withId(R.id.cardResult)).check(matches(isDisplayed()));
    }
}
