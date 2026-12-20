package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {

    public HomePage(WebDriver driver) {
        super(driver);
    }

    private By navbar = By.cssSelector(".navbar-nav");
    private By login = By.xpath("//a[@href='/login']");
    private By loggedInMessage = By.xpath("//li[contains(normalize-space(), 'Logged in as')]");
    private By products = By.xpath("//a[@href='/products']");
    private By cart = By.xpath("//a[@href='/view_cart']");


    public boolean isHomePageLoaded() {
        return waitForVisibility(navbar)
                .isDisplayed();
    }

    public LoginPage navigateToLogin() {
        click(login);
        return new LoginPage(driver);
    }

    public String getLoggedInMessage() {
        return waitForVisibility(loggedInMessage).getText();
    }

    public ProductsPage navigateToProductsPage() {
        click(products);
        return new ProductsPage(driver);
    }

    public CartPage navigateToCartPage() {
        click(cart);
        return new CartPage(driver);
    }
}
