package services;

import base.BasePage;
import org.openqa.selenium.WebDriver;

public class Navigation extends BasePage {
    public Navigation(WebDriver driver) {
        super(driver);
    }

    public void goBack() {
        driver.navigate().back();
    }

    public void goForward() {
        driver.navigate().forward();
    }

    public void refreshPage() {
        driver.navigate().refresh();
    }
}
