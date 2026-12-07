package services;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Dashboard extends BasePage {
    private final By message = By.id("welcome-msg");

    public Dashboard (WebDriver driver) {
        super(driver);
    }

    public boolean isLoaded() {
        return isDisplayed(message);
    }

    public String getMessage() {
        return getText(message);
    }
}
