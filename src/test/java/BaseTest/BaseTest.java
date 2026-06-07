package BaseTest;

import Listeners.TestListener;
import Pages.*;
import Utils.ConfigReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.*;

import java.time.Duration;

@Listeners(TestListener.class)
public class BaseTest {
    protected WebDriver driver;
    protected WebDriverWait wait;
    protected homePage homepage;
    protected registerPage registerpage;
    protected loginPage loginPage;
    protected homePageLoggedIn homePageLoggedIn;
    protected htcPage htcPage;
    protected cartPage cartPage;
    protected String baseUrl;

    public WebDriver getDriver() {
        return driver;
    }

    @BeforeClass
    public void setup() {
        if (driver == null) {
            baseUrl = ConfigReader.getProperty("baseUrl");

            // Normal mode - no debuggerAddress
            ChromeOptions options = new ChromeOptions();
            driver = new ChromeDriver(options);
            driver.manage().window().maximize(); // Maximize window for regular execution
            wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        }
        homepage = new homePage(driver,wait);
    }

    @BeforeMethod
    public void goToHomePage() {
        driver.get(baseUrl);
    }

    public void ensureLoggedIn() {

        if (!homepage.isLoginButtonVisible()) {
            homePageLoggedIn = new homePageLoggedIn(driver, wait);
            return;
        }

        registerpage = homepage.pressOnRegister();
        registerpage.SelectGender();
        registerpage.FillRegisterInfo();
        registerpage.PressOnRegisterBtn();
        homePageLoggedIn = registerpage.PressContinue();
        System.out.println("New user created and logged in.");
    }

    public void ensureLoggedOut() {
        if (homepage.isLogoutButtonVisible()) {
            homePageLoggedIn = new homePageLoggedIn(driver, wait);
            homePageLoggedIn.PressLogoutBtn();
        }
    }

    @AfterClass
    public void tearDown() {
        if(driver != null) {
            driver.quit();
            driver = null;
        }
    }
}