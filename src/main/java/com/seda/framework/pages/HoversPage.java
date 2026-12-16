package com.seda.framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class HoversPage extends BasePage {


    public HoversPage(WebDriver driver) {
        super(driver);
    }
    public String getFirstUserName (){
        WebElement firstProfile  = driver.findElement(By.xpath(("//div[@class = 'figure'])[1]")));
        Actions actions = new Actions(driver);
        actions.moveToElement(firstProfile).perform();


        WebElement userNameElement = waitForVisibility(By.cssSelector(".figcaption h5"));


        return userNameElement.getText();

    }

    public String getUserName(int profileNumber){

        //toplam profil sayısını bul
        int profileCount = driver.findElements(By.cssSelector(".figure")).size();

        //hata fırlat
        if(profileNumber<1|| profileNumber>profileCount){
            throw new IllegalArgumentException("Geçersiz Profil sayısı "+profileNumber+ "Geçersiz Aralık "+profileCount );
        }


       //  // Parametreye göre profil elementini bul

        WebElement profile = driver.findElement(By.xpath("(//div[@class='figure'])[" + profileNumber+ "]"));


        Actions actions = new Actions(driver);
        actions.moveToElement(profile).perform();

        WebElement userName = waitForVisibility(By.xpath("(//div[@class='figcaption']//h5)[" + profileNumber+"1]"));


            return userName.getText();


    }
}
