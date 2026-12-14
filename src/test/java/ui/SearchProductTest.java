package ui;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class SearchProductTest extends BaseTest {

    @Test(groups = {"ui", "regression"}, priority = 5)
    public void verifySearchProduct() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.findElement(By.cssSelector("a[href='/products']")).click();
        if (!driver.getCurrentUrl().contains("/products")) {
            driver.get("https://automationexercise.com/products");
        }

        WebElement searchInput = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("search_product"))
        );
        searchInput.clear();
        searchInput.sendKeys("Top");

        driver.findElement(By.id("submit_search")).click();

        WebElement searchedTitle = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//h2[contains(text(),'Searched Products')]")
                )
        );
        Assert.assertTrue(searchedTitle.isDisplayed(), "'Searched Products' başlığı görünmədi!");

        List<WebElement> products = driver.findElements(By.cssSelector(".productinfo p"));
        Assert.assertFalse(products.isEmpty(), "Axtarışa uyğun heç bir məhsul tapılmadı!");
    }
}