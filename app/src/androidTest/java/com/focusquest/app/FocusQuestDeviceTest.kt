package com.focusquest.app

import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertTextContains
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.compose.ui.test.performSemanticsAction
import androidx.compose.ui.semantics.SemanticsActions
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class FocusQuestDeviceTest {
    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Before
    fun resetState() {
        composeRule.activity
            .getSharedPreferences("focus_quest", 0)
            .edit()
            .clear()
            .commit()
        composeRule.activityRule.scenario.recreate()
        composeRule.waitForIdle()
    }

    @Test
    fun addTaskShowsInTaskList() {
        addTask("QA task")

        composeRule.onAllNodesWithText("QA task").assertCountEquals(1)
    }

    @Test
    fun completeTaskRemovesItFromActiveList() {
        addTask("Complete me")

        composeRule.onNodeWithTag("complete-task-button").performSemanticsAction(SemanticsActions.OnClick)

        composeRule.onAllNodesWithText("Complete me").assertCountEquals(0)
        composeRule.onAllNodesWithText("No active tasks yet. Add one small thing to begin.").assertCountEquals(1)
    }

    @Test
    fun deleteTaskRemovesItFromActiveList() {
        addTask("Delete me")

        composeRule.onNodeWithTag("delete-task-button").performSemanticsAction(SemanticsActions.OnClick)

        composeRule.onAllNodesWithText("Delete me").assertCountEquals(0)
        composeRule.onAllNodesWithText("No active tasks yet. Add one small thing to begin.").assertCountEquals(1)
    }

    @Test
    fun timerStartAndResetControlsWork() {
        composeRule.onNodeWithTag("timer-value").assertTextContains("25:00")

        composeRule.onNodeWithTag("timer-toggle").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithText("Pause").assertIsDisplayed()

        composeRule.onNodeWithTag("timer-reset").performSemanticsAction(SemanticsActions.OnClick)
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("timer-value").assertTextContains("25:00")
        composeRule.onNodeWithText("Start").assertIsDisplayed()
    }

    @Test
    fun debugCompleteSessionUpdatesProgress() {
        composeRule.activity.runOnUiThread {
            composeRule.activity
                .getSharedPreferences("focus_quest", 0)
                .edit()
                .putString("sessions", "[1778887649487]")
                .commit()
        }
        composeRule.activityRule.scenario.recreate()
        composeRule.waitForIdle()

        composeRule.onAllNodesWithText("20").assertCountEquals(2)
        composeRule.onNodeWithText("1 days").assertIsDisplayed()
    }

    @Test
    fun persistedTaskSurvivesActivityRecreate() {
        addTask("Persist me")

        composeRule.activityRule.scenario.recreate()
        composeRule.waitForIdle()

        composeRule.onAllNodesWithText("Persist me").assertCountEquals(1)
    }

    @Test
    fun persistedSessionSurvivesActivityRecreate() {
        composeRule.activity.runOnUiThread {
            composeRule.activity
                .getSharedPreferences("focus_quest", 0)
                .edit()
                .putString("sessions", "[1778887649487]")
                .commit()
        }

        composeRule.activityRule.scenario.recreate()
        composeRule.waitForIdle()

        composeRule.onAllNodesWithText("20").assertCountEquals(2)
        composeRule.onNodeWithText("1 days").assertIsDisplayed()
    }

    private fun addTask(title: String) {
        composeRule.onNodeWithTag("task-input").performTextInput(title)
        composeRule.onNodeWithTag("add-task-button").performClick()
        composeRule.waitForIdle()
    }
}
