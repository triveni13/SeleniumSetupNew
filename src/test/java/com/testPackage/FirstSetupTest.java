package com.testPackage;

import com.BaseTest;
import com.constants.CommonConstants;
import com.locators.Locators;
import com.utils.InteractionUtil;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

//Yash.dh@browserstack.com

/* Go to mysmartprice.com
    From the top menu
    Select Mobiles->Compare Mobiles
    In Select Mobile-> First Column
    Type Samsung S22 and Select “Samsung Galaxy S22”
    In Select Mobile-> Second Column
    Type “Vivo X60 Pro” and select “Vivo X60 Pro”
    In Select Mobile-> Third Column
    Type “OnePlus 9” and select “OnePlus 9”
    In Select Mobile-> Fourth Column
    Type “Apple iPhone 12” and select “Apple iPhone 12”

    Find the mobile with the lowest price and
    best Antutu Benchmark Scores

    Print:
    mobiles list - Lowest to highest price
    Antutu Benchmark scores - Higlest to lowest score*/

public class FirstSetupTest extends BaseTest {

    @BeforeClass
    public void prerequisite() {
        getDriver().get("https://www.mysmartprice.com/");
        Actions actions = new Actions(getDriver());
        WebElement element = InteractionUtil.findElement(getDriver(), Locators.MOBILE_OPTION);
        actions.moveToElement(element).perform();
        Assert.assertTrue(InteractionUtil.clickElement(getDriver(), Locators.COMPARE_MOBILE));
        Assert.assertTrue(InteractionUtil.clickElement(getDriver(), Locators.SEARCH_FIELD));
        InteractionUtil.sendText(getDriver(), Locators.SEARCH_FIELD, CommonConstants.SAMSUNG_DEVICE);
        InteractionUtil.scrollToElement(getDriver(), Locators.SAMSUNG_DEVICE);
        InteractionUtil.clickElement(getDriver(), Locators.SAMSUNG_DEVICE);
        InteractionUtil.clickElement(getDriver(), Locators.ADD_PRODUCTS);
        InteractionUtil.sendText(getDriver(), Locators.ADD_PRODUCT_SEARCH, CommonConstants.VIVO);
        InteractionUtil.clickElement(getDriver(), Locators.VIVO_DEVICE);
        InteractionUtil.clickElement(getDriver(), Locators.ADD_PRODUCTS);
        InteractionUtil.sendText(getDriver(), Locators.ADD_PRODUCT_SEARCH, CommonConstants.ONE_PLUS);
        InteractionUtil.clickElement(getDriver(), Locators.ONE_PLUS_DEVICE);
        if (InteractionUtil.isElementDisplayed(getDriver(), Locators.SPONSORED_TEXT)) {
            InteractionUtil.clickElement(getDriver(), Locators.CROSS_BUTTON);
        }
        InteractionUtil.clickElement(getDriver(), Locators.ADD_PRODUCTS);
        InteractionUtil.sendText(getDriver(), Locators.ADD_PRODUCT_SEARCH, CommonConstants.APPLE);
        InteractionUtil.clickElement(getDriver(), Locators.APPLE_DEVICE);

    }

    @Test(priority = 1)
    public void printLowestToHighestPrices() {
//        mobiles list -Lowest to highest price
        List<WebElement> elements = InteractionUtil.findElements(getDriver(), Locators.PRICES);
        ArrayList<String> elementTexts = new ArrayList<>();
        for (WebElement element : elements) {
            String text = element.getText().trim();
            if (!text.isEmpty()) {
                elementTexts.add(text);
                System.out.println("Captured text: " + text);
            }
        }
        Collections.sort(elementTexts);
        System.out.println("\nSorted List: " + elementTexts);
    }

    @Test(priority = 2)
    public void printHighestToLowestScores() {
//        Antutu Benchmark scores - Highest to lowest score
        List<WebElement> elements = InteractionUtil.findElements(getDriver(), Locators.ANTUTU_SCORE_OVERALL);
        ArrayList<String> elementTexts = new ArrayList<>();
        for (WebElement element : elements) {
            String text = element.getText().trim();
            if (!text.isEmpty()) {
                elementTexts.add(text);
                System.out.println("Captured text: " + text);
            }
        }
        Collections.sort(elementTexts);
        Collections.reverse(elementTexts);
        System.out.println("\nReversed Sorted List: " + elementTexts);
    }
}