package test;

import Pages.LoginPage;
import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test(groups = {"smoke", "regression"}, priority = 1)
    public void validLogin() {
        LoginPage page = new LoginPage(driver());
        page.open();
        page.login("tomsmith", "SuperSecretPassword!");
        Assert.assertTrue(page.getMessage().contains("You logged into a secure area!"));
        //Assert.assertTrue(page.getMessage().contains("You logged into a secure!"));
    }

    @DataProvider(name = "invalidLogins", parallel = true)
    public Object[][] invalidLogins() {
        return new Object[][] {
                {"wrong",    "wrong",     "Your username is invalid!"},
                {"tomsmith", "wrongpass", "Your password is invalid!"},
                {" "," ","Your username is invalid!"}
        };
    }

    @Test(dataProvider = "invalidLogins", groups = {"regression"}, priority = 2)
    public void invalidLogin(String user, String pass, String expected) {
        System.out.println("Thread: " + Thread.currentThread().getId());
        LoginPage page = new LoginPage(driver());
        page.open();
        page.login(user, pass);
        Assert.assertTrue(page.getMessage().contains(expected));
    }
}