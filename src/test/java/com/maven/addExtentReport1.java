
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

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.remote.MobileCapabilityType;

public class addExtentReport1 {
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

                // reporters=================================================================
                ExtentSparkReporter spark = new ExtentSparkReporter(
                                "C:\\Users\\kumar\\OneDrive\\Desktop\\GameAutomationReports\\FlowFreeGame.html");
                // create ExtentReports and attach reporter(s)
                ExtentReports extent = new ExtentReports();
                extent.attachReporter(spark);

                ExtentTest exTest1 = extent.createTest("Test One", "Test to Automate a Game");
                exTest1.pass("Test One ");
                exTest1.log(Status.INFO, "Test One Started");

                // This code is for only to pass tabCursor event to emulator or Devices
                PointerInput finger = new PointerInput(org.openqa.selenium.interactions.PointerInput.Kind.TOUCH,
                                "finger");

                Sequence swipeDown = new Sequence(finger, 1);
                swipeDown
                                .addAction(finger.createPointerMove(Duration.ZERO, Origin.viewport(), 537, 2004))
                                .addAction(finger.createPointerDown(MouseButton.LEFT.asArg()));
                Thread.sleep(3000);
                swipeDown.addAction(finger.createPointerUp(MouseButton.LEFT.asArg()));
                driver.perform(Arrays.asList(swipeDown));

                exTest1.log(Status.PASS, "Launching SearchBox");

                WebElement searchBar = driver.findElement(By.id("com.mi.android.globallauncher:id/search_bar_input"));
                searchBar.click();
                driver.manage().timeouts().implicitlyWait(Duration.ofMillis(1000));

                WebElement searchBox = driver.findElement(By.id("com.mi.android.globallauncher:id/search_bar_input"));
                searchBox.sendKeys("Flow");
                driver.manage().timeouts().implicitlyWait(Duration.ofMillis(3000));
                exTest1.log(Status.PASS, "enter Flow to SearchBox");

                WebElement calIcon = driver.findElement(By.id("com.mi.android.globallauncher:id/icon_icon"));
                calIcon.click();
                driver.manage().timeouts().implicitlyWait(Duration.ofMillis(20000));
                exTest1.log(Status.PASS, "Launching Game");

                // Enter the free Play Button
                PointerInput finger2 = new PointerInput(org.openqa.selenium.interactions.PointerInput.Kind.TOUCH,
                                "finger2");

                Sequence swipeDown2 = new Sequence(finger2, 1);
                swipeDown2
                                .addAction(finger2.createPointerMove(Duration.ZERO, Origin.viewport(), 536, 1048))
                                .addAction(finger2.createPointerDown(MouseButton.LEFT.asArg()));
                Thread.sleep(3000);
                swipeDown2.addAction(finger2.createPointerUp(MouseButton.LEFT.asArg()));
                driver.perform(Arrays.asList(swipeDown2));
                Thread.sleep(2000);
                exTest1.log(Status.PASS, "Enter the play button");

                // Enter the ClassPack Button
                PointerInput finger3 = new PointerInput(org.openqa.selenium.interactions.PointerInput.Kind.TOUCH,
                                "finger3");

                Sequence swipeDown3 = new Sequence(finger3, 1);
                swipeDown3
                                .addAction(finger3.createPointerMove(Duration.ZERO, Origin.viewport(), 232, 678))
                                .addAction(finger3.createPointerDown(MouseButton.LEFT.asArg()));
                Thread.sleep(3000);
                swipeDown3.addAction(finger3.createPointerUp(MouseButton.LEFT.asArg()));
                driver.perform(Arrays.asList(swipeDown3));
                Thread.sleep(2000);
                exTest1.log(Status.PASS, "Enter the class pack");

                // Enter the Easy Pack 7 Level Button
                PointerInput finger4 = new PointerInput(org.openqa.selenium.interactions.PointerInput.Kind.TOUCH,
                                "finger4");

                Sequence swipeDown4 = new Sequence(finger4, 1);
                swipeDown4
                                .addAction(finger4.createPointerMove(Duration.ZERO, Origin.viewport(), 379, 939))
                                .addAction(finger4.createPointerDown(MouseButton.LEFT.asArg()));
                Thread.sleep(3000);
                swipeDown4.addAction(finger4.createPointerUp(MouseButton.LEFT.asArg()));
                driver.perform(Arrays.asList(swipeDown4));
                Thread.sleep(2000);
                exTest1.log(Status.PASS, "Choose the level");

                // Enter the Help Button
                PointerInput finger5 = new PointerInput(org.openqa.selenium.interactions.PointerInput.Kind.TOUCH,
                                "finger5");

                Sequence swipeDown5 = new Sequence(finger5, 1);
                swipeDown5
                                .addAction(finger5.createPointerMove(Duration.ZERO, Origin.viewport(), 536, 1987))
                                .addAction(finger5.createPointerDown(MouseButton.LEFT.asArg()));
                Thread.sleep(3000);
                swipeDown5.addAction(finger5.createPointerUp(MouseButton.LEFT.asArg()));
                driver.perform(Arrays.asList(swipeDown5));
                exTest1.log(Status.PASS, "Entering Game Play");

                // Quite the game Play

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
                driver.pressKey(new KeyEvent(AndroidKey.HOME));
                Thread.sleep(2000);
                exTest1.log(Status.PASS, "Back to HomeScreen");

                driver.pressKey(new KeyEvent(AndroidKey.MENU));
                Thread.sleep(2000);
                WebElement closeRecent = driver.findElement(By.id("com.mi.android.globallauncher:id/clearAnimView"));
                closeRecent.click();
                Thread.sleep(2000);
                exTest1.log(Status.PASS, "Successfuly exit and clear the recent task");

                Thread.sleep(2000);
                driver.quit();
                exTest1.log(Status.INFO, "Test One Completed!");

                System.out.println("Server runniung good!");

                extent.flush();
        }

}
