package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class homePage {
    WebDriver driver;
    WebDriverWait wait;
    String homePageExpectedText = "Welcome to our store";
    By RegisterPageBtnLocator = By.className("ico-register");
    By homePageActualText=By.cssSelector("div[class='topic-block-title'] h2");
    By LogoutBtnLocator= By.className("ico-logout");
    By LoginBtnLocator= By.className("ico-login");
    public homePage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public registerPage pressOnRegister() {
        wait.until(ExpectedConditions.elementToBeClickable(RegisterPageBtnLocator)).click();
        return new registerPage(driver,wait);
    }
    public String ReturnActualHomeText(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(homePageActualText)).getText();
    }
    public String ReturnExpectedHomeText(){
        return homePageExpectedText;
    }

    public loginPage PressLoginBtn(){
        wait.until(ExpectedConditions.elementToBeClickable(LoginBtnLocator)).click();
        return new loginPage(driver,wait);
    }

    public boolean isLoginButtonVisible() {
        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(2));
            return shortWait.until(ExpectedConditions.visibilityOfElementLocated(LoginBtnLocator)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isLogoutButtonVisible() {
        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(2));
            return shortWait.until(ExpectedConditions.visibilityOfElementLocated(LogoutBtnLocator)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
