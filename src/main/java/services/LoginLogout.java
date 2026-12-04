package services;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginLogout extends BasePage {
    private final By userNameId = By.id("username");
    private final By passwordId = By.id("password");
    private final By submitBtnId  = By.id("login-btn");
    private final By logoutBtnId = By.id("logout-link");

    public LoginLogout(WebDriver driver) {
        super(driver);
    }

    public LoginLogout open() {
        driver.get("http:localhost:5000/login");
        return this;
    }

    public void fillLoginForm(String userName, String password) {
        WebElement userNameElement = driver.findElement(userNameId);
        WebElement passwordElement = driver.findElement(passwordId);
        WebElement submitBtnElement = driver.findElement(submitBtnId);

        userNameElement.clear();
        userNameElement.click();
        userNameElement.sendKeys(userName);

        passwordElement.clear();
        passwordElement.clear();
        passwordElement.sendKeys(password);

        submitBtnElement.click();
    }

    public void logout() {
        WebElement logout = driver.findElement(logoutBtnId);
        logout.click();
    }
}