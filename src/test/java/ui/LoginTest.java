package ui;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test(groups = {"ui", "smoke"}, priority = 1)
    public void verifyLoginWithInvalidCredentials() {
        LoginPage loginPage = new HomePage(driver).goToLoginPage();
        loginPage.loginWithInvalidData("wrong@test.com", "12345");

        String actualError = loginPage.getErrorMessage();
        Assert.assertEquals(
                actualError,
                "Your email or password is incorrect!",
                "Yanlış login zamanı gözlənilən xəta mesajı görünmədi!"
        );
    }

}