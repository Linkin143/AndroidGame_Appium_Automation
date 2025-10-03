package com.maven;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.Collections;

import org.junit.Test;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.remote.DesiredCapabilities;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.remote.MobileCapabilityType;

public class TestLongPress {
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

    
        //   Point location = el.getLocation();
          PointerInput finger4 = new PointerInput(PointerInput.Kind.TOUCH, "finger4");
          Sequence longpress = new Sequence(finger4, 1);
          longpress.addAction(finger4.createPointerMove(Duration.ofMillis(0),PointerInput.Origin.viewport(), 335, 1790));
          longpress.addAction(finger4.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
          longpress.addAction(finger4.createPointerMove(Duration.ofMillis(1000),PointerInput.Origin.viewport(), 335, 1790));
          longpress.addAction(finger4.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
          ((AndroidDriver)driver).perform(Collections.singletonList(longpress));
     }


}

