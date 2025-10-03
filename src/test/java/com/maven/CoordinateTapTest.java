package com.maven;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.Arrays;
import java.util.Collections;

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

public class CoordinateTapTest {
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
        // caps.setCapability("appPackage", "com.mojang.minecrafttrialpe");
        // caps.setCapability("appActivity",
        // "com.mojang.minecraftpe.MainActivity");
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

        // Launching Minecraft Game=======================================================================

        WebElement appDrawer = driver
                .findElement(By.xpath("//android.widget.LinearLayout[@content-desc=\"Open App drawer\"]"));
        appDrawer.click();
        driver.manage().timeouts().implicitlyWait(Duration.ofMillis(3000));

        WebElement searchBar = driver.findElement(By.id("com.mi.android.globallauncher:id/search_bar_input"));
        searchBar.click();
        driver.manage().timeouts().implicitlyWait(Duration.ofMillis(1000));

        WebElement searchBox = driver.findElement(By.id("com.mi.android.globallauncher:id/search_bar_input"));
        searchBox.sendKeys("Mine");
        driver.manage().timeouts().implicitlyWait(Duration.ofMillis(3000));

        WebElement calIcon = driver.findElement(By.id("com.mi.android.globallauncher:id/icon_icon"));
        calIcon.click();
        Thread.sleep(25000);


        // This code is for only to pass tabCursor event to emulator or Devices
        PointerInput finger = new PointerInput(org.openqa.selenium.interactions.PointerInput.Kind.TOUCH, "finger");

        Sequence swipeDown = new Sequence(finger, 1);
        swipeDown
                .addAction(finger.createPointerMove(Duration.ZERO, Origin.viewport(), 1214, 525))
                .addAction(finger.createPointerDown(MouseButton.LEFT.asArg()));
        Thread.sleep(1000);
        swipeDown.addAction(finger.createPointerUp(MouseButton.LEFT.asArg()));
        driver.perform(Arrays.asList(swipeDown));
        Thread.sleep(3000);
        
        PointerInput finger2 = new PointerInput(org.openqa.selenium.interactions.PointerInput.Kind.TOUCH, "finger2");

        Sequence swipeDown2 = new Sequence(finger2, 1);
        swipeDown2
                .addAction(finger2.createPointerMove(Duration.ZERO, Origin.viewport(), 1251, 301))
                .addAction(finger2.createPointerDown(MouseButton.LEFT.asArg()));
        Thread.sleep(1000);
        swipeDown2.addAction(finger2.createPointerUp(MouseButton.LEFT.asArg()));
        driver.perform(Arrays.asList(swipeDown2));
        Thread.sleep(2000);

        PointerInput finger3 = new PointerInput(org.openqa.selenium.interactions.PointerInput.Kind.TOUCH, "finger3");

        Sequence swipeDown3 = new Sequence(finger3, 1);
        swipeDown3
                .addAction(finger3.createPointerMove(Duration.ZERO, Origin.viewport(), 1058, 213))
                .addAction(finger3.createPointerDown(MouseButton.LEFT.asArg()));
        Thread.sleep(1000);
        swipeDown3.addAction(finger3.createPointerUp(MouseButton.LEFT.asArg()));
        driver.perform(Arrays.asList(swipeDown3));
        Thread.sleep(3000);


         PointerInput finger4 = new PointerInput(PointerInput.Kind.TOUCH, "finger4");
          Sequence longpress = new Sequence(finger4, 1);
          longpress.addAction(finger4.createPointerMove(Duration.ofMillis(0),PointerInput.Origin.viewport(), 371, 660));
          longpress.addAction(finger4.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
          longpress.addAction(finger4.createPointerMove(Duration.ofMillis(100),PointerInput.Origin.viewport(), 371, 660));
          longpress.addAction(finger4.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
          ((AndroidDriver)driver).perform(Collections.singletonList(longpress));
        Thread.sleep(20000);

        // Enter the Play Now Button

        PointerInput finger5 = new PointerInput(PointerInput.Kind.TOUCH, "finger5");
          Sequence longpress2 = new Sequence(finger5, 1);
          longpress2.addAction(finger5.createPointerMove(Duration.ofMillis(0),PointerInput.Origin.viewport(), 2267, 901));
          longpress2.addAction(finger5.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
          longpress2.addAction(finger5.createPointerMove(Duration.ofMillis(1000),PointerInput.Origin.viewport(), 2267, 901));
          longpress2.addAction(finger5.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
          ((AndroidDriver)driver).perform(Collections.singletonList(longpress2));

    
        PointerInput finger6 = new PointerInput(PointerInput.Kind.TOUCH, "finger6");
          Sequence longpress3 = new Sequence(finger5, 1);
          longpress3.addAction(finger6.createPointerMove(Duration.ofMillis(0),PointerInput.Origin.viewport(), 198, 829));
          longpress3.addAction(finger6.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
          longpress3.addAction(finger6.createPointerMove(Duration.ofMillis(5000),PointerInput.Origin.viewport(), 198, 829));
          longpress3.addAction(finger6.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
          ((AndroidDriver)driver).perform(Collections.singletonList(longpress3));
        Thread.sleep(1000);

        // Quite the game Play

        driver.pressKey(new KeyEvent(AndroidKey.HOME));
        Thread.sleep(1000);

        driver.pressKey(new KeyEvent(AndroidKey.HOME));
        Thread.sleep(1000);


        driver.pressKey(new KeyEvent(AndroidKey.MENU));
        Thread.sleep(1000);
        WebElement closeRecent = driver.findElement(By.id("com.mi.android.globallauncher:id/clearAnimView"));
        closeRecent.click();
        Thread.sleep(2000);


        driver.quit();
        System.out.println("Server runniung good!");

    }

}
