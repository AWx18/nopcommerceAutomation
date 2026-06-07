package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class htcPage {
    WebDriver driver;
    WebDriverWait wait;
    By AddToCartBtn= By.id("add-to-cart-button-18");
    By ProductNameLocator =By.cssSelector("div[class='product-name'] h1");
    By ProductPriceLocator=By.id("price-value-18");
    By CartBtnLocator= By.className("cart-label");
    public htcPage(WebDriver driver,WebDriverWait wait){
        this.driver=driver;
        this.wait=wait;
    }
    public void PressAddToCart(){
        wait.until(ExpectedConditions.elementToBeClickable(AddToCartBtn)).click();
    }
    public cartPage PressOnCart(){
        wait.until(ExpectedConditions.elementToBeClickable(CartBtnLocator)).click();
        return new cartPage(driver,wait);
    }
    public String getProductName(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(ProductNameLocator)).getText();
    }
    public String getProductPrice(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(ProductPriceLocator)).getText();
    }

}
