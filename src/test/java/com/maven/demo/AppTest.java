package com.maven.demo;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.DesiredCapabilities;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.remote.MobileCapabilityType;

/**
 * Unit test for simple App.
 */
public class AppTest {
    
    @Test
    public  void f() throws MalformedURLException, InterruptedException {

        new DesiredCapabilities();
        // Set the Desired Capabilities
        DesiredCapabilities caps = new DesiredCapabilities();

        caps.setCapability(MobileCapabilityType.PLATFORM_NAME, "ANDROID");
        caps.setCapability("automationName", "UiAutomator2");
        caps.setCapability(MobileCapabilityType.DEVICE_NAME, "My Phone");
        caps.setCapability("udid", "93b3d10f71da"); // Give Device ID of your mobile phone
        caps.setCapability(MobileCapabilityType.PLATFORM_VERSION, "13");
        // caps.setCapability("appPackage", "com.miui.calculator");
        // caps.setCapability("appActivity", "com.miui.calculator.cal.CalculatorActivity");
        caps.setCapability("noReset", "true");

        Thread.sleep(3000);
        // URL url = new URL("http://127.0.0.1:4723/wd/hub");

        // Instantiate Appium Driver
        AppiumDriver driver = null;
        try {
            driver = new AppiumDriver(new URL("http://127.0.0.1:4723/wd/hub"), caps);

        } catch (MalformedURLException e) {
            System.out.println(e.getMessage());
        }

        // driver.get("http://www.google.com");
        // driver.get("http://www.facebook.com");
        // driver.get("http://www.instagram.com");

        WebElement appDrawer = driver.findElement(By.xpath("//android.widget.LinearLayout[@content-desc=\"Open App drawer\"]"));
        appDrawer.click();
        driver.manage().timeouts().implicitlyWait(Duration.ofMillis(3000));

        WebElement searchBar = driver.findElement(By.id("com.mi.android.globallauncher:id/search_bar_input"));
        searchBar.click();
        driver.manage().timeouts().implicitlyWait(Duration.ofMillis(1000));

        WebElement searchBox = driver.findElement(By.id("com.mi.android.globallauncher:id/search_bar_input"));
        searchBox.sendKeys("Calcul");
        driver.manage().timeouts().implicitlyWait(Duration.ofMillis(3000));

        WebElement calIcon = driver.findElement(By.id("com.mi.android.globallauncher:id/icon_icon"));
        calIcon.click();
        driver.manage().timeouts().implicitlyWait(Duration.ofMillis(2000));

        WebElement six = driver.findElement(By.id("com.miui.calculator:id/btn_6_s"));
        six.click();
        Thread.sleep(1000);

        WebElement plus = driver.findElement(By.id("com.miui.calculator:id/btn_plus_s"));
        plus.click();
        Thread.sleep(1000);

        WebElement nine = driver.findElement(By.id("com.miui.calculator:id/btn_9_s"));
        nine.click();
        Thread.sleep(2000);

        WebElement equals = driver.findElement(By.id("com.miui.calculator:id/btn_equal_s"));
        equals.click();
        Thread.sleep(2000);

        driver.quit();
        System.out.println("Server runniun good!");
    }
}
