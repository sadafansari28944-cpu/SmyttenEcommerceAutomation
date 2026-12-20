
package com.smytten.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

public class ShopPageTest extends BaseTest {

    @Test(priority = 1)
    public void openSkincareCategory() {

        driver.get(
            "https://smytten.com/shop/category/skincare/15?source=shop"
        );

        Assert.assertTrue(
            driver.getCurrentUrl().contains("skincare"),
            "Skincare page not opened"
        );

        System.out.println("Skincare category opened");
    }

    @Test(priority = 2)
    public void verifyCategoryTitle() {

        driver.get(
            "https://smytten.com/shop/category/skincare/15?source=shop"
        );

        String title = driver.getTitle();

        System.out.println("Category title: " + title);

        Assert.assertTrue(
            title.toLowerCase().contains("skincare"),
            "Skincare title not found"
        );
    }

    @Test(priority = 3)
    public void verifyProductInformation() {

        driver.get(
            "https://smytten.com/shop/category/skincare/15?source=shop"
        );

        String page = driver.getPageSource().toLowerCase();

        Assert.assertTrue(
            page.contains("cleansers") ||
            page.contains("serums") ||
            page.contains("moisturizer"),
            "Product category information not found"
        );

        System.out.println("Product information verified");
    }
}
