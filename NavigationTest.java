
package com.smytten.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

public class NavigationTest extends BaseTest {

    @Test(priority = 1)
    public void verifyAboutUsPage() {

        driver.get(
            "https://smytten.com/web/about-us.html"
        );

        String title = driver.getTitle();

        Assert.assertTrue(
            title.toLowerCase().contains("about"),
            "About Us page not opened"
        );

        System.out.println("About Us page verified");
    }

    @Test(priority = 2)
    public void verifyFAQPage() {

        driver.get(
            "https://smytten.com/web/faq_new.htm"
        );

        String page = driver.getPageSource().toLowerCase();

        Assert.assertTrue(
            page.contains("smytten"),
            "FAQ page content not found"
        );

        System.out.println("FAQ page verified");
    }
}
