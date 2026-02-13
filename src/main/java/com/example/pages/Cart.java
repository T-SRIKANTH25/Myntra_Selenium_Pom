package com.example.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Cart {

    WebDriver driver;
    WebDriverWait wait;

    public Cart(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

  // Click REMOVE button in cart
public void clickRemove() {
    // Wait until cart REMOVE button is clickable
    WebElement removeBtn = wait.until(
            ExpectedConditions.elementToBeClickable(
                    By.cssSelector("button.inlinebuttonV2-base-actionButton.bulkActionStrip-desktopBulkRemove")
            )
    );
    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", removeBtn);

}

// Confirm REMOVE from popup
public void confirmRemove() {
    // Wait for modal to appear
    WebElement modal = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector("div.confirmOrCancelModal-buttonClass")
            )
    );

    // Click the REMOVE button inside the modal
    WebElement confirmBtn = modal.findElement(By.cssSelector("button.inlinebuttonV2-base-actionButton"));
    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", confirmBtn);

    // Wait until modal disappears
    wait.until(ExpectedConditions.invisibilityOf(modal));
}

}
