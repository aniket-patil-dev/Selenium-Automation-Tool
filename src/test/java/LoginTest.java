import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import services.Dashboard;
import services.LoginPage;

public class LoginTest extends BaseTest {
    @Test
    @DisplayName("Successful Login Attempt")
    void validLogin() {
        Dashboard dashboard = new LoginPage(driver).open().fillLoginFormPass("admin", "admin123");

        assertTrue(dashboard.isLoaded());
        assertEquals("Welcome, admin!", dashboard.getMessage());
    }

    @ParameterizedTest()
    @CsvSource({
            "admin, password, Invalid username or password.",
            "user, user1223, Invalid username or password.",
            "'', '', Username and password are required."
    })
    void invalidLogin(String userName, String password, String expectedError) {
        LoginPage loginPage = new LoginPage(driver).open().fillLoginFormFail(userName, password);

        assertTrue(loginPage.isErrorDisplayed());
        assertEquals(expectedError, loginPage.getErrorMessage());

    }
}
