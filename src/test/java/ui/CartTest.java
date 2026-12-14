package ui;

import base.BaseTest;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.ProductsPage;

public class CartTest extends BaseTest {

    @Test(groups = {"ui", "regression"}, priority = 4)
    public void verifyAddProductToCart() {
        ProductsPage productsPage = new HomePage(driver).goToProductsPage();
        productsPage.addFirstProductToCart();
        productsPage.clickViewCart();

        boolean isProductInCart = driver.findElement(By.cssSelector("#cart_info_table tbody tr")).isDisplayed();
        Assert.assertTrue(isProductInCart, "Məhsul səbətdə görünmədi!");
    }
}