package com.example.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BaseTest {

    protected WebDriver driver;

    public void launchApp() throws InterruptedException {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.myntra.com/");
        Thread.sleep(5000);
    }

    public void closeApp() throws InterruptedException {
        Thread.sleep(9000);
        driver.quit();
    }
}
