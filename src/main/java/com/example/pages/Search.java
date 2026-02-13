package com.example.pages;

import org.openqa.selenium.*;

public class Search {

    WebDriver driver;

    public Search(WebDriver driver) {
        this.driver = driver;
    }

    By searchBar = By.className("desktop-searchBar");

    public void searchShirt() throws InterruptedException {
        driver.findElement(searchBar).click();
        driver.findElement(searchBar).sendKeys("shirt");
        Thread.sleep(2000);
        driver.findElement(searchBar).sendKeys(Keys.ENTER);
       
    }
 
}
