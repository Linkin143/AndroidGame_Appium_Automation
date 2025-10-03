
package com.maven;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.Arrays;

import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.PointerInput.MouseButton;
import org.openqa.selenium.interactions.PointerInput.Origin;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.remote.DesiredCapabilities;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.remote.MobileCapabilityType;

public class FCMobile24gameTest2 {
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

        // This code is for only to pass tabCursor event to emulator or Devices
        PointerInput finger = new PointerInput(org.openqa.selenium.interactions.PointerInput.Kind.TOUCH, "finger");

        Sequence swipeDown = new Sequence(finger, 1);
        swipeDown
                .addAction(finger.createPointerMove(Duration.ZERO, Origin.viewport(), 537, 2004))
                .addAction(finger.createPointerDown(MouseButton.LEFT.asArg()));
        Thread.sleep(2000);
        swipeDown.addAction(finger.createPointerUp(MouseButton.LEFT.asArg()));
        driver.perform(Arrays.asList(swipeDown));

        // Opening
        // KeyBoard=======================================================================================

        WebElement searchBar = driver.findElement(By.id("com.mi.android.globallauncher:id/search_bar_input"));
        searchBar.click();
        driver.manage().timeouts().implicitlyWait(Duration.ofMillis(1000));

        // Searching for the
        // Game========================================================================
        WebElement searchBox = driver.findElement(By.id("com.mi.android.globallauncher:id/search_bar_input"));
        searchBox.sendKeys("Fc");
        driver.manage().timeouts().implicitlyWait(Duration.ofMillis(3000));

        // Launching
        // Game=========================================================================
        WebElement calIcon = driver.findElement(By.id("com.mi.android.globallauncher:id/icon_icon"));
        calIcon.click();
        // driver.manage().timeouts().implicitlyWait(Duration.ofMillis(40000));
        Thread.sleep(90000);


        // Enter the KickOff
        // Button==========================================================
        PointerInput finger2 = new PointerInput(org.openqa.selenium.interactions.PointerInput.Kind.TOUCH, "finger2");

        Sequence swipeDown2 = new Sequence(finger2, 1);
        swipeDown2
                .addAction(finger2.createPointerMove(Duration.ZERO, Origin.viewport(), 523, 1799))
                .addAction(finger2.createPointerDown(MouseButton.LEFT.asArg()));
        Thread.sleep(2000);
        swipeDown2.addAction(finger2.createPointerUp(MouseButton.LEFT.asArg()));
        driver.perform(Arrays.asList(swipeDown2));
        Thread.sleep(8000);

        // Enter the Final Match
        // Button===========================================================
        PointerInput finger3 = new PointerInput(org.openqa.selenium.interactions.PointerInput.Kind.TOUCH, "finger3");

        Sequence swipeDown3 = new Sequence(finger3, 1);
        swipeDown3
                .addAction(finger3.createPointerMove(Duration.ZERO, Origin.viewport(), 804, 1197))
                .addAction(finger3.createPointerDown(MouseButton.LEFT.asArg()));
        Thread.sleep(2000);
        swipeDown3.addAction(finger3.createPointerUp(MouseButton.LEFT.asArg()));
        driver.perform(Arrays.asList(swipeDown3));
        Thread.sleep(5000);

        // Enter the Play Button
        PointerInput finger4 = new PointerInput(org.openqa.selenium.interactions.PointerInput.Kind.TOUCH, "finger4");

        Sequence swipeDown4 = new Sequence(finger4, 1);
        swipeDown4
                .addAction(finger4.createPointerMove(Duration.ZERO, Origin.viewport(), 984, 1956))
                .addAction(finger4.createPointerDown(MouseButton.LEFT.asArg()));
        Thread.sleep(2000);
        swipeDown4.addAction(finger4.createPointerUp(MouseButton.LEFT.asArg()));
        driver.perform(Arrays.asList(swipeDown4));
        Thread.sleep(5000);

        // Enter the Play Now Button
        PointerInput finger5 = new PointerInput(org.openqa.selenium.interactions.PointerInput.Kind.TOUCH, "finger5");

        Sequence swipeDown5 = new Sequence(finger5, 1);
        swipeDown5
                .addAction(finger5.createPointerMove(Duration.ZERO, Origin.viewport(), 877, 1186))
                .addAction(finger5.createPointerDown(MouseButton.LEFT.asArg()));
        Thread.sleep(2000);
        swipeDown5.addAction(finger5.createPointerUp(MouseButton.LEFT.asArg()));
        driver.perform(Arrays.asList(swipeDown5));
        Thread.sleep(80000);

        // Enter the Help Button
        PointerInput finger6 = new PointerInput(org.openqa.selenium.interactions.PointerInput.Kind.TOUCH, "finger6");

        Sequence swipeDown6 = new Sequence(finger6, 1);
        swipeDown6
                .addAction(finger6.createPointerMove(Duration.ZERO, Origin.viewport(), 630, 2164))
                .addAction(finger6.createPointerDown(MouseButton.LEFT.asArg()));
        Thread.sleep(1000);

        swipeDown6.addAction(finger6.createPointerUp(MouseButton.LEFT.asArg()));
        driver.perform(Arrays.asList(swipeDown6));
        Thread.sleep(1000);

        PointerInput finger7 = new PointerInput(org.openqa.selenium.interactions.PointerInput.Kind.TOUCH, "finger7");

        Sequence swipeDown7 = new Sequence(finger7, 1);
        swipeDown7
                .addAction(finger7.createPointerMove(Duration.ZERO, Origin.viewport(), 835, 2164))
                .addAction(finger7.createPointerDown(MouseButton.LEFT.asArg()));
        Thread.sleep(1000);
        swipeDown7.addAction(finger7.createPointerUp(MouseButton.LEFT.asArg()));
        driver.perform(Arrays.asList(swipeDown7));
        Thread.sleep(1000);

        // Quite the game Play

        driver.pressKey(new KeyEvent(AndroidKey.HOME));
        Thread.sleep(1000);

        driver.pressKey(new KeyEvent(AndroidKey.HOME));
        Thread.sleep(1000);

        driver.pressKey(new KeyEvent(AndroidKey.HOME));
        Thread.sleep(1000);

        driver.pressKey(new KeyEvent(AndroidKey.MENU));
        Thread.sleep(2000);
        WebElement closeRecent = driver.findElement(By.id("com.mi.android.globallauncher:id/clearAnimView"));
        closeRecent.click();
        Thread.sleep(2000);

        driver.quit();
        System.out.println("Server runniung good!");
    }

}
