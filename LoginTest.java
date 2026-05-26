import org.junit.Test;
import static org.junit.Assert.*;

public class LoginTest {
    Login login = new Login();

    @Test
    public void testUsernameIncorrect() {
        assertFalse(login.checkUserName("kyle!!!!"));
    }

    @Test
    public void testPasswordCorrect() {
        assertTrue(login.checkPasswordComplexity("Ch&&sec@ke99!"));
    }

    @Test
    public void testPasswordIncorrect() {
        assertFalse(login.checkPasswordComplexity("password"));
    }

    @Test
    public void testCellCorrect() {
        assertTrue(login.checkCellPhoneNumber("+27838968976"));
    }

    @Test
    public void testCellIncorrect() {
        assertFalse(login.checkCellPhoneNumber("08966553"));
    }
}

