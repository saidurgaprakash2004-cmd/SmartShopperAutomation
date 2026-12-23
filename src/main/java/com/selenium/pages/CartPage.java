package com.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;

public class CartPage {
   static WebDriver driver;
   public CartPage(WebDriver driver)
   {
       this.driver=driver;
   }
   private static By lblCartTitle=By.xpath("//div[contains(text(),'Swag Labs')]");
   private static By lblCartItemNames=By.className("inventory_item_name");
   private static By lblCartItemPrices=By.className("inventory_item_price");
   private static By blCartItemQuantity=By.className("inventory_item_price");
   private static By btnRemoveItem=By.className("btn btn_secondary btn_small cart_button");
    private static By btnContinueShopping=By.id("continue-shopping");
    private static By btnCheckout=By.id("checkout");
    public static String cartTitle()
    {
        return driver.findElement(lblCartTitle).getText();
    }
    public static List<String> cartItems()
    {
        List<WebElement> items=driver.findElements(lblCartItemNames);
        List<String> itemNames=new ArrayList<>();
        for(WebElement item:items)
        {
            itemNames.add(item.getText());
        }return itemNames;
    }
    public static List<String> cartPrices()
    {
        List<WebElement> items=driver.findElements(lblCartItemPrices);
        List<String> itemNames=new ArrayList<>();
        for(WebElement item:items)
        {
            itemNames.add(item.getText());
        }return itemNames;
    }
    public static int itemQuantity()
    {
        List<WebElement> items=driver.findElements(blCartItemQuantity);
        return items.size();
    }
    public static void itemRemove(String s)
    {
        List<WebElement> items=driver.findElements(lblCartItemNames);
        List<WebElement> removeBtns=driver.findElements(btnRemoveItem);
        for(int i=0;i<items.size();i++)
        {
            if(items.get(i).getText().equals(s))
            {
                removeBtns.get(i).click();
            }
        }
    }
    public static void btnContinueShoppingClick()
    {
            driver.findElement(btnContinueShopping).click();
    }
    public static void btnCheckoutClick()
    {
        driver.findElement(btnCheckout).sendKeys(Keys.RETURN);
    }

}
