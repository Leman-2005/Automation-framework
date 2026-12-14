package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductsPage extends BasePage {
    private final By firstProductAddToCart = By.cssSelector("(//a[contains(text(),'Add to cart')])[1]");
    private final By viewCartLink = By.cssSelector("u");

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    public void addFirstProductToCart() {
        By firstAddBtn = By.xpath("(//a[contains(@class,'add-to-cart')])[1]");
        click(firstAddBtn);
    }

    public void clickViewCart() {
        By viewCart = By.xpath("//u[text()='View Cart']");
        click(viewCart);
    }
}