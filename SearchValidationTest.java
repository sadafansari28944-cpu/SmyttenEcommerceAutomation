package com.smytten.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

public class SearchValidationTest extends BaseTest {

    @Test
    public void TC12_verifyEmptySearch() {
        // Yahan apna empty search test likhenge
    }

    @Test
    public void TC13_verifyIncorrectWebsiteTitle() {
        String actualTitle = driver.getTitle();

        Assert.assertEquals(actualTitle, "Amazon",
                "Title verification failed: Expected title is incorrect");
    }
}