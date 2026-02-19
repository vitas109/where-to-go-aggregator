package com.wheretogo.app.pages;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

import com.wheretogo.app.R;

public class AboutPage {
    public void verifyAppNameDisplayed() {
        onView(withText("Куда сходить")).check(matches(isDisplayed()));
    }

    public void verifyVersionDisplayed() {
        onView(withText(R.string.about_version)).check(matches(isDisplayed()));
    }

    public void verifyAuthorDisplayed() {
        onView(withText(R.string.about_author)).check(matches(isDisplayed()));
    }

    public void verifyGithubDisplayed() {
        onView(withId(R.id.tvGithub)).check(matches(isDisplayed()));
    }
}
