package com.remindly.tests;

import com.remindly.core.TestBase;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ReminderTests extends TestBase {

    @Test
    public void addReminderPositiveTest() {
        app.getMainScreen().tapOnAddReminder();
        app.getReminder().enterReminderTitle("First test");
        app.getReminder().saveReminder();
        Assert.assertTrue(app.getMainScreen().isReminderTitle().contains("First test"));
    }

}
