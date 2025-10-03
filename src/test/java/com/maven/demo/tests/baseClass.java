package com.maven.demo.tests;

import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

import io.appium.java_client.remote.MobileCapabilityType;

public class baseClass {

    @BeforeTest
    public void setup() {
        DesiredCapabilities caps = new DesiredCapabilities();

        caps.setCapability(MobileCapabilityType.PLATFORM_NAME, "ANDROID");
        caps.setCapability(MobileCapabilityType.PLATFORM_VERSION, "");
        caps.setCapability(MobileCapabilityType.DEVICE_NAME, "");
        caps.setCapability(MobileCapabilityType.UDID, "");
        caps.setCapability(MobileCapabilityType.NEW_COMMAND_TIMEOUT, 60);
        caps.setCapability(MobileCapabilityType.BROWSER_NAME, "Chrome");
        // caps.setCapability(MobileCapabilityType.APP, "");

        // URL url = new URL("")

    }

    @AfterTest
    public void teardown() {

    }

}
