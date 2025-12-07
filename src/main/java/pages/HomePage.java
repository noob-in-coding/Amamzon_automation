package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.*;

public class HomePage {

    WebDriver driver;

    @FindBy(id="twotabsearchtextbox")
    WebElement searchBox;

    @FindBy(id="nav-search-submit-button")
    WebElement searchBtn;

    public HomePage(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }

    public SearchResultsPage searchProduct(String product){
        searchBox.sendKeys(product);
        searchBtn.click();
        return new SearchResultsPage(driver);
    }
}
