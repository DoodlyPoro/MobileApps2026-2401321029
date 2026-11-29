package com.example.booktracker

import android.view.View
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class MainActivityUiTest {

    @get:Rule
    val activityRule = ActivityScenarioRule(MainActivity::class.java)

    @Test
    fun mainActivity_launches_and_containersAreVisible() {
        activityRule.scenario.onActivity { activity ->
            val themeButton = activity.findViewById<View>(R.id.btnToggleTheme)
            val insertContainer = activity.findViewById<View>(R.id.insertBookContainer)
            val listContainer = activity.findViewById<View>(R.id.bookListContainer)

            assertNotNull(themeButton)
            assertNotNull(insertContainer)
            assertNotNull(listContainer)

            assertEquals(View.VISIBLE, themeButton.visibility)
            assertEquals(View.VISIBLE, insertContainer.visibility)
            assertEquals(View.VISIBLE, listContainer.visibility)
        }
    }
}