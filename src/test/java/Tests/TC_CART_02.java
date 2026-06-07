package Tests;

import BaseTest.BaseTest;
import Utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC_CART_02 extends BaseTest {
    @Test
    public void UpdateCart() {
        String newQuantity = ConfigReader.getProperty("updateQuantity");
        ensureLoggedIn();
        Assert.assertEquals(homePageLoggedIn.ActualTextLogout(), homePageLoggedIn.ExpectedTextLogout(),"User is not logged in");

        homePageLoggedIn.ClickOnAddHtcToCart();
        cartPage = homePageLoggedIn.ClickOnCart();
        Assert.assertFalse(cartPage.isCartEmpty(), "Cart is empty before update attempt.");
        String productPriceText = cartPage.getInCartProductPrice();
        double productPrice = Double.parseDouble(productPriceText.replace("$", ""));
        cartPage.UpdateCart(newQuantity);
        Assert.assertEquals(cartPage.getCartQuantity(), Integer.parseInt(newQuantity), "Cart quantity should be updated to the new value.");
        Assert.assertEquals(cartPage.getTotalPrice(), productPrice * Integer.parseInt(newQuantity), "Total price should be updated correctly.");
    }
}
