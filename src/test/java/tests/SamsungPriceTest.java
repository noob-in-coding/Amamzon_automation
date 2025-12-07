package tests;

import base.BaseClass;
import pages.*;
import org.testng.annotations.Test;

public class SamsungPriceTest extends BaseClass {

    @Test
    public void samsungPriceCheck() {

        HomePage home = new LoginPage(driver)
                .login(prop.getProperty("email"), prop.getProperty("password"));

        SearchResultsPage results = home.searchProduct("Samsung Mobile");

        System.out.println("--- LOWEST PRICE PRODUCT ---");
        ProductDetailsPage low = results.openProductByPrice(false);
        System.out.println(low.getAboutItemDetails());

        System.out.println("--- HIGHEST PRICE PRODUCT ---");
        ProductDetailsPage high = results.openProductByPrice(true);
        System.out.println(high.getAboutItemDetails());
    }
}

