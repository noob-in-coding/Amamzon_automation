package pages;

import org.openqa.selenium.*;

import java.util.ArrayList;

public class ProductDetailsPage {

    WebDriver driver;

    By aboutSection = By.xpath("//h1[contains(text(),'About this item')]/following-sibling::ul");

    public ProductDetailsPage(WebDriver driver){
        this.driver = driver;

        // Switch to new tab
        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs.get(1));
    }

    public String getAboutItemDetails(){
        return driver.findElement(aboutSection).getText();
    }
}
