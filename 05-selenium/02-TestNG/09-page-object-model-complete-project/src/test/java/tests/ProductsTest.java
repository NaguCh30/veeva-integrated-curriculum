package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;
import pages.ProductDetailsPage;
import pages.ProductsPage;
import utilities.ExtentManager;

public class ProductsTest extends BaseTest {

    HomePage homePage;
    LoginPage loginPage;
    ProductsPage productsPage;
    ProductDetailsPage productDetailsPage;

    @BeforeMethod
    public void loginAndNavigateToCart() {

        homePage = new HomePage(driver);
        Assert.assertTrue(homePage.isHomePageLoaded());
        ExtentManager.getExtentTest()
                .info("Home page loaded successfully!");

        loginPage = homePage.navigateToLogin();
        Assert.assertTrue(loginPage.isLoginPageDisplayed());
        ExtentManager.getExtentTest()
                .info("Login page loaded successfully!");

        loginPage.login("nagu30@gmail.com", "password123");
        Assert.assertTrue(
                homePage.getLoggedInMessage().contains("Nagu Chavala")
        );
        ExtentManager.getExtentTest()
                .info("Logged in successfully!");

        productsPage = homePage.navigateToProductsPage();
        Assert.assertTrue(
                productsPage.isProductsPageDisplayed(),
                "Products Page Not Opened!"
        );
        ExtentManager.getExtentTest()
                .info("Products page loaded successfully!");
    }

    @Test
    public void testAddToCart() {

        Assert.assertTrue(
                productsPage.isProductAvailable("Blue Top")
        );
        String blueTop = productsPage.getProductFullName("Blue Top");
        productsPage.addProductToCart(blueTop);
        System.out.println("Product added to the cart");
        ExtentManager.getExtentTest()
                .info("Product added to cart: " + blueTop);

        Assert.assertTrue(
                productsPage.isProductAvailable("Madame Top For Women")
        );
        String topForWomen = productsPage.getProductFullName("Madame Top For Women");
        productsPage.addProductToCart(topForWomen);
        System.out.println("Product added to the cart");
        ExtentManager.getExtentTest()
                .info("Product added to cart: " + topForWomen);
    }

    @Test
    public void testProductDetails() {

        productDetailsPage = productsPage.navigateToViewProduct(
                productsPage.getProductFullName("Blue Top")
        );
        Assert.assertTrue(
                productDetailsPage.isProductDetailsOpened(),
                "Product Details Page Not Opened!"
        );
        ExtentManager.getExtentTest()
                .info("Product details page loaded successfully!");

        String productName = productDetailsPage.getProductName();
        String productCategory = productDetailsPage.getProductCategory();
        int productPrice = productDetailsPage.getProductPrice();
        int productQuantity = productDetailsPage.getQuantity();
        boolean productAvailability = productDetailsPage.isProductAvailable();
        String productCondition = productDetailsPage.getProductCondition();

        System.out.println("Product Name: " + productName);
        System.out.println("Product Category: " + productCategory);
        System.out.println("Product Price: " + productPrice);
        System.out.println("Product Quantity: " + productQuantity);
        System.out.println("Product Available: " + ((productAvailability) ? "Yes" : "No"));
        System.out.println("Product Condittion: " + productCondition);

        ExtentManager.getExtentTest()
                .info("Product Name: " + productName);

        ExtentManager.getExtentTest()
                .info("Product Category: " + productCategory);

        ExtentManager.getExtentTest()
                .info("Product Price: " + productPrice);

        ExtentManager.getExtentTest()
                .info("Product Quantity: " + productQuantity);

        ExtentManager.getExtentTest()
                .info("Product Available: " + ((productAvailability) ? "Yes" : "No"));

        ExtentManager.getExtentTest()
                .info("Product Condittion: " + productCondition);
    }

}
