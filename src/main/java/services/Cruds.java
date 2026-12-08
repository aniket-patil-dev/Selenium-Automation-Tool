package services;

import base.BasePage;
import config.Config;
import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import utils.classes.EmployeeData;
import utils.enums.Department;

import java.util.*;

public class Cruds extends BasePage {
    private final static By NAME = By.id("emp-name");
    private final static By EMAIL = By.id("emp-email");
    private final static By DEPARTMENT = By.id("emp-department");
    private final static By SALARY = By.id("emp-salary");
    private final static By SAVE = By.id("save-btn");
    private final static By SEARCH = By.id("search");
    private final static By LOADER = By.id("loader");
    private final static By EMPTY_MSG = By.id("empty-msg");
    private final static By TOAST = By.id("toast");
    private final static By FORM_TITLE = By.id("form-title");
    private final static By ROWS = By.cssSelector("#employee-body tr");
    private final static By FIELD_ERRORS = By.cssSelector(".error");

    public Cruds(WebDriver driver) {
        super(driver);
    }

    public Cruds open() {
        driver.get(Config.baseURL + "/employees");
        return this;
    }

    private String rowXPath(String email) {
        return "//tr[td[@class='col-email' and normalize-space()='" + email +"']]";
    }

    private By row(String email) {
        return By.xpath(rowXPath(email));
    }

    private By editButton(String email) {
        return By.xpath(rowXPath(email) + "//button[contains(@class, 'edit-btn')]");
    }

    private By deleteButton(String email) {
        return By.xpath(rowXPath(email) + "//button[contains(@class, 'delete-btn')]");
    }

    private By rowWithSalary(String email, int salary) {
        return By.xpath("//tr[td[@class='col-email' and normalize-space()='" + email + "']"
                + " and td[@class='col-salary' and normalize-space()='" + salary + "']]");
    }

    public Cruds sumbitUserForm(EmployeeData e) {
        WebElement employeeName = driver.findElement(NAME);
        WebElement email = driver.findElement(EMAIL);
        WebElement salary = driver.findElement(SALARY);

        employeeName.clear();
        employeeName.click();
        employeeName.sendKeys(e.name());

        email.clear();
        email.click();
        email.sendKeys(e.email());

        new Select(driver.findElement(DEPARTMENT)).selectByVisibleText(e.department().getLabel());

        salary.clear();
        salary.click();
        salary.sendKeys(String.valueOf(e.salary()));

        driver.findElement(SAVE).click();
        return this;
    }

    public Cruds createUserValid(EmployeeData e) {
        sumbitUserForm(e);
        wait.until(ExpectedConditions.presenceOfElementLocated(row(e.email())));
        return this;
    }

    public Cruds createUserInvalid(EmployeeData e) {
        sumbitUserForm(e);
        wait.until(driver -> !getFieldErrors().isEmpty());
        return this;
    }

    public Cruds waitForTable() {
        wait.until(ExpectedConditions.invisibilityOfElementLocated(LOADER));
        return this;
    }

    public List<EmployeeData> getEmployees() {
        waitForTable();
        List<EmployeeData> list = new ArrayList<>();
        for(WebElement r: driver.findElements(ROWS)) {
            list.add(new EmployeeData(
                    r.findElement(By.className("col-name")).getText(),
                    r.findElement(By.className("col-email")).getText(),
                    Department.fromLabel(r.findElement(By.className("col-department")).getText()),
                    Integer.parseInt(r.findElement(By.className("col-salary")).getText())));
        }

        return list;
    }

    public boolean isUserListed(String email) {
        waitForTable();
        return !driver.findElements(row(email)).isEmpty();
    }

    public Cruds updateUser(String email, int newSalary) {
        wait.until(ExpectedConditions.elementToBeClickable(editButton(email))).click();
        wait.until(ExpectedConditions.textToBePresentInElementLocated(FORM_TITLE, "Edit Employee"));

        WebElement empSalary = driver.findElement(SALARY);
        empSalary.clear();
        empSalary.sendKeys(String.valueOf(newSalary));

        driver.findElement(SAVE).click();
        wait.until(ExpectedConditions.presenceOfElementLocated(rowWithSalary(email, newSalary)));
        return this;
    }

    public Cruds deleteUser(String email) {
        wait.until(ExpectedConditions.elementToBeClickable(deleteButton(email))).click();
        wait.until(ExpectedConditions.alertIsPresent()).accept();
        wait.until(ExpectedConditions.invisibilityOfElementLocated(row(email)));

        return this;
    }

    public Cruds searchUser(String name) {
        WebElement searchBar = driver.findElement(SEARCH);
        searchBar.click();
        searchBar.sendKeys(name);

        wait.ignoring(StaleElementReferenceException.class).until(d -> {
            if (isDisplayed(EMPTY_MSG)) return true;

            List<WebElement> rows = d.findElements(ROWS);
            return !rows.isEmpty() && rows.stream().allMatch(r -> r.getText().toLowerCase().contains(name.toLowerCase()));
        });
        return this;
    }

    public boolean isDisplayedMessageEmpty() {
        return isDisplayed(EMPTY_MSG);
    }

    public String getFormTitle() {
        return getText(FORM_TITLE);
    }

    public String getToastMessage() {
        return getText(TOAST);
    }

    public Map<String, String> getFieldErrors() {
        Map<String, String> errors = new LinkedHashMap<>();
        for (WebElement el: driver.findElements(FIELD_ERRORS)) {
            String text = el.getText().trim();
            if (!text.isEmpty()) {
                errors.put(el.getAttribute("id").replace("err-", ""), text);
            }
        }

        return errors;
    }
}
