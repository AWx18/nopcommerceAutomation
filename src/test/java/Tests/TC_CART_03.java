package Tests;

import BaseTest.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC_CART_03 extends BaseTest {
    @Test
    public void EmptyCart()  {

        ensureLoggedIn();
        Assert.assertEquals(homePageLoggedIn.ActualTextLogout(), homePageLoggedIn.ExpectedTextLogout(),"User is not logged in");

        homePageLoggedIn.ClickOnAddHtcToCart();
        cartPage = homePageLoggedIn.ClickOnCart();
        Assert.assertFalse(cartPage.isCartEmpty(), "Cart is empty before update attempt.");
        cartPage.RemoveFromCart();
        Assert.assertEquals(cartPage.getEmptyCartMssgLocator(), cartPage.getExpectedEmptyCartMssg(),"Cart is not Empty");
    }
}
