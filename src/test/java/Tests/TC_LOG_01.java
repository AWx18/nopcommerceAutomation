package Tests;

import BaseTest.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC_LOG_01 extends BaseTest {
    @Test
    public void SuccessfulLogin() {

        if (!homepage.isLoginButtonVisible()) {
            homePageLoggedIn = new Pages.homePageLoggedIn(driver, wait);
            homepage = homePageLoggedIn.PressLogoutBtn();
        }
        Assert.assertEquals(homepage.ReturnActualHomeText(),homepage.ReturnExpectedHomeText(),"User failed reaching home page");

        registerpage = homepage.pressOnRegister();
        registerpage.SelectGender();
        registerpage.FillRegisterInfo();
        
        String testEmail = registerpage.getEmail();
        String testPassword = registerpage.getPassword();
        
        registerpage.PressOnRegisterBtn();
        homePageLoggedIn = registerpage.PressContinue();
        
        homepage = homePageLoggedIn.PressLogoutBtn();

        Assert.assertEquals(homepage.ReturnActualHomeText(), homepage.ReturnExpectedHomeText());

        loginPage = homepage.PressLoginBtn();
        Assert.assertEquals(loginPage.getActualLoginPageText(), loginPage.getExpectedLoginPageText());
        loginPage.enterLoginCredentials(testEmail, testPassword);
        homePageLoggedIn = loginPage.pressLoginButton();
        Assert.assertEquals(homePageLoggedIn.ActualTextMyAcc(), homePageLoggedIn.ExpectedTextMyAcc(),"User is not logged in");
        Assert.assertEquals(homePageLoggedIn.ActualTextLogout(), homePageLoggedIn.ExpectedTextLogout(),"User is not logged in");
    }
}
