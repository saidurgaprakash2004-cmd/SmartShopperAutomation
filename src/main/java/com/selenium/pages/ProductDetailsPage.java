package com.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

public class ProductDetailsPage {
    static WebDriver driver;
    public ProductDetailsPage(WebDriver driver)
    {
       this.driver =driver;
    }
    static private final By blProductName=By.xpath("//*[@id='inventory_item_container']/div/div/div[2]/div[1]");
    static private final By blProductDescription=By.xpath("//*[@id='inventory_item_container']/div/div/div[2]/div[2]");
    static private final By blProductPrice=By.xpath("//*[@id='inventory_item_container']/div/div/div[2]/div[3]");
    static private final By btnAddToCart=By.xpath("//*[@id='add-to-cart']");
    static private final By btnBackToProducts=By.xpath("//*[@id='back-to-products']");
    static private final By btnRemove=By.xpath("//*[@id='remove']");
    public static String getProductName()
    {
        return driver.findElement(blProductName).getText();
    }
    public static String getProductDescription()
    {
        return driver.findElement(blProductDescription).getText();
    }
    public static String getProductPrice()
    {
        return driver.findElement(blProductPrice).getText();
    }
    public static void btnClick()
    {
        driver.findElement(btnAddToCart).sendKeys(Keys.RETURN);
    }
    public static void setBtnBackToProductsPage()
    {
        driver.findElement(btnBackToProducts).click();
    }
    public static void clickOnRemoveBtn()
    {
        driver.findElement(btnRemove).click();
    }
    public static boolean addToCart(String s)
    {
       try{
           driver.findElement(btnAddToCart).click();
           return true;
       }
       catch(Exception e)
       {
           return false;
       }
    }
    public static boolean removeFromCart(String s)
    {
        try{
            driver.findElement(btnRemove).click();
            return true;
        }
        catch(Exception e)
        {
            return false;
        }
    }
}
