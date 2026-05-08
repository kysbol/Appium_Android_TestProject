package com.remindly.fw;

import com.remindly.core.BaseHelper;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;

public class ReminderBaseHelper extends BaseHelper {
    public ReminderBaseHelper(AppiumDriver driver) {
        super(driver);
    }

   // public void enterReminderTitle(String text) {
    //    tap(By.id("com.blanyal.remindly:id/reminder_title"));
   // }

    public void enterReminderTitle(String text) {
        tap(By.id("com.blanyal.remindly:id/reminder_title"));
        driver.findElement(By.id("com.blanyal.remindly:id/reminder_title"))
                .sendKeys(text);
    }

    public void saveReminder() {
        tap(By.id("save_reminder"));
    }
}
