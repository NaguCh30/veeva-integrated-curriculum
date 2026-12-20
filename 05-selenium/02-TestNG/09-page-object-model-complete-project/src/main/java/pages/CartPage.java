package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage extends BasePage {

    public CartPage(WebDriver driver) {
        super(driver);
    }

    private By shoppingCart = By.xpath("//div[@class='breadcrumbs']//li[@class='active']");

    public boolean isCartPageLoaded() {

        return waitForVisibility(shoppingCart)
                .getText()
                .contains("Shopping Cart");
    }

    public boolean containsProduct(String productName) {

        return waitForVisibility(getProductPath(productName))
                .isDisplayed();
    }

    private By getProductPath(String productName) {
        return By.xpath(
                "//tbody//a[contains(text(), '"
                + productName
                + "')]"
        );

//        //tbody//a[contains(text(), 'Blue Top')]
    }
}
