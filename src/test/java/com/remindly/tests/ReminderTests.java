package com.remindly.tests;

import com.remindly.core.TestBase;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ReminderTests extends TestBase {


    @BeforeMethod
    public void precondition() {
        app.getMainScreen().tapOnAddReminder();
        app.getReminder().enterReminderTitle("Holiday");
    }

    @Test
    public void addReminderTitlePositiveTest() {


        app.getReminder().saveReminder();
        Assert.assertTrue(app.getMainScreen().isReminderTitlePresent().contains("Holiday"));
    }


    @Test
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

    @Test
    public void addReminderTimeTest() {
        app.getReminder().tapOnTimeField();
        app.getReminder().selectTime("am", 269, 926, 535, 656);
        app.getReminder().tapOnOk();
        app.getReminder().saveReminder();
        Assert.assertTrue(app.getMainScreen().isReminderDateTimePresent().contains("9:00"));

    }

    @Test
    public void repeatSwitchToOff() {
        app.getReminder().tapeRepeatSwitchToOff();
        app.getReminder().saveReminder();
        Assert.assertTrue(app.getMainScreen().getRepeatInfoText().contains("Off"));

        }

        @Test
    public void repetitionIntervalTest(){
        app.getReminder().tapeRepetitionInterval();
        app.getReminder().enterNumber("7");
        app.getReminder().tapOnOkButton();
        app.getReminder().saveReminder();
        Assert.assertTrue(app.getReminder().isRepeatInfoContains("7"));
        }

        @Test
    public void repetitiondOfTypeTest(){
        app.getReminder().swipeDown();
        app.getReminder().selectType();
        app.getReminder().saveReminder();
        Assert.assertTrue(app.getReminder().isRepetitionContains("Minute"));
        }
    }


