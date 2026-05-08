package com.remindly.core;

import com.remindly.fw.MainScreenHelper;
import com.remindly.fw.ReminderBaseHelper;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class AppManager {
    AppiumDriver driver;
    MainScreenHelper mainScreen;
    ReminderBaseHelper reminder;

    public void init() throws MalformedURLException {
        // Используем UiAutomator2Options вместо DesiredCapabilities
        UiAutomator2Options options = new UiAutomator2Options();
        options.setPlatformName("Android");
        options.setAutomationName("UIAutomator2");
        options.setPlatformVersion("12");
        options.setDeviceName("pix");
        options.setAppPackage("com.blanyal.remindly");
        options.setAppActivity("com.blanyal.remindme.MainActivity");
        options.setApp("C:/Mob/Remindly.apk");

        // Appium 2.x по умолчанию использует URL без /wd/hub
        driver = new AndroidDriver(new URL("http://127.0.0.1:4723/wd/hub"), options);

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

        mainScreen = new MainScreenHelper(driver);
        reminder = new ReminderBaseHelper(driver);
    }

    public void stop() {
        driver.quit();
    }

    public ReminderBaseHelper getReminder() {
        return reminder;
    }

    public MainScreenHelper getMainScreen() {
        return mainScreen;
    }
}

