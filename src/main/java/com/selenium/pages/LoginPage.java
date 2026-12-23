package com.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    static WebDriver driver;

    static private By txtUsername = By.id("user-name");
    static private By txtPassword  = By.id("password");
    static private By btnLogin = By.id("login-button");
    static private By lblErrorMessage=By.xpath("lblErrorMessage");
    static private By btnErrorClose=By.xpath("//*[@id=\"login_button_container\"]/div/form/div[3]/h3/button/svg");


    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }
     public void enterUsername(String username){
        driver.findElement(txtUsername).sendKeys(username);
    }

     public void enterPassword(String password){
        driver.findElement(txtPassword).sendKeys(password);
   }
     public void clickLoginButton(String login){
        driver.findElement(btnLogin).click();
   }
     public boolean errorMessage(String error){
        try {
            driver.findElement(lblErrorMessage);
            return true;
        }catch (Exception e) {
            return  false;
        }
   }
     public void closeErrorMessage(String close_error){
        driver.findElement(btnErrorClose).click();
   }


}
