package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductDetailsPage extends BasePage {

    public ProductDetailsPage(WebDriver driver) {
        super(driver);
    }

    private By quantity = By.id("quantity");
    private By productName = By.xpath("//div[@class='product-information']//h2");
    private By productCategory = By.xpath("//div[@class='product-information']//p[1]");
    private By productPrice = By.xpath("(//div[@class='product-information']//span)[2]");
    private By productAvailable = By.xpath("//div[@class='product-information']//p[2]");
    private By productCondition = By.xpath("//div[@class='product-information']//p[3]");
    private By addToCartButton = By.xpath("//button[normalize-space()='Add to cart']");
    private By name = By.id("name");
    private By email = By.id("email");
    private By review = By.id("review");
    private By submitReview = By.id("button-review");

    public boolean isProductDetailsOpened() {
        return waitForVisibility(quantity)
                .isDisplayed();
    }

    public String getProductName() {
        return getText(productName);
    }

    public String getProductCategory() {
        return getText(productCategory);
    }

    public int getProductPrice() {
        String price = getText(productPrice);
        return Integer.parseInt(price.split(" ")[1]);
    }

    public boolean isProductAvailable() {
        return getText(productAvailable)
                .contains("In Stock");
    }

    public String getProductCondition() {
        return getText(productCondition);
    }

    public void clickAddToCart() {
        driver.findElement(addToCartButton).click();
    }

    public int getQuantity() {
        return Integer.parseInt(getAttribute(quantity, "value"));
    }

    public void enterName(String name) {
        type(this.name, name);
    }

    public void enterEmail(String email) {
        type(this.email, email);
    }

    public void enterReview(String review) {
        type(this.review, review);
    }

    public void clickSubmitReview() {
        click(submitReview);
    }
}
