package Tests;

import BaseTest.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC_CART_01 extends BaseTest {
    @Test
    public void AddToCart() {
        ensureLoggedIn();
        Assert.assertEquals(homePageLoggedIn.ActualTextLogout(), homePageLoggedIn.ExpectedTextLogout(),"User is not logged in");

        htcPage = homePageLoggedIn.ClickOnProduct();
        String productName = htcPage.getProductName();
        String productPrice = htcPage.getProductPrice();
        htcPage.PressAddToCart();
        cartPage = htcPage.PressOnCart();
        Assert.assertEquals(cartPage.getCartHeaderLocator(), cartPage.getExpectedCartHeader(),"User Is not on Cart page");
        Assert.assertEquals(cartPage.getInCartProductName(), productName);
        Assert.assertEquals(cartPage.getInCartProductPrice(), productPrice);
        Assert.assertEquals(cartPage.getCartQuantity(), 1,"different quantity than user added");
    }
}
