package tests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

public class LoginTest extends BaseTest {

    @ParameterizedTest(name = "לוגין ValueSource - משתמש: {0}")
    @ValueSource(strings = {"standard_user", "locked_out_user", "problem_user"})
    public void loginWithValueSource(String username) {
        loginPage.login(username, "secret_sauce");
        String currentUrl = driver.getCurrentUrl();
        if (username.equals("standard_user")) {
            Assertions.assertTrue(currentUrl.contains("inventory.html"), "הלוגין נכשל עבור standard_user");
        }
    }

    @ParameterizedTest(name = "לוגין CsvSource - משתמש: {0}")
    @CsvSource({
            "standard_user, secret_sauce, inventory.html",
            "locked_out_user, secret_sauce, www.saucedemo.com",
            "invalid_user, wrong_password, www.saucedemo.com"
    })
    public void loginWithCsvSource(String username, String password, String expectedUrlPart) {
        loginPage.login(username, password);
        String currentUrl = driver.getCurrentUrl();
        Assertions.assertTrue(currentUrl.contains(expectedUrlPart),
                "ה-URL שחזר לא תואם לציפיות. URL נוכחי: " + currentUrl);
    }

    @ParameterizedTest(name = "לוגין מקובץ CSV - משתמש: {0}")
    @CsvFileSource(resources = "/users.csv", numLinesToSkip = 1)
    public void loginWithCsvFileSource(String username, String password, String expectedUrl) {
        loginPage.login(username, password);

        String currentUrl = driver.getCurrentUrl();
        Assertions.assertTrue(currentUrl.contains(expectedUrl),
                "הלוגין מקובץ ה-CSV נכשל עבור המשתמש: " + username);
    }
}