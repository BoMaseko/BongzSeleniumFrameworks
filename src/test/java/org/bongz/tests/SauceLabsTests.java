package org.bongz.tests;

import org.bongz.annotations.FrameworkAnnotations;
import org.bongz.enums.CategoryType;
import org.bongz.pages.saucelab.LoginPage;
import org.testng.annotations.Test;

import java.util.Map;

public class SauceLabsTests extends BaseTest{

    private SauceLabsTests() {}

    @FrameworkAnnotations(author = {"Bongani Maseko"}, category = {CategoryType.SANITY})
    @Test
    public void loginLogoutTest(Map<String, String> data) throws Exception {

            LoginPage loginPage = new LoginPage();
            loginPage.enterUsername(data.get("username"))
            .enterPassword(data.get("password"))
                    .clickLoginButton();

    }

}
