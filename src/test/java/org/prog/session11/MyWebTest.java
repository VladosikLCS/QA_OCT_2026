
package org.prog.session11;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class MyWebTest {

    private WebDriver driver;

    @BeforeSuite
    public void setUp() {
        driver = new ChromeDriver();
    }

    @AfterSuite
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void testAlloSearch() {
        driver.get("https://allo.ua/");

        WebElement search = driver.findElement(
                By.xpath("//input[@type='search' or @name='q' or contains(@placeholder,'Пошук') or contains(@placeholder,'шукаю')]")
        );

        search.sendKeys("Samsung");

        String searchText = search.getAttribute("value");

        Assert.assertEquals(searchText, "Samsung",
                "Search input value is wrong!");

        search.sendKeys(Keys.ENTER);
    }
}


