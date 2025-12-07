package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.*;
import base.DriverFactory;

public class LoginPage {

    WebDriver driver;

    @FindBy(id="ap_email") 
    WebElement email;

    @FindBy(id="continue") 
    WebElement continueBtn;

    @FindBy(id="ap_password") 
    WebElement password;

    @FindBy(id="signInSubmit") 
    WebElement signInBtn;

    public LoginPage(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public HomePage login(String user, String pass){
        email.sendKeys(user);
        continueBtn.click();
        password.sendKeys(pass);
        signInBtn.click();
        return new HomePage(driver);
    }
}

