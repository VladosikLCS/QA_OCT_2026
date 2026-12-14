

package org.prog.session12;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class MyWebTest {

    private WebDriver driver;

    @BeforeSuite
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    }

    @AfterSuite
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    // Задание преподавателя: Cloudflare
    @Test
    public void testCloudFlare() throws InterruptedException {

        driver.get("https://www.cloudflare.com/");

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(30));

        WebElement acceptCookiesBtn = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.id("onetrust-accept-btn-handler")));

        acceptCookiesBtn.click();

        WebElement signUpBtn = driver.findElement(
                By.partialLinkText("Start building for free"));

        Actions actions = new Actions(driver);
        actions.moveToElement(signUpBtn);
        actions.pause(Duration.ofSeconds(5));
        actions.click();
        actions.perform();

        Thread.sleep(5000);

        System.out.println("done!");
    }

    // Задание преподавателя: прокрутка страницы через JavaScript
    @Test
    public void js() {

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript("window.scrollBy(0,500)");
    }

    // Задание: найти первые три телефона на ALLO
    // и вывести код товара и процессор


    @Test
    public void testAlloPhones() {

        driver.get("https://allo.ua/ua/catalogsearch/result/?q=iPhone");

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(20));

        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(
                By.cssSelector(".product-card"), 2
        ));

        List<WebElement> products =
                driver.findElements(By.cssSelector(".product-card"));

        JavascriptExecutor js = (JavascriptExecutor) driver;

        System.out.println("Найдено карточек: " + products.size());

        for (int i = 0; i < 3; i++) {

            WebElement product = products.get(i);

            WebElement codeElement = product.findElement(
                    By.cssSelector(".product-sku__value")
            );

            WebElement processorElement = product.findElement(
                    By.xpath(".//dt[normalize-space()='Процесор']/following-sibling::dd")
            );

            String productCode = (String) js.executeScript(
                    "return arguments[0].textContent.trim();",
                    codeElement
            );

            String processor = (String) js.executeScript(
                    "return arguments[0].textContent.trim();",
                    processorElement
            );

            System.out.println("Товар №" + (i + 1));
            System.out.println("Код товара: " + productCode);
            System.out.println("Процессор: " + processor);
            System.out.println("------------------------");
        }
    }
    }



