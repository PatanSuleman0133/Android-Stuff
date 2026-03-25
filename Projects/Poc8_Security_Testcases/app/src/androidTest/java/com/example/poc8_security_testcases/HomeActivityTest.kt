package com.example.poc8_security_testcases

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.hamcrest.CoreMatchers.anyOf
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class HomeActivityTest {
    @get:Rule
    val activityRule = ActivityScenarioRule(HomeActivity::class.java)
    @Test
    fun testHomeScreenDisplaysElements() {
        onView(withId(R.id.email))
            .check(matches(isDisplayed()))
            .check(matches(withText(R.string.email_id)))
        onView(withId(R.id.password))
            .check(matches(isDisplayed()))
            .check(matches(withText(R.string.password_id)))
        onView(withId(R.id.tv_header))
            .check(matches(isDisplayed()))
            .check(matches(withText(R.string.home)))
    }
    @Test
    fun toDisplayHeader(){
        onView(withId(R.id.header_toolbar))
            .check(matches(isDisplayed()))
    }

    @Test
    fun testEmailExist() {
        onView(withId(R.id.tv_email))
            .check(matches(anyOf(withText("No Email Found"), withText("test@example.com"))))
    }
    @Test
    fun testPasswordExist(){
        onView(withId(R.id.tv_password))
            .check(matches(anyOf(withText("No Password Found"), withText("password123"))))
    }
    @Test
    fun testLogoutButtonNavigatesToMainActivity() {
        onView(withId(R.id.btn_logout)).check(matches(isDisplayed()))
        onView(withId(R.id.btn_logout)).perform(click())
        onView(withId(R.id.main)).check(matches(isDisplayed()))
    }

}