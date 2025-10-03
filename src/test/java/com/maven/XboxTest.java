package com.maven;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.DesiredCapabilities;

import io.appium.java_client.AppiumBy.ByAccessibilityId;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.remote.MobileCapabilityType;

public class XboxTest {
    @Test
    public void f() throws MalformedURLException, InterruptedException {

        new DesiredCapabilities();
        // Set the Desired Capabilities
        DesiredCapabilities caps = new DesiredCapabilities();

        caps.setCapability(MobileCapabilityType.PLATFORM_NAME, "ANDROID");
        caps.setCapability("automationName", "UiAutomator2");
        caps.setCapability(MobileCapabilityType.DEVICE_NAME, "My Phone");
        caps.setCapability("udid", "93b3d10f71da"); // Give Device ID of your mobile phone
        caps.setCapability(MobileCapabilityType.PLATFORM_VERSION, "13");
        // caps.setCapability("appPackage", "com.miui.calculator");
        // caps.setCapability("appActivity",
        // "com.miui.calculator.cal.CalculatorActivity");
        caps.setCapability("noReset", "true");

        Thread.sleep(3000);
        // URL url = new URL("http://127.0.0.1:4723/wd/hub");

        // Instantiate Appium Driver
        AndroidDriver driver = null;
        // AppiumDriver driver = null;

        try {
            driver = new AndroidDriver(new URL("http://127.0.0.1:4723/wd/hub"), caps);
            // driver = new AppiumDriver(new URL("http://127.0.0.1:4723/wd/hub"), caps);

        } catch (MalformedURLException e) {
            System.out.println(e.getMessage());
        }

        // driver.get("http://www.google.com");
        // driver.get("http://www.facebook.com");
        // driver.get("http://www.instagram.com");

        WebElement appDrawer = driver
                .findElement(By.xpath("//android.widget.LinearLayout[@content-desc=\"Open App drawer\"]"));
        appDrawer.click();
        driver.manage().timeouts().implicitlyWait(Duration.ofMillis(3000));

        WebElement searchBar = driver.findElement(By.id("com.mi.android.globallauncher:id/search_bar_input"));
        searchBar.click();
        driver.manage().timeouts().implicitlyWait(Duration.ofMillis(1000));

        WebElement searchBox = driver.findElement(By.id("com.mi.android.globallauncher:id/search_bar_input"));
        searchBox.sendKeys("Xbox");
        driver.manage().timeouts().implicitlyWait(Duration.ofMillis(3000));

        WebElement calIcon = driver.findElement(By.id("com.mi.android.globallauncher:id/icon_icon"));
        calIcon.click();
        driver.manage().timeouts().implicitlyWait(Duration.ofMillis(15000));

        WebElement Social = driver.findElement(ByAccessibilityId.accessibilityId("Social tab"));
        Social.click();
        Thread.sleep(5000);

        WebElement myProfile = driver.findElement(ByAccessibilityId.accessibilityId("My Profile tab"));
        myProfile.click();
        Thread.sleep(5000);

        driver.navigate().back();
        Thread.sleep(2000);
        driver.navigate().back();
        Thread.sleep(2000);
        driver.navigate().back();
        Thread.sleep(2000);
        driver.navigate().back();
        Thread.sleep(2000);
        driver.navigate().back();

        driver.pressKey(new KeyEvent(AndroidKey.HOME));
        Thread.sleep(2000);

        driver.pressKey(new KeyEvent(AndroidKey.MENU));
        Thread.sleep(2000);
        WebElement closeRecent = driver.findElement(By.id("com.mi.android.globallauncher:id/clearAnimView"));
        closeRecent.click();
        Thread.sleep(2000);

        driver.quit();
        System.out.println("Server runniung good!");
    }
}
