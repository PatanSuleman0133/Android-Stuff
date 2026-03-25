package com.example.task1

import android.widget.TextView
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.*
import androidx.test.ext.junit.rules.ActivityScenarioRule
import junit.framework.TestCase.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class MainActivityTest {

    @get:Rule
    val activityRule = ActivityScenarioRule(MainActivity::class.java) // ✅ Use this


    @Test
    fun testTextViewsExistAndHaveCorrectText() {
        // ✅ Check if the first TextView (Heading) exists and has correct text
        onView(withId(R.id.text1))
            .check(matches(isDisplayed()))
            .check(matches(withText(R.string.heading)))

        // ✅ Check if the second TextView exists and has correct text
        onView(withId(R.id.text2))
            .check(matches(isDisplayed()))
            .check(matches(withText(R.string.screen_1)))
    }

    @Test
    fun testButtonExistsAndHasCorrectText() {
        // ✅ Check if the button exists and has correct text
        onView(withId(R.id.start_btn))
            .check(matches(isDisplayed()))
            .check(matches(withText(R.string.start_btn)))
    }

    @Test
    fun testTextViewDisplayed() {
        // ✅ Access the activity instance using `scenario.onActivity`
        activityRule.scenario.onActivity { activity ->
            val textView = activity.findViewById<TextView>(R.id.text1)
            assertEquals("Demo Application", textView.text.toString())
        }

        // ✅ Verify UI elements using Espresso
        onView(withId(R.id.text1)).check(matches(isDisplayed()))
    }

}
