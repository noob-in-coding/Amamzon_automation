package pages;

import java.util.*;
import org.openqa.selenium.*;
import utils.WaitUtils;

public class SearchResultsPage {

    WebDriver driver;

    By productNames = By.xpath("//span[contains(text(),'Samsung')]");
    By productPrices = By.xpath("//span[@class='a-price-whole']");

    public SearchResultsPage(WebDriver driver){
        this.driver = driver;
    }

    public ProductDetailsPage openProductByPrice(boolean highest) {

        List<WebElement> names = driver.findElements(productNames);
        List<WebElement> prices = driver.findElements(productPrices);

        TreeMap<Integer, Integer> map = new TreeMap<>();

        for (int i = 0; i < prices.size(); i++) {
            try {
                int p = Integer.parseInt(prices.get(i).getText().replace(",", ""));
                map.put(p, i);
            } catch (Exception ignored) {}
        }

        int targetPrice = highest ? map.lastKey() : map.firstKey();
        int index = map.get(targetPrice) + 1;

        String xpath = "(//span[contains(@class,'a-price-whole')])[" + index + "]/ancestor::a";
        driver.findElement(By.xpath(xpath)).click();

        return new ProductDetailsPage(driver);
    }
}
