package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class homePageLoggedIn {
    WebDriver driver;
    WebDriverWait wait;
    By MyAccountBtnLocator = By.className("ico-account");
    By LogoutBtnLocator= By.className("ico-logout");
    String ExpectedTextonMyAcc="My account";
    String ExpectedTextonLogout="Log out";
    By ProductHtcMobileLocator =By.xpath("//h2[@class='product-title']//a[normalize-space()='HTC smartphone']");
    By CartPageLocator= By.className("cart-label");
    By AddToCartHtcBtn =By.xpath("(//button[@type='button'][normalize-space()='Add to cart'])[3]");
    public homePageLoggedIn(WebDriver driver, WebDriverWait wait){
        this.driver=driver;
        this.wait=wait;
    }

    public String ActualTextMyAcc(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(MyAccountBtnLocator)).getText();
    }
    public String ActualTextLogout(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(LogoutBtnLocator)).getText();
    }
    public String ExpectedTextMyAcc(){
        return ExpectedTextonMyAcc;
    }
    public String ExpectedTextLogout(){
        return ExpectedTextonLogout;
    }
    public homePage PressLogoutBtn(){
        wait.until(ExpectedConditions.elementToBeClickable(LogoutBtnLocator)).click();
        return new homePage(driver,wait);
    }
    public htcPage ClickOnProduct(){
        wait.until(ExpectedConditions.elementToBeClickable(ProductHtcMobileLocator)).click();
        return new htcPage(driver,wait);
    }
    public cartPage ClickOnCart(){
        wait.until(ExpectedConditions.elementToBeClickable(CartPageLocator)).click();
        return new cartPage(driver,wait);
    }
    public void ClickOnAddHtcToCart(){
        wait.until(ExpectedConditions.elementToBeClickable(AddToCartHtcBtn)).click();
    }

}