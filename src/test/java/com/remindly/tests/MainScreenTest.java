package com.remindly.tests;

import com.remindly.core.TestBase;
import org.testng.Assert;
import org.testng.annotations.Test;

public class MainScreenTest extends TestBase {

    @Test
    public void appLunchTest() {
        Assert.assertTrue(app.getMainScreen().isNoReminderTextPresent());
    }
}
