package tests;

import base.BaseClass;
import pages.LoginPage;
import org.testng.annotations.Test;

public class LoginTest extends BaseClass {

    @Test
    public void loginTest(){
        new LoginPage(driver).login(
                prop.getProperty("email"),
                prop.getProperty("password")
        );
    }
}

