package services;

import base.BasePage;
import config.Config;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage extends BasePage {
    private final By userNameId = By.id("username");
    private final By passwordId = By.id("password");
    private final By submitBtnId  = By.id("login-btn");
    private final By errorMSG = By.id("login-error");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public LoginPage open() {
        driver.get(Config.baseURL + "/login");
        return this;
    }

    public void enterUserName(String value) {
        WebElement userNameElement = driver.findElement(userNameId);

        userNameElement.sendKeys(value);
    }

    public void enterPassword(String password) {
        WebElement passwordElement = driver.findElement(passwordId);
        passwordElement.clear();
        passwordElement.click();
        passwordElement.sendKeys(password);
    }

    public void submitForm() {
        WebElement submitBtnElement = driver.findElement(submitBtnId);
        submitBtnElement.click();
    }

    public Dashboard fillLoginFormPass(String userName, String password) {
        enterUserName(userName);
        enterPassword(password);
        submitForm();

        return new Dashboard(driver);
    }

    public LoginPage fillLoginFormFail(String userName, String password) {
        enterUserName(userName);
        enterPassword(password);
        submitForm();

        return this;
    }

    public boolean isErrorDisplayed() {
        WebElement message = driver.findElement(errorMSG);
        return message.isDisplayed();
    }

    public String getErrorMessage() {
        return getText(errorMSG);
    }
}