import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import services.Cruds;
import services.LoginPage;
import utils.classes.EmployeeData;
import utils.enums.Department;
import utils.methods.HasDriver;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(ScreenshotIfFailures.class)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class CrudsTest implements HasDriver {
    private WebDriver driver;
    private Cruds cruds;

    private final EmployeeData raj = new EmployeeData("Raj Sharma", "raj@example.com", Department.SALES, 15000);

    @Override
    public WebDriver getDriver() {
        return driver;
    }

    @BeforeAll
    void login() {
        driver = new ChromeDriver();
        new LoginPage(driver).open().fillLoginFormPass("admin", "admin123");
    }

    @AfterAll
    void quit() {
        driver.quit();
    }

    @BeforeEach
    void refreshData() {
        TestData.reset();
        cruds = new Cruds(driver).open();
    }

    @Test
    void seedDataIsListed() {
        assertEquals(3, cruds.getEmployees().size());
        assertTrue(cruds.isUserListed("asha@example.com"));
    }

    @Test
    void createUser() {
        cruds.createUserValid(raj);
        assertTrue(cruds.getEmployees().contains(raj));
        assertEquals(4, cruds.getEmployees().size());
    }

    @Test
    void duplicateEmailCheck() {
        EmployeeData e = new EmployeeData("A Asha", "asha@example.com", Department.QA, 20000);
        cruds.createUserInvalid(e);

        assertEquals("Email already exists.", cruds.getFieldErrors().get("email"));
        assertEquals(3, cruds.getEmployees().size());
    }

    @Test
    void updateSalary() {
        cruds.updateUser("ravi@example.com", 100000);

        EmployeeData ravi = cruds.getEmployees().stream().filter(e -> e.email().equals("ravi@example.com")).findFirst().orElseThrow();
        assertEquals(100000, ravi.salary());
    }

    @Test
    void deleteUser() {

        assertTrue(cruds.isUserListed("ravi@example.com"));
        cruds.deleteUser("ravi@example.com");
        assertEquals(2, cruds.getEmployees().size());
    }

    @Test
    void search() {
        cruds.searchUser("asha");

        assertEquals(1, cruds.getEmployees().size());
        assertEquals("Asha Rao", cruds.getEmployees().get(0).name());
    }
}
