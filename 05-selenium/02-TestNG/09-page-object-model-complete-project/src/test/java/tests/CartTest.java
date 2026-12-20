package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.HomePage;
import pages.LoginPage;
import pages.ProductsPage;
import utilities.ExtentManager;

public class CartTest extends BaseTest {

    HomePage homePage;
    LoginPage loginPage;
    ProductsPage productsPage;
    CartPage cartPage;

    @BeforeMethod
    public void loginAndNavigateToProducts() {

        homePage = new HomePage(driver);
        Assert.assertTrue(homePage.isHomePageLoaded());
        ExtentManager.getExtentTest()
                .info("Navigated to the Home Page");

        loginPage = homePage.navigateToLogin();
        ExtentManager.getExtentTest()
                .info("Verifying login page is displayed!");
        Assert.assertTrue(
                loginPage.isLoginPageDisplayed(),
                "Login Page not displayed!"
        );
        ExtentManager.getExtentTest()
                .info("Opened login page and logged in successfully!");


        loginPage.login("nagu30@gmail.com", "password123");
        Assert.assertTrue(
                homePage.getLoggedInMessage().contains("Nagu Chavala"),
                "Login Failed!"
        );
        ExtentManager.getExtentTest()
                .info("Logged In");

        productsPage = homePage.navigateToProductsPage();
        Assert.assertTrue(
                productsPage.isProductsPageDisplayed(),
                "Products page not displayed!"
        );
        ExtentManager.getExtentTest()
                .info("Products Page Displayed.");
    }

    @Test
    public void testCartItems() {

        String blueTop = "Blue Top";
        String topForWomen = "Madame Top For Women";

        String fullName1 = productsPage.getProductFullName(blueTop);
        String fullName2 = productsPage.getProductFullName(topForWomen);

        cartPage = homePage.navigateToCartPage();
        Assert.assertTrue(
                cartPage.isCartPageLoaded(),
                "Cart Page Not Loaded!"
        );
        ExtentManager.getExtentTest()
                .info("Cart Page Loaded!");

        Assert.assertTrue(
                cartPage.containsProduct(fullName1),
                "Cart page does not contains item" + fullName1
        );
        System.out.println("Cart page contains: " + fullName1);
        ExtentManager.getExtentTest()
                .pass("Cart Page contains: " + fullName1);

        Assert.assertTrue(
                cartPage.containsProduct(fullName2),
                "Cart page does not contains item" + fullName2
        );
        System.out.println("Cart Page contains: " + fullName2);
        ExtentManager.getExtentTest()
                .pass("Cart Page contains: " + fullName2);
    }
}
