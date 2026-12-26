
package org.prog.session13;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.math.BigDecimal;
import java.sql.*;
import java.time.Duration;
import java.util.List;

public class SQLDemo {

    @Test
    public void dbTest() throws Exception {


        try (Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/db",
                "root",
                "password")) {


            try (Statement stmt = conn.createStatement()) {
                stmt.executeUpdate(
                        "CREATE TABLE IF NOT EXISTS phones (" +
                                "goods_id VARCHAR(50) PRIMARY KEY, " +
                                "price DECIMAL(10,2), " +
                                "model_name VARCHAR(500))"
                );
            }

            WebDriver driver = new ChromeDriver();

            try {
                driver.get("https://allo.ua/ua/catalogsearch/result/?q=iPhone");

                WebDriverWait wait = new WebDriverWait(
                        driver, Duration.ofSeconds(15));

                wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(
                        By.cssSelector(".product-card"), 2));

                List<WebElement> products =
                        driver.findElements(By.cssSelector(".product-card"));


                for (int i = 0; i < 3; i++) {

                    WebElement product = products.get(i);

                    String goodsId = getText(driver, product,
                            ".product-sku__value");

                    String modelName = getText(driver, product,
                            ".product-card__title");

                    String priceText = getText(driver, product,
                            ".v-pb__cur .sum");


                    String cleanPrice = priceText
                            .replaceAll("[\\s\\u00A0\\u202F]", "")
                            .replaceAll("[^0-9,.]", "")
                            .replace(",", ".");

                    BigDecimal price = new BigDecimal(cleanPrice);

                    System.out.println("\nТовар: " + modelName);
                    System.out.println("Артикул: " + goodsId);
                    System.out.println("Цена: " + price);


                    String selectSql =
                            "SELECT price, model_name FROM phones WHERE goods_id = ?";

                    try (PreparedStatement selectStmt =
                                 conn.prepareStatement(selectSql)) {

                        selectStmt.setString(1, goodsId);

                        try (ResultSet rs = selectStmt.executeQuery()) {

                            if (rs.next()) {


                                BigDecimal dbPrice = rs.getBigDecimal("price");
                                String dbModelName = rs.getString("model_name");

                                System.out.println("Товар найден в БД");


                                Assert.assertEquals(
                                        dbPrice.compareTo(price),
                                        0,
                                        "Цена товара не совпадает!"
                                );


                                Assert.assertEquals(
                                        dbModelName,
                                        modelName,
                                        "Название товара не совпадает!"
                                );

                                System.out.println("Данные совпадают!");

                            } else {


                                String insertSql =
                                        "INSERT INTO phones (goods_id, price, model_name) " +
                                                "VALUES (?, ?, ?)";

                                try (PreparedStatement insertStmt =
                                             conn.prepareStatement(insertSql)) {

                                    insertStmt.setString(1, goodsId);
                                    insertStmt.setBigDecimal(2, price);
                                    insertStmt.setString(3, modelName);

                                    insertStmt.executeUpdate();
                                }

                                System.out.println("Товар добавлен в БД!");
                            }
                        }
                    }
                }

            } finally {
                driver.quit();
            }
        }
    }


    private String getText(WebDriver driver,
                           WebElement parent,
                           String cssSelector) {

        WebElement element = parent.findElement(
                By.cssSelector(cssSelector));

        JavascriptExecutor js = (JavascriptExecutor) driver;

        return ((String) js.executeScript(
                "return arguments[0].textContent.trim();",
                element
        ));
    }
}
