package com.remindly.fw;

import com.remindly.core.BaseHelper;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import java.util.List;

public class ReminderHelper extends BaseHelper {

    public ReminderHelper(AppiumDriver driver) {
        super(driver);
    }

    public void enterReminderTitle(String title) {
        pause(500);
        type(By.id("reminder_title"), title);
    }

    public void saveReminder() {
        tap(By.id("save_reminder"));
    }

    public void tapOnReminderField() {
        tap(By.id("date"));
    }

    public void swipeToMonth(String month, int swipeCount, String period) {
        pause(500);

        if (!getSelectedMonth().equals(month)) {
            for (int i = 0; i < swipeCount; i++) {
                if (period.equals("future")) {
                    swipe(0.8, 0.4);
                } else if (period.equals("past")) {
                    swipe(0.5, 0.9);
                }
            }
        }
    }

    private String getSelectedMonth() {
        return isTextPresent(By.id("date_picker_month"));
    }

    public void selectDate(int index) {
        List<WebElement> days = driver.findElements(By.className("android.view.View"));
        days.get(index).click();
    }

    public void tapOnYear() {
        tap(By.id("date_picker_year"));
    }

    public void swipeToYear(String period, String year) {
        pause(500);

        if (!getSelectedYear().equals(year)) {
            if (period.equals("future")) {
                swipeUntilNeededYear(year, 0.6, 0.5);
            } else if (period.equals("past")) {
                swipeUntilNeededYear(year, 0.5, 0.6);
            }
        }
        tap(By.id("month_text_view"));

    }

    private void swipeUntilNeededYear(String year, double start, double stop) {
        while (!getYear().equals(year)) {
            swipeInElement(By.className("android.widget.ListView"), start, stop);
        }
        getYear();
    }

    private String getYear() {
        return isTextPresent(By.id("month_text_view"));
    }

    private String getSelectedYear() {
        return isTextPresent(By.id("date_picker_year"));
    }

    public void tapOnOk() {
        tap(By.xpath("//*[@text='OK']"));
    }

    public void tapOnTimeField() {
        tap(By.id("time"));
    }

    public void selectTime(String timeOfDay, int xHour, int yHour, int xMin, int yMin) {
        pause(500);

        if (timeOfDay.equals("am")) {
            tapWithCoordinates(281, 1332);

        } else if (timeOfDay.equals("pm")) {
            tapWithCoordinates(804, 1332);
        }
        tapWithCoordinates(xHour, yHour);
        tapWithCoordinates(xMin, yMin);
    }

    public void tapeRepeatSwitchToOff() {
        tap(By.id("repeat_switch"));
    }

    public void tapeRepetitionInterval() {
        tap(By.id("repeat_no_text"));
    }


    public void enterNumber(String value) {
        pause(500);
        driver.findElement(By.className("android.widget.EditText")).sendKeys(value);
    }

    public void tapOnOkButton() {
        pause(500);
        tap(By.id("android:id/button1"));
    }

    public boolean isRepeatInfoContains(String value) {
        pause(500);
        String text = driver.findElement(By.id("recycle_repeat_info")).getText();
        return text.contains(value);

    }

    public void swipeDown() {
        swipe(0.8, 0.4);
    }


    public boolean isRepetitionContains(String value) {
        String text = driver.findElement(By.id("recycle_repeat_info")).getText();
        return text.contains(value);
    }

    public void selectType(String typeRep) {
        tap(By.xpath("//*[@text='" + typeRep + "']"));
    }

    public void tapOnRepetitionLink() {
        tap(By.id("RepeatType"));
    }

    public boolean isTitleWarningDisplayed(String warningText) {
        pause(500);
        return !driver.findElements(By.xpath("//*[contains(@text,'Reminder')]")).isEmpty();

    }
    }

//"//*[@text='" + //typeRep + "'"//


