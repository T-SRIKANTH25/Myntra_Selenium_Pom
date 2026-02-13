package com.example.pages;

import java.time.Duration;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductDetails {

    WebDriver driver;

    public ProductDetails(WebDriver driver) {
        this.driver = driver;
    }


    By size = By.className("size-buttons-unified-size");
    By addToBag = By.xpath("//div[text()='ADD TO BAG']");
    By goToBag = By.xpath("//a[@href='/checkout/cart' and contains(text(),'GO TO BAG')]");

    public void switchToProductTab() {
        String parent = driver.getWindowHandle();
        for (String win : driver.getWindowHandles()) {
            if (!win.equals(parent)) {
                driver.switchTo().window(win);
            }
        }
    }
    
    public void selectSize() throws InterruptedException {
        
        driver.findElement(size).click();
    }

    public void addToBag() throws InterruptedException {

        driver.findElement(addToBag).click();
    }

 public void goToBag() {
    // Wait until the "GO TO BAG" link is present in DOM
    WebElement goToBagBtn = new WebDriverWait(driver, Duration.ofSeconds(30))
            .until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//a[contains(@class,'pdp-goToCart') and .//span[text()='GO TO BAG']]")
            ));

    // Scroll it into view in case of sticky header / overlay
    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", goToBagBtn);

    // JS click to bypass any overlay or sticky header
    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", goToBagBtn);

    // Wait until cart page URL is loaded
    new WebDriverWait(driver, Duration.ofSeconds(20))
            .until(ExpectedConditions.urlContains("/checkout/cart"));

    // Optional: small pause for stability
    try { Thread.sleep(1000); } catch (InterruptedException e) { e.printStackTrace(); }
}

    }

