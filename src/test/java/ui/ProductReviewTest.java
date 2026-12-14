package ui;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.TestDataUtil;

import java.time.Duration;

public class ProductReviewTest extends BaseTest {

    @Test(groups = {"ui", "regression"}, priority = 9)
    public void verifyAddReviewOnProduct() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement viewProductLink = wait.until(
                ExpectedConditions.elementToBeClickable(By.cssSelector("a[href='/product_details/1']"))
        );
        viewProductLink.click();
        if (!driver.getCurrentUrl().contains("/product_details/1")) {
            driver.get("https://automationexercise.com/product_details/1");
        }

        WebElement nameInput = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("name"))
        );
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", nameInput);

        nameInput.clear();
        nameInput.sendKeys("Leman");

        WebElement emailInput = driver.findElement(By.id("email"));
        emailInput.clear();
        emailInput.sendKeys(TestDataUtil.generateUniqueEmail());

        WebElement reviewInput = driver.findElement(By.id("review"));
        reviewInput.clear();
        reviewInput.sendKeys("Great quality product, very satisfied!");

        WebElement submitBtn = driver.findElement(By.id("button-review"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", submitBtn);
        submitBtn.click();

        WebElement successMsg = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//span[contains(text(),'Thank you for your review.')]")
                )
        );
        Assert.assertTrue(successMsg.isDisplayed(), "Rəy göndərildikdən sonra təsdiq mesajı görünmədi!");
    }
}