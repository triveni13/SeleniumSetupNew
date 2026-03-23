package com.utils;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;
import java.util.List;

public class InteractionUtil {

    private static final int DEFAULT_TIMEOUT = 5;

    public static boolean isElementDisplayed(WebDriver driver, String xpath) {
        try {
            return findElement(driver, xpath).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public static boolean clickElement(WebDriver driver, String locator) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_TIMEOUT));
            WebElement element = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(locator)));
            element.click();
            return true;
        } catch (Exception e) {
            System.out.println("Failed to click element: " + locator);
            return false;
        }
    }

    public static WebElement findElement(WebDriver driver, String locatorXPath) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_TIMEOUT));
        return wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(locatorXPath)));
    }

    public static List<WebElement> findElements(WebDriver driver, String locator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_TIMEOUT));
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(locator)));
        return driver.findElements(By.xpath(locator));
    }

    public static String getText(WebDriver driver, String locator) {
        return findElement(driver, locator).getText().trim();
    }

    public static void sendText(WebDriver driver, String locator, String text) {
        WebElement element = findElement(driver, locator);
        element.clear();
        element.sendKeys(text);
    }

    public static boolean waitForElementDisplayed(WebDriver driver, String locator, int timeout) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(locator)));
            return true;
        } catch (TimeoutException e) {
            System.out.println("Element not visible within timeout: " + locator);
            return false;
        }
    }

    public static boolean scrollToElement(WebDriver driver, String locator) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_TIMEOUT));
            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(locator)));

            JavascriptExecutor js = (JavascriptExecutor) driver;

            js.executeScript("arguments[0].scrollIntoView({behavior:'smooth', block:'center'});", element);

            return true;

        } catch (Exception e) {
            System.out.println("Failed to scroll to element: " + locator);
            return false;
        }
    }

    public static boolean scrollToBottom(WebDriver driver) {
        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
            return true;
        } catch (Exception e) {
            System.out.println("Failed to scroll to bottom");
            return false;
        }
    }

    public static boolean scrollToTop(WebDriver driver) {
        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("window.scrollTo(0, 0)");
            return true;
        } catch (Exception e) {
            System.out.println("Failed to scroll to top");
            return false;
        }
    }
}