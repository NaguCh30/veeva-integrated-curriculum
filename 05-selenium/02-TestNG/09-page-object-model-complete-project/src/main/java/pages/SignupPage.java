package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class SignupPage extends BasePage {

    public SignupPage(WebDriver driver) {
        super(driver);
    }

    private By formHeading = By.xpath("(//h2)[1]");

    private By maleRadio = By.id("id_gender1");
    private By femaleRadio = By.id("id_gender2");
    private By nameInput = By.id("name");
    private By emailInput = By.id("email");
    private By passwordInput = By.id("password");
    private By birthDaySelect = By.id("days");
    private By birthMonthSelect = By.id("months");
    private By birthYearSelect = By.id("years");

    private By addressFirstNameInput = By.id("first_name");
    private By addressLastNameInput = By.id("last_name");
    private By addressCompany = By.id("company");
    private By addressAddress1 = By.id("address1");
    private By addressAddress2 = By.id("address2");
    private By addressCountrySelect = By.id("country");
    private By addressState = By.id("state");
    private By addressCity = By.id("city");
    private By addressZipcode = By.id("zipcode");
    private By addressMobile = By.id("mobile_number");

    private By createAccountButton = By.xpath("//button[text() = 'Create Account']");

    private By createdMessage = By.xpath("//b[text()='Account Created!']");
    private By continueButton = By.xpath("//a[text()='Continue']");

    public boolean isSignupPageForm() {
        return waitForVisibility(formHeading)
                .isDisplayed();
    }

    public void fillForm(
            String gender, String name, String password, String day, String month, String year,
            String firstName, String lastName, String company, String address1, String address2, String country,
            String state, String city, String zipcode, String mobile
    ) {

        if (gender.toLowerCase() == "male") {
            click(maleRadio);
        } else {
            click(femaleRadio);
        }

        driver.findElement(nameInput).clear();
        type(nameInput, name);

//        driver.findElement(emailInput).clear();
//        driver.findElement(emailInput).sendKeys(email);

        driver.findElement(passwordInput).clear();
        type(passwordInput, password);

        Select daySelect = new Select(driver.findElement(birthDaySelect));
        daySelect.selectByVisibleText(day);

        Select monthSelect = new Select(driver.findElement(birthMonthSelect));
        monthSelect.selectByVisibleText(month);

        Select yearSelect = new Select(driver.findElement(birthYearSelect));
        yearSelect.selectByVisibleText(year);

        type(addressFirstNameInput, firstName);
        type(addressLastNameInput, lastName);
        type(addressCompany, company);
        type(addressAddress1, address1);
        type(addressAddress2, address2);

        Select countrySelect = new Select(driver.findElement(addressCountrySelect));
        countrySelect.selectByVisibleText(country);

        type(addressState, state);
        type(addressCity, city);
        type(addressZipcode, zipcode);
        type(addressMobile, mobile);
    }

    public void clickCreateAccount() {
        click(createAccountButton);

//        JavascriptExecutor je = (JavascriptExecutor) driver;
//        WebElement element = driver.findElement(createAccountButton);
//        je.executeScript("arguments[0].click()", element);
    }

    public boolean isAccountCreated() {
        return waitForVisibility(createdMessage)
                .isDisplayed();
    }

}
