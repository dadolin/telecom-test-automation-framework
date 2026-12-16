package com.seda.framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage{

    //locators
    private By usernameInput = By.id("user-name");
    private By passwordInput = By.id("password");
    private By loginButton = By.id("login-button");
    private By errorMessage = By.cssSelector("[data-test='error']");

    //contructor
    public LoginPage(WebDriver driver) {
        super(driver);
    }

    //page actions
    public void enterUsername(String username){
        type(usernameInput, username);
    }

    public void enterPassword(String password){
        type(passwordInput, password);
    }

    public void clickLoginButton(){
        click(loginButton);
    }

    public void login(String username, String password){
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
    }

    public String getErrorMessage() {
        return getText(errorMessage);
    }
}
