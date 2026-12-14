package org.bongz.pages.saucelab;

import org.bongz.enums.WaitStrategy;
import org.bongz.pages.BasePage;
import org.openqa.selenium.By;

public class LoginPage  extends BasePage {

    private final By userNameTxt = By.id("user-name");
    private final By passwordTxt = By.id("password");
    private final By loginButton = By.id("login-button");

    public LoginPage enterUsername(String username){
        sendKeys(userNameTxt, username, WaitStrategy.PRESENT, "Username ");
        return this;

    }

    public LoginPage enterPassword(String password){
        sendKeys(passwordTxt, password, WaitStrategy.PRESENT, "Password");
        return this;
    }

    public ProductsPage clickLoginButton(){
        click(loginButton, WaitStrategy.PRESENT,  "LoginButton");
        return new ProductsPage();
    }


}
