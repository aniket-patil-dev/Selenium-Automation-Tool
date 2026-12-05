package services;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class LoginPageTest {

    @ParameterizedTest
    @CsvFileSource()
    void fillLoginForm() {
    }

    @Test
    void logout() {
    }
}