package ui;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.SignupPage;
import utils.TestDataUtil;

import java.time.Duration;

public class ExistingEmailRegisterTest extends BaseTest {

    @Test(groups = {"ui", "regression"}, priority = 7)
    public void verifyRegisterWithExistingEmail() {
        String name = "ExistingUser";
        String email = TestDataUtil.generateUniqueEmail();

        SignupPage signupPage = new HomePage(driver)
                .goToLoginPage()
                .startSignup(name, email);

        signupPage.fillAccountDetails("Password123", "17", "May", "2005");
        signupPage.fillAddressDetails(
                "Existing",
                "User",
                "Nizami street 10",
                "Canada",
                "Ontario",
                "Toronto",
                "M5H 2N2",
                "+14165550199"
        );
        signupPage.clickContinue();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("a[href='/logout']"))).click();

        driver.findElement(By.cssSelector("input[data-qa='signup-name']")).sendKeys("AnotherName");
        driver.findElement(By.cssSelector("input[data-qa='signup-email']")).sendKeys(email);
        driver.findElement(By.cssSelector("button[data-qa='signup-button']")).click();

        WebElement errorMsg = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//p[contains(text(),'Email Address already exist!')]")
                )
        );
        Assert.assertTrue(errorMsg.isDisplayed(), "'Email Address already exist!' xətası görünmədi!");
    }
}