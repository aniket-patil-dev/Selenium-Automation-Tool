import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import services.LoginPage;
import services.RegistrationForm;
import utils.classes.RegistrationData;
import utils.enums.Country;
import utils.enums.Gender;
import utils.enums.Hobby;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class RegistrationTest {
    private WebDriver driver;
    private RegistrationForm form;

    @BeforeAll
    void login() {
        driver = new ChromeDriver();
        new LoginPage(driver).open().fillLoginFormPass("admin", "admin123");
    }

    @BeforeEach
    void openForm() {
        form = new RegistrationForm(driver).open();
    }

    @AfterAll
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    private RegistrationData data(String email, String password, String confirmPassword) {
        return new RegistrationData("Asha", "Rao", email, password, confirmPassword,
                Gender.FEMALE, Country.GERMANY, "1995-01-01", List.of(Hobby.READING, Hobby.MUSIC), "Automation Tester");
    }

    @Test
    void validLogin() {
        form.register(data("asha@example.com", "password1", "password1"));

//        assertTrue(form.isSuccessDisplayed());
        assertEquals("Registration successful!", form.getSuccessMessage());
        assertTrue(form.isSummaryDisplayed());
        assertEquals("asha@example.com", form.getSubmittedValue("email"));
        assertEquals("DE", form.getSubmittedValue("country"));
    }

    @Test
    void invalidPassword() {
        form.register(data("asha@example.com", "password1", "1password"));

        assertEquals("Passwords do not match.", form.getFieldErrors().get("confirm_password"));
        assertFalse(form.isSuccessDisplayed());
    }

    @Test
    void invalidEmail() {
        form.register(data("No_email", "password1", "password1"));

        assertEquals("Enter a valid email address.", form.getFieldErrors().get("email"));
    }

    @Test
    void termsNotAccepted() {
        form.fillForm(data("asha@example.com", "password1", "password1")).submitForm();

        assertEquals("You must accept the terms.", form.getFieldErrors().get("terms"));
    }
}