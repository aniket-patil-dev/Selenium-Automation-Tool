package services;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class Form extends BasePage {
    private static final String F_NAME = "first_name";
    private static final String L_NAME = "last_name";
    private static final String EMAIL = "email";
    private static final String PASS = "password";
    private static final String C_PASS = "confirm_password";
    private static final String G_MALE = "//*[@id=\"gender-male\"]";
    private static final String G_FEMALE = "//*[@id=\"gender-female\"]";
    private static final String G_OTHER = "//*[@id=\"gender-other\"]";
    private static final String COUNTRY_DD = "country";
    private static final String C_INDIA = "//*[@id=\"country\"]/option[2]";
    private static final String C_US = "//*[@id=\"country\"]/option[3]";
    private static final String C_UK = "//*[@id=\"country\"]/option[4]";
    private static final String C_GERMANY = "//*[@id=\"country\"]/option[4]";
    private static final String DOB = "dob";
    private static final String H_READING = "hobby-reading";
    private static final String H_SPORTS = "hobby-sports";
    private static final String H_MUSIC = "hobby-music";
    private static final String BIO = "bio";
    private static final String TERMS = "terms";
    private static final String SUBMIT = "submit-btn";
    private static final String RESET = "reset-btn";


    public Form(WebDriver driver) {
        super(driver);
    }

    public Form open() {
        driver.get("http:localhost:5000/form");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id(F_NAME)));
        return this;
    }

    public void fillForm() {

        WebElement fName = driver.findElement(By.id(F_NAME));
        WebElement lName = driver.findElement(By.id(L_NAME));
        WebElement email = driver.findElement(By.id(EMAIL));
        WebElement pass = driver.findElement(By.id(PASS));
        WebElement cPass = driver.findElement(By.id(C_PASS));
        WebElement gMale = driver.findElement(By.xpath(G_MALE));
        WebElement gFemale = driver.findElement(By.xpath(G_FEMALE));
        WebElement gOther = driver.findElement(By.xpath(G_OTHER));
        WebElement countryDD = driver.findElement(By.id(COUNTRY_DD));
        WebElement cIndia = driver.findElement(By.xpath(C_INDIA));
        WebElement cUs = driver.findElement(By.xpath(C_US));
        WebElement cUk = driver.findElement(By.xpath(C_UK));
        WebElement cGermany = driver.findElement(By.xpath(C_GERMANY));
        WebElement dob = driver.findElement(By.id(DOB));
        WebElement hReading = driver.findElement(By.id(H_READING));
        WebElement hSports = driver.findElement(By.id(H_SPORTS));
        WebElement hMusic = driver.findElement(By.id(H_MUSIC));
        WebElement bio = driver.findElement(By.id(BIO));
        WebElement terms = driver.findElement(By.id(TERMS));
        WebElement submit = driver.findElement(By.id(SUBMIT));
        WebElement reset = driver.findElement(By.id(RESET));

        fName.clear();
        fName.click();
        fName.sendKeys("Aniket");

        lName.clear();
        lName.click();
        lName.sendKeys("Patil");

        email.clear();
        email.click();
        email.sendKeys("aniket@patil.com");

        pass.clear();
        pass.click();
        pass.sendKeys("123698745");

        cPass.clear();
        cPass.click();
        cPass.sendKeys("123698745");

        gMale.click();

        countryDD.click();
        cIndia.click();

        dob.sendKeys("01/01/2000");

        hReading.click();

        bio.click();
        bio.sendKeys("Hello");

        terms.click();

        submit.click();
    }
}
