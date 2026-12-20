package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {


    public LoginPage(WebDriver driver) {
        super(driver);
    }

    private By loginHeading = By.xpath("//h2[text()='Login to your account']");
    private By loginEmail = By.xpath("//div[@class='login-form']//input[@name='email']");
    private By loginPassword = By.xpath("//div[@class='login-form']//input[@name='password']");
    private By loginButton = By.xpath("//div[@class='login-form']//button");

    private By signupHeading = By.xpath("//h2[text()='New User Signup!']");
    private By signupName = By.xpath("//div[@class='signup-form']//input[@name='name']");
    private By signupEmail = By.xpath("//div[@class='signup-form']//input[@name='email']");
    private By signupButton = By.xpath("//div[@class='signup-form']//button");

    private By errorMessage = By.xpath("//p[text()='Your email or password is incorrect!']");

    public boolean isLoginPageDisplayed() {
        return waitForVisibility(loginHeading)
                .isDisplayed();
    }

    public void login(String email, String password) {
        type(loginEmail, email);
        type(loginPassword, password);
        click(loginButton);
    }

    public SignupPage signup(String name, String email) {
        type(signupName, name);
        type(signupEmail, email);
        click(signupButton);

        return new SignupPage(driver);
    }

    public boolean isErrorMessageDisplayed() {
        return waitForVisibility(errorMessage)
                .isDisplayed();
    }
}
