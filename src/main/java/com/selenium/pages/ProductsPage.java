package com.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductsPage {
    static WebDriver driver;

    static private By lblProductsTitle=By.xpath("//*[@id=\"header_container\"]/div[2]/span");
    static private By ddlProductSort=By.className("product_sort_container");
    static private By lblProductNames=By.className("inventory_item_name ");
    static private By lblProductPrices=By.className("inventory_item_price");
    static private By lblProductDescription=By.className("inventory_item_desc");
    static private By btnAddToCart=By.id("add-to-cart-sauce-labs-backpack");
    static private By btnRemove=By.id("remove-sauce-labs-backpack");
    static private By lnkShoppingCart=By.className("shopping_cart_link");
    static private By lblCartBadge=By.className("shopping_cart_badge");
    static private By btnMenu=By.id("react-burger-menu-btn");
    public ProductsPage(WebDriver driver) {
        this.driver = driver;
    }
    public boolean productTitle(String pagefound){
        try{
            driver.findElement(lblProductsTitle);
            return true;

        } catch (Exception e) {

            return false;
        }
    }
    public void productsSort(String products_sort){

        driver.findElement(ddlProductSort).click();
    }
    public void productName(String product_Name){
        driver.findElement(lblProductNames).getText();
    }
    public void productPrice(String product_Price){
        driver.findElement(lblProductPrices).getText();
    }
    public void productDescription(String product_Description){
        driver.findElement(lblProductDescription).getText();
    }
    public void addtoCart(String addto_Cart){
        driver.findElement(btnAddToCart).click();
    }
    public void remove(String remove){
        driver.findElement(btnRemove).click();
    }
    public void shoppingCart(String shopping_Cart){
        driver.findElement(lnkShoppingCart).click();
    }
    public void cartBadge(String cart_Badge){
        driver.findElement(lblCartBadge).getText();
    }
    public void menu(String menu){
        driver.findElement(btnMenu).click();
    }
}