package com.remindly.tests;

import com.remindly.core.TestBase;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ReminderTests extends TestBase {

    @BeforeMethod(onlyForGroups = "positive")
    public void precondition() {
        app.getMainScreen().tapOnAddReminder();
        app.getReminder().enterReminderTitle("Holiday");
    }

    @Test(groups = "positive")
    public void addReminderTitlePositiveTest() {
        app.getReminder().saveReminder();
        Assert.assertTrue(app.getMainScreen().isReminderTitlePresent().contains("Holiday"));
    }

    @Test(groups = "positive")
    public void addReminderDatePositiveTest() {
        app.getReminder().tapOnReminderField();
        app.getReminder().swipeToMonth("OCT", 1, "future");
        app.getReminder().selectDate(30);
        app.getReminder().tapOnYear();
        app.getReminder().swipeToYear("future", "2026");
        app.getReminder().tapOnOk();
        app.getReminder().saveReminder();
        Assert.assertTrue(app.getMainScreen().isReminderDateTimePresent().contains("31/10/2026"));

    }

    @Test(groups = "positive")
    public void addReminderTimePositiveTest() {
        app.getReminder().tapOnTimeField();
        app.getReminder().selectTime("am", 269, 926, 535, 656);
        app.getReminder().tapOnOk();
        app.getReminder().saveReminder();
        Assert.assertTrue(app.getMainScreen().isReminderDateTimePresent().contains("9:00"));

    }

    @Test(groups = "possitive")
    public void repeatSwitchToOffPositiveTest() {
        app.getReminder().tapeRepeatSwitchToOff();
        app.getReminder().saveReminder();
        Assert.assertTrue(app.getMainScreen().getRepeatInfoText().contains("Off"));

    }

    @Test(groups = "positive")
    public void repetitionIntervalPositiveTest() {
        app.getReminder().tapeRepetitionInterval();
        app.getReminder().enterNumber("7");
        app.getReminder().tapOnOkButton();
        app.getReminder().saveReminder();
        Assert.assertTrue(app.getReminder().isRepeatInfoContains("7"));
    }

    @Test(groups = "positive")
    public void repetitiondOfTypePositiveTest() {
        app.getReminder().swipeDown();
        app.getReminder().tapOnRepetitionLink();
        app.getReminder().selectType("Week");
        app.getReminder().saveReminder();
        Assert.assertTrue(app.getMainScreen().isRepetitionContains("Week"));
    }

    @Test
    public void addReminderNegativeTest() {

        app.getMainScreen().tapOnAddReminder();
        app.getReminder().enterReminderTitle("");
        app.getReminder().saveReminder();
        Assert.assertTrue(app.getReminder().isTitleWarningDisplayed("Reminder Title cannot be blank!"));

    }
}


