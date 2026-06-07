package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class cartPage {
    WebDriver driver;
    WebDriverWait wait;
    By cartHeaderLocator= By.cssSelector("div[class='page-title'] h1");
    String expectedCartHeader ="Shopping cart";
    By ProductNameLocator =By.className("product-name");
    By ProductPriceLocator=By.className("product-unit-price");
    By QtyLocator =By.className("qty-input");
    By TotalPriceLocator=By.className("product-subtotal");
    By RemoveFromCartLocator= By.className("remove-btn");
    By EmptyCartMssgLocator= By.className("no-data");
    String ExpectedEmptyCartMssg ="Your Shopping Cart is empty!";
    public cartPage(WebDriver driver, WebDriverWait wait){
        this.driver=driver;
        this.wait=wait;
    }

    public boolean isCartEmpty() {
        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(3));
            return shortWait.until(ExpectedConditions.visibilityOfElementLocated(EmptyCartMssgLocator)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public int getCartQuantity() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(QtyLocator));
        String quantityText = driver.findElement(QtyLocator).getAttribute("value");
        return Integer.parseInt(quantityText);
    }

    public String getCartHeaderLocator() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(cartHeaderLocator)).getText();
    }

    public String getExpectedCartHeader() {
        return expectedCartHeader;
    }
    public String getInCartProductName() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(ProductNameLocator)).getText();
    }
    public String getInCartProductPrice() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(ProductPriceLocator)).getText();
    }
    public void UpdateCart(String quantity){
        WebElement qtyField = wait.until(ExpectedConditions.visibilityOfElementLocated(QtyLocator));
        String selectAll = Keys.chord(Keys.CONTROL, "a");
        qtyField.sendKeys(selectAll);
        qtyField.sendKeys(Keys.BACK_SPACE);
        qtyField.sendKeys(quantity);
        qtyField.sendKeys(Keys.ENTER);
        wait.until(ExpectedConditions.attributeToBe(QtyLocator, "value", quantity));
    }
    public double getTotalPrice() {
        String priceText = driver.findElement(TotalPriceLocator)
                        .getText()
                        .replace("$", "")
                        .replace(",", "");

        return Double.parseDouble(priceText);
    }
    public void RemoveFromCart(){
        wait.until(ExpectedConditions.elementToBeClickable(RemoveFromCartLocator)).click();
    }

    public String getExpectedEmptyCartMssg() {
        return ExpectedEmptyCartMssg;
    }

    public String getEmptyCartMssgLocator() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(EmptyCartMssgLocator)).getText();
    }
}
