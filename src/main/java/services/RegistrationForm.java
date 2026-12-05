package services;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import utils.enums.Country;
import utils.enums.Gender;
import utils.enums.Hobby;

import java.io.IOException;
import java.util.ArrayList;

public class RegistrationForm extends BasePage {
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
    private static final String ERROR = "error";


    public RegistrationForm(WebDriver driver) {
        super(driver);
    }

    public RegistrationForm open() {
        driver.get("http:localhost:5000/form");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id(F_NAME)));
        return this;
    }

    public void fillFirstName(String firstName) {
        WebElement fName = driver.findElement(By.id(F_NAME));
        fName.clear();
        fName.click();
        fName.sendKeys(firstName);
    }

    public void fillLastName(String lastName) {
        WebElement lName = driver.findElement(By.id(L_NAME));
        lName.clear();
        lName.click();
        lName.sendKeys(lastName);
    }

    public void fillEmail(String emailId) {
        WebElement email = driver.findElement(By.id(EMAIL));
        email.clear();
        email.click();
        email.sendKeys(emailId);
    }

    public void fillPassword(String password) {
        WebElement pass = driver.findElement(By.id(PASS));
        pass.clear();
        pass.click();
        pass.sendKeys(password);
    }

    public void fillCPassword(String cPassword) {
        WebElement cPass = driver.findElement(By.id(C_PASS));
        cPass.clear();
        cPass.click();
        cPass.sendKeys("123698745");
    }

    public void fillGender(Gender gender) {
        WebElement gMale = driver.findElement(By.xpath(G_MALE));
        WebElement gFemale = driver.findElement(By.xpath(G_FEMALE));
        WebElement gOther = driver.findElement(By.xpath(G_OTHER));

        switch (gender) {
            case MALE -> gMale.click();
            case FEMALE -> gFemale.click();
            case OTHER -> gOther.click();
            default -> throw new Error("Invalid Gender");
        }
    }

    public void fillCountry(Country country) {
        WebElement countryDD = driver.findElement(By.id(COUNTRY_DD));
        WebElement cIndia = driver.findElement(By.xpath(C_INDIA));
        WebElement cUs = driver.findElement(By.xpath(C_US));
        WebElement cUk = driver.findElement(By.xpath(C_UK));
        WebElement cGermany = driver.findElement(By.xpath(C_GERMANY));

        countryDD.click();
        switch (country) {
            case INDIA -> cIndia.click();
            case UNITED_STATES -> cUs.click();
            case UNITED_KINGDOM -> cUk.click();
            case GERMANY -> cGermany.click();
            default -> throw new Error("Invalid Country");
        }
    }

    public void fillDOB(String dob) {
        WebElement date = driver.findElement(By.id(DOB));
        date.sendKeys(dob);
    }

    public void fillHobbies(ArrayList<Hobby> hobbies) {
        WebElement hReading = driver.findElement(By.id(H_READING));
        WebElement hSports = driver.findElement(By.id(H_SPORTS));
        WebElement hMusic = driver.findElement(By.id(H_MUSIC));

        hobbies.forEach(hobby -> {
            switch (hobby) {
                case READING -> hReading.click();
                case SPORTS -> hSports.click();
                case MUSIC -> hMusic.click();
                default -> throw new Error("Invalid hobby");
            }
        });
    }

    public void fillBio(String bio) {
        WebElement bioElement = driver.findElement(By.id(BIO));
        bioElement.click();
        bioElement.sendKeys(bio);
    }

    public void acceptTerms() {
        WebElement terms = driver.findElement(By.id(TERMS));
        terms.click();
    }

    public void submitForm() {
        WebElement submit = driver.findElement(By.id(SUBMIT));
        submit.click();
    }

    public void resetForm() {
        WebElement reset = driver.findElement(By.id(RESET));
        reset.click();
    }

    public void checkErrors() throws IOException {
        WebElement errors = driver.findElement(By.className(ERROR));
        if (errors.isDisplayed()) {
            new BasePage(driver).takeScreenshot();
        }
    }

    public void fillForm(String fName, String LName, String email, String password, String cPassword, Gender gender,
        Country country, String dob, ArrayList<Hobby> hobbies, String bio) throws IOException {
        fillFirstName(fName);
        fillLastName(LName);
        fillEmail(email);
        fillPassword(password);
        fillCPassword(cPassword);
        fillGender(gender);
        fillCountry(country);
        fillDOB(dob);
        fillHobbies(hobbies);
        fillBio(bio);
        acceptTerms();
        submitForm();
        checkErrors();
    }
}
