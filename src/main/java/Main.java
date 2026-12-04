import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import services.LoginLogout;


public class Main {
    public static void main(String[] args) throws InterruptedException {
        final String userName = "admin";
        final String password = "admin123";

        WebDriver driver = new ChromeDriver();

        LoginLogout l = new LoginLogout(driver);
        l.open();
        l.fillLoginForm(userName, password);
        l.logout();
        driver.close();
    }
}
