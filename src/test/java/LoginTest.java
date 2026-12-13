import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void validLogin() {
        LoginPage page = new LoginPage(driver);
        page.open();
        page.login("tomsmith", "SuperSecretPassword!");
        Assert.assertTrue(page.getMessage().contains("You logged into a secure area!"));
    }

    @Test
    public void invalidLogin() {
        LoginPage page = new LoginPage(driver);
        page.open();
        page.login("wrong", "wrong");
        Assert.assertTrue(page.getMessage().contains("Your username is invalid!"));
    }
}