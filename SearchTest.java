
package com.smytten.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SearchTest extends BaseTest {

    By searchBox = By.cssSelector(
        "input[placeholder='Search any Shop Product']"
    );

    @Test(priority = 1)
    public void verifySearchBox() {

        driver.get(
            "https://smytten.com/shop/category/skincare/15?source=shop"
        );

        WebElement search = wait.until(
            ExpectedConditions.visibilityOfElementLocated(searchBox)
        );

        Assert.assertTrue(
            search.isDisplayed(),
            "Search box is not displayed"
        );

        System.out.println("Search box verified");
    }

    @Test(priority = 2)
    public void searchProduct() {

        driver.get(
            "https://smytten.com/shop/category/skincare/15?source=shop"
        );

        WebElement search = wait.until(
            ExpectedConditions.visibilityOfElementLocated(searchBox)
        );

        search.clear();

        search.sendKeys("Face Wash");

        Assert.assertEquals(
            search.getAttribute("value"),
            "Face Wash"
        );

        search.sendKeys(Keys.ENTER);

        wait.until(d ->
            d.getPageSource().toLowerCase().contains("face wash")
        );

        System.out.println("Product search executed");
    }

    @Test(priority = 3)
    public void searchAnotherProduct() {

        driver.get(
            "https://smytten.com/shop/category/skincare/15?source=shop"
        );

        WebElement search = wait.until(
            ExpectedConditions.visibilityOfElementLocated(searchBox)
        );

        search.clear();

        search.sendKeys("Sunscreen");

        Assert.assertEquals(
            search.getAttribute("value"),
            "Sunscreen"
        );

        System.out.println("Sunscreen search input verified");
    }
}
