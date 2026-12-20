package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;
import pages.SignupPage;
import utilities.ExtentManager;

public class SignupTest extends BaseTest {
    HomePage homePage;
    LoginPage loginPage;
    SignupPage signupPage;

    @Test
    public void signup() {

        homePage = new HomePage(driver);
        Assert.assertTrue(homePage.isHomePageLoaded());
        ExtentManager.getExtentTest()
                .info("Home page loaded successfully!");

        loginPage = homePage.navigateToLogin();
        ExtentManager.getExtentTest()
                .info("Signup page loaded successfully!");

        signupPage = loginPage.signup("Nagu", "nagu30@gmail.com");
        Assert.assertTrue(signupPage.isSignupPageForm(), "Signup Form not displayed!");
        ExtentManager.getExtentTest()
                .info("Signup Form displayed successfully!");

        signupPage.fillForm(
                "male",
                "Nagu Chavala",
                "password123",
                "30",
                "August",
                "2006",
                "Nagu",
                "Chavala",
                "Veeva Systems",
                "Hyderabad",
                "TG",
                "India",
                "TG",
                "Hyderabad",
                "Mycode",
                "9876543210"
        );

        signupPage.clickCreateAccount();

        Assert.assertTrue(
                signupPage.isAccountCreated(),
                "Account creation failed!"
        );
        ExtentManager.getExtentTest()
                .pass("Account created successfully!");
    }

}
