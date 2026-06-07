package Pages;

import Utils.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.util.Date;

public class registerPage {
    WebDriver driver;
    WebDriverWait wait;
    private final String email = generateEmailWithTimeStamp();
    private final String password = ConfigReader.getProperty("password");

    By GenderBtnLocator=  By.id("gender-male");
    By FirstNameTextboxLocator=By.id("FirstName");
    By LastNameTextboxLocator=By.id("LastName");
    By EmailTextboxLocator=By.id("Email");
    By CompanyNameTextboxLocator=By.id("Company");
    By PasswordTextboxLocator=By.id("Password");
    By ConfirmPasswordTextboxLocator=By.id("ConfirmPassword");
    By RegisterBtnLocator =By.id("register-button");
    By ContinueBtnLocator =By.className("register-continue-button");
    String RegisterSucceedExpectedText="Your registration completed";
    By FirstNameErrorLocator=By.id("FirstName-error");
    By LastNameErrorLocator=By.id("LastName-error");
    By EmailErrorLocator=By.id("Email-error");
    String ExpectedTextFirstNameError ="First name is required.";
    String ExpectedTextLastNameError ="Last name is required.";
    String ExpectedTextEmailError ="Email is required.";


    public String actualHeaderText="Register";
   public registerPage(WebDriver driver,WebDriverWait wait){
        this.driver=driver;
        this.wait=wait;

   }

   private String generateEmailWithTimeStamp() {
        Date date = new Date();
        String timestamp = String.valueOf(date.getTime());
        return "testuser" + timestamp + "@example.com";
   }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

   public String ReturnActual(){
       return actualHeaderText;
   }
   public String ReturnExpected(){
      return wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".page-title h1"))).getText();

   }
   public void SelectGender(){
       driver.findElement(GenderBtnLocator).click();
   }
   public void FillRegisterInfo(){
       wait.until(ExpectedConditions.visibilityOfElementLocated(FirstNameTextboxLocator)).sendKeys(ConfigReader.getProperty("firstName"));
       wait.until(ExpectedConditions.visibilityOfElementLocated(LastNameTextboxLocator)).sendKeys(ConfigReader.getProperty("lastName"));
       wait.until(ExpectedConditions.visibilityOfElementLocated(EmailTextboxLocator)).sendKeys(email);
       wait.until(ExpectedConditions.visibilityOfElementLocated(CompanyNameTextboxLocator)).sendKeys(ConfigReader.getProperty("company"));
       wait.until(ExpectedConditions.visibilityOfElementLocated(PasswordTextboxLocator)).sendKeys(password);
       wait.until(ExpectedConditions.visibilityOfElementLocated(ConfirmPasswordTextboxLocator)).sendKeys(password);


   }
    public void RegisterInfoMissing(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(CompanyNameTextboxLocator)).sendKeys(ConfigReader.getProperty("company"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(PasswordTextboxLocator)).sendKeys(password);
        wait.until(ExpectedConditions.visibilityOfElementLocated(ConfirmPasswordTextboxLocator)).sendKeys(password);


    }
   public void PressOnRegisterBtn(){
       wait.until(ExpectedConditions.elementToBeClickable(RegisterBtnLocator)).click();
   }
public String ReturnExpectedRegisterSuccessMessage(){
       return RegisterSucceedExpectedText;
}
public String ReturnActualRegisterSuccessMessage(){
       return wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".result"))).getText();

}
    public homePageLoggedIn PressContinue(){
         wait.until(ExpectedConditions.elementToBeClickable(ContinueBtnLocator)).click();
        return new homePageLoggedIn(driver,wait);
    }

    public String getExpectedTextEmailError() {
        return ExpectedTextEmailError;
    }

    public String getExpectedTextLastNameError() {
        return ExpectedTextLastNameError;
    }

    public String getExpectedTextFirstNameError() {
        return ExpectedTextFirstNameError;
    }

    public String getActualTextFirstNameError() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(FirstNameErrorLocator)).getText();
    }
    public String getActualTextLastNameError() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(LastNameErrorLocator)).getText();
    }
    public String getActualTextEmail() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(EmailErrorLocator)).getText();
    }
}
