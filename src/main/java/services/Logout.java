package services;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Logout extends BasePage {
    private final String logoutElement = "logout-link";

    public Logout(WebDriver driver) {
        super(driver);
    }

    public void logout() {
        driver.findElement(By.id(logoutElement)).click();
    }
}
