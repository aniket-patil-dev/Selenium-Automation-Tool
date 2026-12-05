import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import services.RegistrationForm;
import services.LoginPage;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        final String userName = "admin";
        final String password = "admin123";

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        LoginPage l = new LoginPage(driver);
        l.open();
        l.fillLoginFormPass(userName, password);

        RegistrationForm f = new RegistrationForm(driver);
        f.open();
//        f.fillForm();

    }
}
