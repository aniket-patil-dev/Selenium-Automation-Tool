import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import services.Form;
import services.LoginLogout;

import java.time.Duration;


public class Main {
    public static void main(String[] args) throws InterruptedException {
        final String userName = "admin";
        final String password = "admin123";

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();


        LoginLogout l = new LoginLogout(driver);
        l.open();
        l.fillLoginForm(userName, password);

        Form f = new Form(driver);
        f.open();
        f.fillForm();

        driver.close();
    }
}
