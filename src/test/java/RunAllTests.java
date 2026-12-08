import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;

@Suite
@SelectClasses({LoginTest.class, RegistrationTest.class, CrudsTest.class})
public class RunAllTests {

}
