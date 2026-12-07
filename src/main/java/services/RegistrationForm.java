package services;

import base.BasePage;
import config.Config;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import utils.classes.RegistrationData;
import utils.enums.Country;
import utils.enums.Gender;
import utils.enums.Hobby;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class RegistrationForm extends BasePage {
    private static final By F_NAME = By.id("first_name");
    private static final By L_NAME = By.id("last_name");
    private static final By EMAIL = By.id("email");
    private static final By PASS = By.id("password");
    private static final By C_PASS = By.id("confirm_password");
    private static final By COUNTRY = By.id("country");
    private static final By DOB = By.id("dob");
    private static final By BIO = By.id("bio");
    private static final By TERMS = By.id("terms");
    private static final By SUBMIT = By.id("submit-btn");
    private static final By RESET = By.id("reset-btn");
    private static final By ERROR = By.cssSelector(".error");
    private static final By SUCCESS_MESSAGE = By.id("success-message");
    private static final By SUMMARY = By.id("summary");


    public RegistrationForm(WebDriver driver) {
        super(driver);
    }

    public RegistrationForm open() {
        driver.get(Config.baseURL + "/form");
        wait.until(ExpectedConditions.visibilityOfElementLocated(F_NAME));
        return this;
    }

    public RegistrationForm fillFirstName(String firstName) {
        WebElement fName = driver.findElement(F_NAME);
        fName.clear();
        fName.click();
        fName.sendKeys(firstName);
        return this;
    }

    public RegistrationForm fillLastName(String lastName) {
        WebElement lName = driver.findElement(L_NAME);
        lName.clear();
        lName.click();
        lName.sendKeys(lastName);
        return this;
    }

    public RegistrationForm fillEmail(String emailId) {
        WebElement email = driver.findElement(EMAIL);
        email.clear();
        email.click();
        email.sendKeys(emailId);
        return this;
    }

    public RegistrationForm fillPassword(String password) {
        WebElement pass = driver.findElement(PASS);
        pass.clear();
        pass.click();
        pass.sendKeys(password);
        return this;
    }

    public RegistrationForm fillCPassword(String cPassword) {
        WebElement cPass = driver.findElement(C_PASS);
        cPass.clear();
        cPass.click();
        cPass.sendKeys(cPassword);
        return this;
    }

    public RegistrationForm fillGender(Gender gender) {
       driver.findElement(By.id(gender.getId())).click();
       return this;
    }

    public RegistrationForm fillCountry(Country country) {
        new Select(driver.findElement(COUNTRY)).selectByVisibleText(country.getLabel());
        return this;
    }

    public RegistrationForm fillDOB(String dob) {
        WebElement date = driver.findElement(DOB);
        ((JavascriptExecutor) driver).executeScript("arguments[0].value = arguments[1];", date, dob);
        return this;
    }

    public RegistrationForm fillHobbies(List<Hobby> hobbies) {
        for(Hobby hobby: hobbies) {
            driver.findElement(By.id(hobby.getId())).click();
        }

        return this;
    }

    public RegistrationForm fillBio(String bio) {
        WebElement bioElement = driver.findElement(BIO);
        bioElement.click();
        bioElement.sendKeys(bio);
        return this;
    }

    public RegistrationForm acceptTerms() {
        driver.findElement(TERMS).click();
        return this;
    }

    public RegistrationForm submitForm() {
        driver.findElement(SUBMIT).click();
        return this;
    }

    public RegistrationForm resetForm() {
        driver.findElement(RESET).click();
        return this;
    }

    public RegistrationForm fillForm(RegistrationData d) {
        return fillFirstName(d.firstName())
                .fillLastName(d.lastName())
                .fillEmail(d.email())
                .fillPassword(d.password())
                .fillCPassword(d.confirmPassword())
                .fillGender(d.gender())
                .fillCountry(d.country())
                .fillDOB(d.dob())
                .fillHobbies(d.hobbies())
                .fillBio(d.bio());
    }

//    public RegistrationForm fillFormFail(RegistrationData d) {
//        return fillFirstName(d.firstName())
//            .fillLastName(d.lastName())
//            .fillEmail(d.email())
//            .fillPassword(d.password())
//            .fillCPassword(d.confirmPassword())
//            .fillGender(d.gender())
//            .fillCountry(d.country())
//            .fillDOB(d.dob())
//            .fillHobbies(d.hobbies())
//            .fillBio(d.bio());
//    }

    public RegistrationForm register(RegistrationData d) {
        return fillForm(d).acceptTerms().submitForm();
    }

    private void waitForResult() {
        wait.until(driver -> isSuccessDisplayed() || !getFieldErrors().isEmpty());
    }

    public boolean isSuccessDisplayed() {
        return isDisplayed(SUCCESS_MESSAGE);
    }

    public String getSuccessMessage() {
        return getText(SUCCESS_MESSAGE);
    }

    public boolean isSummaryDisplayed() {
        return isDisplayed(SUMMARY);
    }

    public String getSubmittedValue(String key) {
        return getText(By.id("out-" + key));
    }

    public Map<String, String> getFieldErrors() {
        Map<String, String> errors = new LinkedHashMap<>();

        for(WebElement el: driver.findElements(ERROR)) {
            String text = el.getText().trim();

            if (!text.isEmpty()) {
                errors.put(el.getAttribute("id").replace("err-", ""), text);
            }
        }

        System.out.println(errors);

        return errors;
    }
}
