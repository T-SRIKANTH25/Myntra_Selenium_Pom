package com.example;

import com.example.base.BaseTest;
import com.example.pages.*;

import org.testng.annotations.*;

public class AppTest extends BaseTest {

    Search search;
    Product product;
    ProductDetails productDetails;
    Cart cart;

    @BeforeMethod
    public void setup() throws InterruptedException {
        launchApp();

        search = new Search(driver);
        product = new Product(driver);
        productDetails = new ProductDetails(driver);
        cart = new Cart(driver);
    }

    @Test
    public void myntraFlowTest() throws InterruptedException {

        search.searchShirt();
         Thread.sleep(3000);
        product.scrollAndClick7thProduct();
         Thread.sleep(3000);
        productDetails.switchToProductTab();
        Thread.sleep(3000);
        productDetails.selectSize();
         Thread.sleep(3000);
        productDetails.addToBag();
         Thread.sleep(3000);
        productDetails.goToBag();
         Thread.sleep(3000);
        cart.clickRemove();
        Thread.sleep(3000);
        cart.confirmRemove();
    }

    @AfterMethod
    public void tearDown() throws InterruptedException {
        closeApp();
    }
}
