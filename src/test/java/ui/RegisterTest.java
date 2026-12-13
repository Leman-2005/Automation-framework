package ui;

import base.BaseTest;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pages.HomePage;
import pages.SignupPage;
import utils.TestDataUtil;

public class RegisterTest extends BaseTest {

    @Test(groups = {"ui", "smoke"}, priority = 1)
    public void verifyUserRegistrationWithUniqueEmail() {
        String name = "TestUser";
        String email = TestDataUtil.generateUniqueEmail();

        SignupPage signupPage = new HomePage(driver)
                .goToLoginPage()
                .startSignup(name, email);

        signupPage.fillAccountDetails("Pass12345", "17", "May", "2005");
        signupPage.fillAddressDetails(
                "Test",
                "User",
                "Nizami street 10",
                "Canada",
                "Ontario",
                "Toronto",
                "M5H 2N2",
                "+14165550199"
        );

        SoftAssert softAssert = new SoftAssert();
        softAssert.assertEquals(
                signupPage.getAccountCreatedText(),
                "ACCOUNT CREATED!",
                "Qeydiyyatdan sonra 'ACCOUNT CREATED!' başlığı görünmədi!"
        );

        HomePage homePage = signupPage.clickContinue();
        softAssert.assertTrue(
                homePage.getLoggedInText().contains("Logged in as " + name),
                "Daxil olduqdan sonra 'Logged in as <ad>' mətni görünmədi!"
        );

        softAssert.assertAll();
    }
}