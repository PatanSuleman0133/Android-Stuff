package com.example.poc8_security_testcases

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.*
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.intent.Intents.intended
import androidx.test.espresso.intent.matcher.IntentMatchers.hasComponent
import androidx.test.espresso.intent.rule.IntentsTestRule
import androidx.test.espresso.matcher.ViewMatchers.*
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.hamcrest.CoreMatchers.not
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith


@RunWith(AndroidJUnit4::class)
class MainActivityTest {

    @get:Rule
    val activityRule= ActivityScenarioRule(MainActivity::class.java)

    @get:Rule
    val intentsTestRule = IntentsTestRule(MainActivity::class.java)

    private lateinit var activity: MainActivity

    @Before
    fun setUp() {
        activityRule.scenario.onActivity {
            activity = it // ✅ Ensure activity is initialized
        }
    }

    @Test
    fun checkAllTextViewsAreRenderCorrectly(){
        onView(withId(R.id.loginTitle))
            .check(matches(isDisplayed()))
            .check(matches(withText(R.string.Login)))
    }

    @Test
    fun successfulLoginNavigatesToHomeActivity() {
        onView(withId(R.id.dt_email)).perform(typeText("test@example.com"))
        onView(withId(R.id.dt_password)).perform(typeText("validPass123"))
        onView(withId(R.id.dt_password)).perform(closeSoftKeyboard())


        onView(withId(R.id.loginButton)).perform(click())

        intended(hasComponent(HomeActivity::class.java.name))
    }
    @Test
    fun emptyCredentialsDoNotNavigate() {
        onView(withId(R.id.loginButton)).perform(click())

        intended(not(hasComponent(HomeActivity::class.java.name)))
    }
    @Test
    fun failureLoginNavigatesToHomeActivityWithPassword() {
        onView(withId(R.id.dt_email)).perform(typeText("test@example.com"))
        onView(withId(R.id.dt_password)).perform(typeText("123"))
        onView(withId(R.id.dt_password)).perform(closeSoftKeyboard())

        onView(withId(R.id.loginButton)).perform(click())

        intended(not(hasComponent(HomeActivity::class.java.name)))
    }

}
