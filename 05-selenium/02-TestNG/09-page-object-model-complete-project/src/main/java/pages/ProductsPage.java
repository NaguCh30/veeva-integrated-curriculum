package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ProductsPage extends BasePage {

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    private By productsHeading = By.xpath("//h2[text()='All Products']");
    private By searchInput = By.id("search_product");
    private By searchButton = By.id("submit_search");
    private By continueShoppingButton = By.xpath("//button[text()='Continue Shopping']");

    public boolean isProductsPageDisplayed() {
        return waitForVisibility(productsHeading)
                .isDisplayed();
    }

    public void searchProduct(String productName) {
        type(searchInput, productName);
        click(searchButton);
    }


    public String getProductFullName(String productName) {
        return getText(By.xpath(
                "//div[contains(@class, 'productinfo')]/p[contains(normalize-space(), '"
                        + productName
                        + "')]"
        ));
    }

    public boolean isProductAvailable(String productName) {
        return !driver.findElements(getProductContainer(productName)).isEmpty();
    }

    public int getProductPrice(String productName) {
        WebElement product = waitForVisibility(getProductContainer(productName));
        String price = getText(By.xpath("By.xpath('.//h2')")).split(" ")[1];
        return Integer.parseInt(price);
    }

    public void addProductToCart(String productName) {
        WebElement product = waitForVisibility(getProductContainer(productName));
        product.findElement(By.xpath(".//a[contains(., 'Add to cart')]")).click();
    }

    public void clickContinueShopping() {
        waitForVisibility(continueShoppingButton)
                .click();
    }

    public ProductDetailsPage navigateToViewProduct(String productName) {
        WebElement product = waitForVisibility(getProductContainer(productName));
        product.findElement(By.xpath(".//a[text()='View Product']")).click();
        return new ProductDetailsPage(driver);
    }

    private By getProductContainer(String productName) {
        return By.xpath(
                "//div[contains(@class, 'productinfo')]/p[normalize-space()='"
                +productName
                +"']/ancestor::div[@class='product-image-wrapper']"
        );

//        //div[contains(@class, 'productinfo')]/p[normalize-space()='Blue Top']/ancestor::div[@class='product-image-wrapper']
    }
}
