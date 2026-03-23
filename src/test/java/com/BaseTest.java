package com;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;


public class BaseTest {

    protected static ThreadLocal<WebDriver> threadLocalDriver = new ThreadLocal<>();

    @BeforeTest
    public static void setup() {
        System.out.println("Setting up driver");
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        threadLocalDriver.set(driver);
    }

    @AfterTest
    public static void cleanup() {
        System.out.println("Quiting driver");
        getDriver().quit();
        threadLocalDriver.remove();
    }

    public static WebDriver getDriver() {
        return threadLocalDriver.get();
    }

}
