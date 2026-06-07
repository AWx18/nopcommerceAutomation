package Tests;

import BaseTest.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC_REG_02 extends BaseTest {
    @Test
    public void RegisterMissing(){
        // Prerequisite: Ensure user is logged out before attempting to register
        ensureLoggedOut();
        Assert.assertEquals(homepage.ReturnActualHomeText(),homepage.ReturnExpectedHomeText(),"User failed reaching home page");
        
        registerpage = homepage.pressOnRegister();
        Assert.assertEquals(registerpage.ReturnActual(),registerpage.ReturnExpected());
        
        registerpage.SelectGender();
        registerpage.RegisterInfoMissing();
        registerpage.PressOnRegisterBtn();
        Assert.assertEquals(registerpage.getActualTextFirstNameError(),registerpage.getExpectedTextFirstNameError());
        Assert.assertEquals(registerpage.getActualTextLastNameError(),registerpage.getExpectedTextLastNameError());
        Assert.assertEquals(registerpage.getActualTextEmail() ,registerpage.getExpectedTextEmailError());
    }
}