package utils.classes;

import utils.enums.Country;
import utils.enums.Gender;

import java.util.ArrayList;

public class RegisterUser {
    private String fName;
    String lName;
    String email;
    String password;
    String confirmPassword;
    Gender gender;
    Country country;
    String dob;
    ArrayList<String> hobbies = new ArrayList<>();
    String bio;

    public RegisterUser(String fName, String lName, String email, String password, String confirmPassword, Gender gender,
                            Country country, String dob, ArrayList<String> hobbies, String bio) {
        this.fName = fName;
        this.lName = lName;
        this.email = email;
        this.password = password;
        this.confirmPassword = confirmPassword;
        this.gender = gender;
        this.country = country;
        this.dob = dob;
        hobbies.forEach(h -> this.hobbies.add(h));
        this.bio = bio;
    }

}
