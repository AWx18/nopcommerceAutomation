package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class loginPage {
    WebDriver driver;
    WebDriverWait wait;
    String ExpectedLoginPageText="Welcome, Please Sign In!";
    By ActualLoginPageText = By.cssSelector("div[class='page-title'] h1");
    By EmailBoxLocator = By.id("Email");
    By PasswordBoxLocator = By.id("Password");
    By LoginBtnLocator= By.className("login-button");
    By ActualFailedLoginText = By.className("message-error");
    String ExpectedFailedLoginText="Login was unsuccessful. Please correct the errors and try again.\nNo customer account found";
    public loginPage(WebDriver driver,WebDriverWait wait){
        this.driver=driver;
        this.wait=wait;
    }

    public String getExpectedLoginPageText() {
        return ExpectedLoginPageText;
    }

    public String getActualLoginPageText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(ActualLoginPageText)).getText();
    }

    public void enterLoginCredentials(String email, String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(EmailBoxLocator)).sendKeys(email);
        wait.until(ExpectedConditions.visibilityOfElementLocated(PasswordBoxLocator)).sendKeys(password);
    }

    public homePageLoggedIn pressLoginButton() {
        wait.until(ExpectedConditions.elementToBeClickable(LoginBtnLocator)).click();
        return new homePageLoggedIn(driver,wait);
    }

    public String getActualFailedLoginText() {
        return driver.findElement(ActualFailedLoginText).getText();
    }

    public String getExpectedFailedLoginText() {
        return ExpectedFailedLoginText;
    }
}
