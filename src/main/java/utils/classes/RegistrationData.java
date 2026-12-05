package utils.classes;

import utils.enums.*;
import java.util.List;

public record RegistrationData(
    String firstName, String lastName, String email, String password, String confirmPassword,
    Gender gender, Country country, String dob, List<Hobby> hobbies, String bio) { }