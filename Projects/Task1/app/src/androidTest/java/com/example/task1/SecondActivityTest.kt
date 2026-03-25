package com.example.task1

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.*
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class SecondActivityTest {
    @get:Rule
    val activityRule = ActivityScenarioRule(SecondActivity::class.java)
    @Test
    fun textViewExistAndHaveCorrectText(){
        onView(withId(R.id.text1))
            .check(matches(isDisplayed()))
            .check(matches(withText(R.string.heading)))

        onView(withId(R.id.text2))
            .check(matches(isDisplayed()))
            .check(matches(withText(R.string.screen_2)))

    }
    @Test
    fun buttonsExistAndHaveCorrectText(){
        onView(withId(R.id.nxt_btn))
            .check(matches(isDisplayed()))
            .check(matches(withText(R.string.nxt_btn)))

        onView(withId(R.id.back_btn))
            .check(matches(isDisplayed()))
            .check(matches(withText(R.string.back_btn)))
    }
}