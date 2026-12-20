package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;
import utilities.ExtentManager;

public class LoginTest extends BaseTest {

    LoginPage loginPage;
    HomePage homePage;

    @Test
    public void login() {
        homePage = new HomePage(driver);
        homePage.navigateToLogin();

        loginPage = new LoginPage(driver);
        Assert.assertTrue(loginPage.isLoginPageDisplayed());
        ExtentManager.getExtentTest()
                .info("Login page displayed!");

        loginPage.login("nagu30@gmail.com", "password123");
        ExtentManager.getExtentTest()
                .info("Email: nagu30@gmail.com");
        ExtentManager.getExtentTest()
                .info("Password: password123");

        Assert.assertTrue(
                homePage.getLoggedInMessage().contains("Nagu Chavala"),
                "Login failed!"
        );
        ExtentManager.getExtentTest()
                .info("Login Success!");
        ExtentManager.getExtentTest()
                .pass("Test Passed!");
    }

    @Test
    public void invalidLogin() {
        homePage = new HomePage(driver);
        loginPage = homePage.navigateToLogin();

        Assert.assertTrue(
                loginPage.isLoginPageDisplayed(),
                "Login page is not displayed!"
        );
        ExtentManager.getExtentTest()
                .info("Login Page displayed!");

        loginPage.login("nagu30@gmail.com", "invalid password");
        ExtentManager.getExtentTest()
                .info("Email: nagu30@gmail.com");
        ExtentManager.getExtentTest()
                .info("Password: invalid password");

        Assert.assertTrue(
                loginPage.isErrorMessageDisplayed(),
                "Error Message not displayed!"
        );
        ExtentManager.getExtentTest()
                .info("Login Failed!");
        ExtentManager.getExtentTest()
                .pass("Test Passed!");
    }
}
