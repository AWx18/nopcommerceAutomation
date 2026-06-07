package Tests;

import BaseTest.BaseTest;
import Utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC_LOG_02 extends BaseTest {
    @Test
    public void FailedLogin() {
        ensureLoggedOut();
        Assert.assertEquals(homepage.ReturnActualHomeText(),homepage.ReturnExpectedHomeText(),"User failed reaching home page");
        
        loginPage = homepage.PressLoginBtn();
        Assert.assertEquals(loginPage.getActualLoginPageText(), loginPage.getExpectedLoginPageText());
        loginPage.enterLoginCredentials(ConfigReader.getProperty("invalidEmail"), ConfigReader.getProperty("invalidPassword"));
        loginPage.pressLoginButton();
        Assert.assertEquals(loginPage.getActualFailedLoginText(),loginPage.getExpectedFailedLoginText());
    }
}
