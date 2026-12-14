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

public class LogoutTest extends BaseTest {

    @Test(groups = {"ui", "regression"}, priority = 6)
    public void verifyUserLogout() {
        String name = "LogoutUser";
        String email = TestDataUtil.generateUniqueEmail();

        SignupPage signupPage = new HomePage(driver)
                .goToLoginPage()
                .startSignup(name, email);

        signupPage.fillAccountDetails("Password123", "17", "May", "2005");
        signupPage.fillAddressDetails(
                "Logout",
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
        WebElement logoutLink = wait.until(
                ExpectedConditions.elementToBeClickable(By.cssSelector("a[href='/logout']"))
        );
        logoutLink.click();

        WebElement loginHeading = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//h2[contains(text(),'Login to your account')]")
                )
        );
        Assert.assertTrue(loginHeading.isDisplayed(), "Çıxışdan sonra Login səhifəsinə qayıdılmadı!");
    }
}