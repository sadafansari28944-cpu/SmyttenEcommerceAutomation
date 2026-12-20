
package com.smytten.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HomePageTest extends BaseTest {

    @Test(priority = 1)
    public void verifyHomePageTitle() {

        String title = driver.getTitle();

        System.out.println("Title: " + title);

        Assert.assertTrue(
            title.contains("Smytten"),
            "Website title is incorrect"
        );
    }

    @Test(priority = 2)
    public void verifyWebsiteURL() {

        String url = driver.getCurrentUrl();

        Assert.assertTrue(
            url.contains("smytten.com"),
            "Incorrect website URL"
        );

        System.out.println("Website URL verified");
    }

    @Test(priority = 3)
    public void verifyHomePageContent() {

        String page = driver.getPageSource();

        Assert.assertTrue(
            page.toLowerCase().contains("smytten"),
            "Smytten content not found"
        );

        System.out.println("Homepage content verified");
    }
}
