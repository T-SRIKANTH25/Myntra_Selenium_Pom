package com.example.pages;

import org.openqa.selenium.*;

public class Product {

    WebDriver driver;

    public Product(WebDriver driver) {
        this.driver = driver;
    }


   By seventhProduct = By.xpath("(//li[@class='product-base'])[7]");

    public void scrollAndClick7thProduct() throws InterruptedException {

        WebElement product = driver.findElement(seventhProduct);

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView(true);", product);

        product.click();
    }


}
