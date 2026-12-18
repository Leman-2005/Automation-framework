package ui;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;
import pages.SignupPage;
import utils.TestDataUtil;

public class LoginTest extends BaseTest {

    @DataProvider(name = "invalidLoginData")
    public Object[][] invalidLoginData() {
        return new Object[][]{
                {"wrong@test.com", "12345"},
                {"user@example.com", "badpass"},
                {"qa13@test.com", "000000"}
        };
    }

    @Test(dataProvider = "invalidLoginData", groups = {"ui", "regression"}, priority = 1)
    public void verifyLoginWithInvalidCredentials(String email, String password) {
        LoginPage loginPage = new HomePage(driver).goToLoginPage();
        loginPage.loginWithInvalidData(email, password);

        String actualError = loginPage.getErrorMessage();
        Assert.assertEquals(
                actualError,
                "Your email or password is incorrect!",
                "Yanlış login zamanı gözlənilən xəta mesajı görünmədi!"
        );
    }

    @Test(groups = {"ui", "smoke"}, priority = 3)
    public void verifyLoginWithValidCredentials() {
        String name = "LoginUser";
        String email = TestDataUtil.generateUniqueEmail();
        String password = "Password123";

        SignupPage signupPage = new HomePage(driver)
                .goToLoginPage()
                .startSignup(name, email);

        signupPage.fillAccountDetails(password, "17", "May", "2005");
        signupPage.fillAddressDetails(
                "Login",
                "User",
                "Nizami street 10",
                "Canada",
                "Ontario",
                "Toronto",
                "M5H 2N2",
                "+14165550199"
        );
        signupPage.clickContinue();

        driver.manage().deleteAllCookies();
        driver.get("https://automationexercise.com/");

        HomePage homePage = new HomePage(driver)
                .goToLoginPage()
                .loginWithValidData(email, password);

        Assert.assertTrue(
                homePage.getLoggedInText().contains("Logged in as " + name),
                "Düzgün məlumatla girişdən sonra 'Logged in as <ad>' mətni görünmədi!"
        );
    }
}