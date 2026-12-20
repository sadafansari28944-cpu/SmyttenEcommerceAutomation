
package com.smytten.tests;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

public class BaseTest {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeMethod
    public void setUp() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.manage().timeouts()
              .implicitlyWait(Duration.ofSeconds(3));

        driver.manage().timeouts()
              .pageLoadTimeout(Duration.ofSeconds(60));

        wait = new WebDriverWait(
            driver, Duration.ofSeconds(15)
        );

        driver.get("https://smytten.com");

        System.out.println("Smytten website opened");
    }

    @AfterMethod
    public void tearDown() {

        if (driver != null) {
            driver.quit();
            System.out.println("Browser closed");
        }
    }
}
