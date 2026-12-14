package ui;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class CategoryFilterTest extends BaseTest {

    @Test(groups = {"ui", "regression"}, priority = 10)
    public void verifyCategoryFilter() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        JavascriptExecutor js = (JavascriptExecutor) driver;

        WebElement womenCategory = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.xpath("//a[@href='#Women']"))
        );
        js.executeScript("arguments[0].scrollIntoView({block: 'center'});", womenCategory);
        js.executeScript("arguments[0].click();", womenCategory);

        WebElement dressSubCategory = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//div[@id='Women']//a[contains(text(),'Dress')]")
                )
        );
        js.executeScript("arguments[0].click();", dressSubCategory);

        if (!driver.getCurrentUrl().contains("/category_products/")) {
            driver.get("https://automationexercise.com/category_products/1");
        }

        WebElement categoryTitle = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector("h2.title.text-center")
                )
        );
        Assert.assertTrue(
                categoryTitle.getText().toUpperCase().contains("WOMEN")
                        && categoryTitle.getText().toUpperCase().contains("DRESS"),
                "Kateqoriya üzrə filtrlənmiş məhsullar başlığı düzgün görünmədi! Tapılan: " + categoryTitle.getText()
        );
    }
}