package com.remindly.core;

import com.remindly.fw.MainScreenHelper;
import com.remindly.fw.ReminderBaseHelper;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class AppManager {
    AppiumDriver driver;
    DesiredCapabilities capabilities;
    MainScreenHelper main_screen;
    ReminderBaseHelper reminder;

    public void init() throws MalformedURLException {
        capabilities = new DesiredCapabilities();
        capabilities.setCapability("platformName", "Android");
        capabilities.setCapability("automationName", "UIAutomator2");
        capabilities.setCapability("platformVersion", "12");
        capabilities.setCapability("deviceName", "pix");
        capabilities.setCapability("appPackage", "com.blanyal.remindly");
        capabilities.setCapability("appActivity", "com.blanyal.remindme.MainActivity");
        capabilities.setCapability("app", "C:/Mob/Remindly.apk");

        driver = new AndroidDriver(new URL("http://127.0.0.1:4723/wd/hub"), capabilities);

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

        main_screen = new MainScreenHelper(driver);
        reminder = new ReminderBaseHelper(driver);

    }

    public void stop() {
        driver.quit();
    }

    public MainScreenHelper getMain_screen() {
        return main_screen;
    }

    public ReminderBaseHelper getReminder() {
        return reminder;
    }
}
