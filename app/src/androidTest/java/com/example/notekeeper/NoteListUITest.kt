package com.example.notekeeper
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.*
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.*
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@HiltAndroidTest
@RunWith(AndroidJUnit4::class)
class NoteListUITest {
    @get:Rule(order = 0) val hiltRule = HiltAndroidRule(this)
    @get:Rule(order = 1) val activityRule = ActivityScenarioRule(MainActivity::class.java)
    @Before fun setUp() { hiltRule.inject() }

    @Test fun appLaunches_fabVisible() { onView(withId(R.id.fabAdd)).check(matches(isDisplayed())) }
    @Test fun clickFab_opensAddEdit() { onView(withId(R.id.fabAdd)).perform(click()); onView(withId(R.id.etTitle)).check(matches(isDisplayed())) }
    @Test fun addNote_appearsInList() {
        onView(withId(R.id.fabAdd)).perform(click())
        onView(withId(R.id.etTitle)).perform(typeText("Test Note"), closeSoftKeyboard())
        onView(withId(R.id.etContent)).perform(typeText("Test content"), closeSoftKeyboard())
        onView(withId(R.id.btnSave)).perform(click())
        onView(withText("Test Note")).check(matches(isDisplayed()))
    }
}
