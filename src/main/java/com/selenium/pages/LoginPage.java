
package com.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    private WebDriver driver;

    // Locators
    private By txtUsername = By.id("user-name");
    private By txtPassword = By.id("password");
    private By btnLogin = By.id("login-button");

    private By lblErrorMessage =
            By.cssSelector("[data-test='error']");

    private By btnErrorClose =
            By.cssSelector("[data-test='error-button']");

    // Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    // Enter username
    public void enterUsername(String username) {
        driver.findElement(txtUsername).sendKeys(username);
    }

    // Enter password
    public void enterPassword(String password) {
        driver.findElement(txtPassword).sendKeys(password);
    }

    // Click login
    public void clickLoginButton() {
        driver.findElement(btnLogin).click();
    }

    // Verify error message visibility
    public boolean errorMessage() {
        try {
            return driver.findElement(lblErrorMessage).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    // Get error message text
    public String getErrorMessageText() {
        return driver.findElement(lblErrorMessage).getText();
    }

    // Close error message
    public void closeErrorMessage() {
        driver.findElement(btnErrorClose).click();
    }
}
