package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class SignupPage extends BasePage {
    private final By titleMrRadio = By.id("id_gender1");
    private final By passwordInput = By.id("password");
    private final By daysDropdown = By.id("days");
    private final By monthsDropdown = By.id("months");
    private final By yearsDropdown = By.id("years");
    private final By firstNameInput = By.id("first_name");
    private final By lastNameInput = By.id("last_name");
    private final By addressInput = By.id("address1");
    private final By countryDropdown = By.id("country");
    private final By stateInput = By.id("state");
    private final By cityInput = By.id("city");
    private final By zipcodeInput = By.id("zipcode");
    private final By mobileNumberInput = By.id("mobile_number");
    private final By createAccountButton = By.cssSelector("button[data-qa='create-account']");
    private final By accountCreatedHeading = By.cssSelector("h2[data-qa='account-created']");
    private final By continueButton = By.cssSelector("a[data-qa='continue-button']");

    public SignupPage(WebDriver driver) {
        super(driver);
    }

    public void fillAccountDetails(String password, String day, String month, String year) {
        click(titleMrRadio);
        type(passwordInput, password);
        new Select(waitForVisible(daysDropdown)).selectByVisibleText(day);
        new Select(waitForVisible(monthsDropdown)).selectByVisibleText(month);
        new Select(waitForVisible(yearsDropdown)).selectByVisibleText(year);
    }

    public void fillAddressDetails(
            String firstName,
            String lastName,
            String address,
            String country,
            String state,
            String city,
            String zipcode,
            String mobileNumber
    ) {
        type(firstNameInput, firstName);
        type(lastNameInput, lastName);
        type(addressInput, address);
        new Select(waitForVisible(countryDropdown)).selectByVisibleText(country);
        type(stateInput, state);
        type(cityInput, city);
        type(zipcodeInput, zipcode);
        type(mobileNumberInput, mobileNumber);
        click(createAccountButton);
    }

    public String getAccountCreatedText() {
        return getText(accountCreatedHeading);
    }

    public HomePage clickContinue() {
        click(continueButton);
        if (!driver.getCurrentUrl().equals("https://automationexercise.com/")) {
            driver.get("https://automationexercise.com/");
        }
        return new HomePage(driver);
    }
}