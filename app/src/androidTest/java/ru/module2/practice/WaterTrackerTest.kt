package ru.module2.practice

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class WaterTrackerTest {
    @get:Rule val composeRule = createComposeRule()

    private fun start() = composeRule.setContent { PracticeTheme { WaterTracker() } }
    private fun addWater(times: Int = 1) = repeat(times) {
        composeRule.onNodeWithText("+250 мл").performClick()
    }
    private fun finishDay() = composeRule.onNodeWithText("Завершить день").performClick()
    private fun assertStreak(days: Int) = composeRule
        .onNodeWithText("Дней подряд с 1500 мл и больше: $days").assertIsDisplayed()

    @Test fun addButtonAdds250Ml() {
        start()
        composeRule.onNodeWithText("+250 мл").assertIsDisplayed().assertHasClickAction()
        composeRule.onNodeWithText("100 мл").assertIsDisplayed()
        addWater()
        composeRule.onNodeWithText("350 мл").assertIsDisplayed()
        addWater()
        composeRule.onNodeWithText("600 мл").assertIsDisplayed()
    }

    @Test fun finishDayResetsWater() {
        start()
        composeRule.onNodeWithText("Завершить день").assertIsDisplayed().assertHasClickAction()
        addWater()
        finishDay()
        composeRule.onNodeWithText("0 мл").assertIsDisplayed()
        assertStreak(0)
    }

    @Test fun streakIncreasesAndResets() {
        start()
        assertStreak(0)
        addWater(6) // 1600 мл
        finishDay()
        composeRule.onNodeWithText("0 мл").assertIsDisplayed()
        assertStreak(1)
        addWater(6) // ровно 1500 мл
        finishDay()
        assertStreak(2)
        addWater(5) // 1250 мл
        finishDay()
        composeRule.onNodeWithText("0 мл").assertIsDisplayed()
        assertStreak(0)
    }
}
