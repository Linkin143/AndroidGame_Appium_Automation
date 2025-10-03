package com.maven;
import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.remote.MobileCapabilityType;

public class TestChrome {
    @Test
  public void f() throws MalformedURLException, InterruptedException {

        new DesiredCapabilities();
        //Set the Desired Capabilities
        DesiredCapabilities caps = new DesiredCapabilities();

        // caps.setCapability(MobileCapabilityType.BROWSER_NAME,"CHROME");
        caps.setCapability(MobileCapabilityType.PLATFORM_NAME , "ANDROID");
        caps.setCapability("automationName", "UiAutomator2");

        caps.setCapability(MobileCapabilityType.DEVICE_NAME, "My Phone");
        caps.setCapability("udid", "93b3d10f71da"); //Give Device ID of your mobile phone
        caps.setCapability(MobileCapabilityType.PLATFORM_VERSION, "13");
        caps.setCapability("appPackage", "com.android.chrome");
        caps.setCapability("appActivity", "com.google.android.apps.chrome.Main");
        caps.setCapability("noReset", "true");
        // URL url = new URL("http://127.0.0.1:4723/wd/hub");

        //Instantiate Appium Driver
        AppiumDriver driver = null;
        try {
            driver = new AppiumDriver(new URL("http://127.0.0.1:4723/wd/hub"), caps);

        } catch (MalformedURLException e) {
            System.out.println(e.getMessage());
        }
        driver.get("http://www.google.com");
        driver.get("http://www.facebook.com");
        driver.get("http://www.instagram.com");
  }
}

