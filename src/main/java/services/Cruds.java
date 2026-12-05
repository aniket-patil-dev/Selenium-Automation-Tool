package services;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class Cruds extends BasePage {
    public Cruds(WebDriver driver) {
        super(driver);
    }

    public Cruds open() {
        driver.get("http:localhost:5000/employees");
        return this;
    }

    public void createUser() {
        WebElement employeeName = driver.findElement(By.id("emp-name"));
        WebElement email = driver.findElement(By.id("emp-email"));
        WebElement department = driver.findElement(By.id("emp-department"));
        WebElement dEngineer = driver.findElement(By.xpath("//*[@id=\"emp-department\"]/option[2]"));
        WebElement dQA = driver.findElement(By.xpath("//*[@id=\"emp-department\"]/option[3]"));
        WebElement dHr = driver.findElement(By.xpath("//*[@id=\"emp-department\"]/option[4]"));
        WebElement dSales = driver.findElement(By.xpath("//*[@id=\"emp-department\"]/option[5]"));
        WebElement dFinance = driver.findElement(By.xpath("//*[@id=\"emp-department\"]/option[6]"));
        WebElement salary = driver.findElement(By.id("emp-salary"));
        WebElement addBtn = driver.findElement(By.id("save-btn"));

        employeeName.clear();
        employeeName.click();
        employeeName.sendKeys("Raj Sharma");

        email.clear();
        email.click();
        email.sendKeys("raj@example.com");

        department.click();

        dSales.click();

        salary.clear();
        salary.click();
        salary.sendKeys("15000");

        addBtn.click();
    }

    public void readUsers() {}

    public void updateUser(int id) {
        String userId = "edit-" + id;
        wait.until(ExpectedConditions.elementToBeClickable(By.id(userId)));

        WebElement editBtn = driver.findElement(By.id(userId));
        editBtn.click();

        WebElement empSalary = driver.findElement(By.id("emp-salary"));
        empSalary.clear();
        empSalary.sendKeys("100000");

        WebElement updateBtn = driver.findElement(By.id("save-btn"));
        updateBtn.click();
    }

    public void deleteUser(int id) {
        String userId = "delete-" + id;
        wait.until(ExpectedConditions.elementToBeClickable(By.id(userId)));

        driver.findElement(By.id(userId)).click();
        driver.switchTo().alert().accept();
    }

    public void SearchUser(String name) {
        WebElement searchBar = driver.findElement(By.id("search"));
        searchBar.click();
        searchBar.sendKeys(name);
    }
}
