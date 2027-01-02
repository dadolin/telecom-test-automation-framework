package com.seda.framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage extends BasePage{

    private final By firstNameInput = By.cssSelector("[data-test='firstName']");
    private final By lastNameInput = By.cssSelector("[data-test='lastName']");
    private final By postalCodeInput = By.cssSelector("[data-test='postalCode']");
    private final By continueButton = By.cssSelector("[data-test='continue']");
    private final By errorMessage = By.cssSelector("[data-test='error']");
    private final By totalLabel = By.cssSelector("[data-test='total-label']");

  public CheckoutPage(WebDriver driver){
      super(driver);
  }


    public void fillForm(String firstName, String lastName, String postalCode) {
        type(firstNameInput, firstName);
        type(lastNameInput, lastName);
        type(postalCodeInput, postalCode);
    }


    public void clickContinue(){
      click(continueButton);
    }

    public String getErrorMessage(){
      return getText(errorMessage);
    }

    public String getTotalText(){
      return getText(totalLabel);

    }
}
