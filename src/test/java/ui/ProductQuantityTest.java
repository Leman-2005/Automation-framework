package ui;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class ProductQuantityTest extends BaseTest {

    @Test(groups = {"ui", "regression"}, priority = 8)
    public void verifyProductQuantityInCart() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement viewProductLink = wait.until(
                ExpectedConditions.elementToBeClickable(By.cssSelector("a[href='/product_details/1']"))
        );
        viewProductLink.click();
        if (!driver.getCurrentUrl().contains("/product_details/1")) {
            driver.get("https://automationexercise.com/product_details/1");
        }

        WebElement quantityInput = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("quantity"))
        );
        quantityInput.clear();
        quantityInput.sendKeys("4");

        driver.findElement(By.cssSelector("button.cart")).click();

        WebElement viewCartLink = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//u[text()='View Cart']"))
        );
        viewCartLink.click();

        WebElement cartQuantityBtn = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#cart_info_table .cart_quantity button"))
        );
        Assert.assertEquals(
                cartQuantityBtn.getText().trim(),
                "4",
                "Səbətdə məhsulun sayı gözlənilən kimi 4 deyil!"
        );
    }
}