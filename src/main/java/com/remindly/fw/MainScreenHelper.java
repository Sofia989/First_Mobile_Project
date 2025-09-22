package com.remindly.fw;

import com.remindly.core.BaseHelper;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;

import java.util.Collection;

public class MainScreenHelper extends BaseHelper {

    public MainScreenHelper(AppiumDriver driver){
        super(driver);
    }

    public void confirm() {
        tap(By.id("android:id/button1"));
    }

    public boolean isNoReminderTextPresent() {
        return isElementPresent(By.id("no_reminder_text"));
    }

    public void tapOnAddReminder() {
        tap(By.id("add_reminder"));
    }

    public String isReminderTitlePresent() {
        pause(500);
        return isTextPresent(By.id("recycle_title"));
    }

    public String isReminderDateTimePresent() {
        pause(500);
        return isTextPresent(By.id("recycle_date_time"));
    }

    public String getRepeatInfoText() {
        pause(500);
        return driver.findElement(By.id("recycle_repeat_info")).getText();
    }

    public boolean isRepetitionContains(String minute) {
        return getRepeatInfoText().contains(minute);
    }
}
