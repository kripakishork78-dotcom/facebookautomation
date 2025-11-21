package Tests;

import org.testng.annotations.Test;
import org.testng.Assert;
import Base.BaseClass;
import Pages.LoginPage;
import utils.Config;

public class LoginTest extends BaseClass {

    /*@Test
    public void facebookLoginTest() {
        driver.get(Config.url);
        LoginPage login = new LoginPage(driver);

        login.enterEmail(Config.username);
        login.enterPassword(Config.password);
        login.clickLogin();
    }*/
	@Test
    public void facebookLoginTest() {

        driver.get("https://facebook.com");

        LoginPage login = new LoginPage(driver);

        login.enterEmail("wronguser@gmail.com");
        login.enterPassword("wrongpass");
        login.clickLogin();

        // This fails intentionally
       

       // Assert.assertTrue(driver.getTitle().contains("Facebook"));
        Assert.assertTrue(driver.getTitle().contains("SomethingWrong"));
       // assert driver.getTitle().contains("Facebook");
    }
}
