package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {
    private final By signupLoginLink = By.cssSelector("a[href='/login']");
    private final By loggedInText = By.xpath("//a[contains(text(),'Logged in as')]");
    private final By productsLink = By.cssSelector("a[href='/products']");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public LoginPage goToLoginPage() {
        click(signupLoginLink);
        return new LoginPage(driver);
    }

    public String getLoggedInText(){
        return getText(loggedInText);
    }

    public ProductsPage goToProductsPage() {
        click(productsLink);
        if (!driver.getCurrentUrl().contains("/products")) {
            driver.get("https://automationexercise.com/products");
        }
        return new ProductsPage(driver);
    }

}