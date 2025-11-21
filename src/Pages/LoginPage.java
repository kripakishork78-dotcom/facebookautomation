package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    WebDriver driver;

    By emailField = By.id("email");
    By passwordField = By.id("pass");
    By loginBtn = By.name("login");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterEmail(String email) { driver.findElement(emailField).sendKeys(email); }
    public void enterPassword(String pass) { driver.findElement(passwordField).sendKeys(pass); }
    public void clickLogin() { driver.findElement(loginBtn).click(); }
}
