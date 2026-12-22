package Pages;

import org.openqa.selenium.*;

public class LoginPage extends BasePage {
    private By username    = By.id("username");
    private By password    = By.id("password");
    private By loginButton = By.cssSelector("button[type='submit']");
    private By message     = By.id("flash");

    public LoginPage(WebDriver driver) { super(driver); }

    public void open() { driver.get("https://the-internet.herokuapp.com/login"); }

    public void login(String user, String pass) {
        driver.findElement(username).sendKeys(user);
        driver.findElement(password).sendKeys(pass);
        driver.findElement(loginButton).click();
    }

    public String getMessage() { return driver.findElement(message).getText(); }
}