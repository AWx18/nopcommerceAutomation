package Tests;

import BaseTest.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC_REG_01 extends BaseTest {
    @Test
    public void Register(){
        ensureLoggedOut();
        Assert.assertEquals(homepage.ReturnActualHomeText(),homepage.ReturnExpectedHomeText(),"User failed reaching home page");
        registerpage=homepage.pressOnRegister();
        Assert.assertEquals(registerpage.ReturnActual(),registerpage.ReturnExpected());
        
        registerpage.SelectGender();
        registerpage.FillRegisterInfo();
        registerpage.PressOnRegisterBtn();
        Assert.assertEquals(registerpage.ReturnActualRegisterSuccessMessage(),registerpage.ReturnExpectedRegisterSuccessMessage());
    }
}
