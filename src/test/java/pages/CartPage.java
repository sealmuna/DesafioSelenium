package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage {
    //variables
    private By txtTitle = By.xpath("//span[text()='Your Cart']");
    private By cartItemName = By.xpath("//div[text()='Sauce Labs Backpack']");
    private By btnCheckout = By.id("checkout");

    private WebDriver driver;

    public CartPage(WebDriver driver){
        this.driver = driver;
    }

    public String getTituloCarrito(){
        //retorna texto titulo Your Cart
        return driver.findElement(txtTitle).getText();
    }

    public String getNombreItem(){
        return driver.findElement(cartItemName).getText();
    }

    public void realizarCheckout(){
        driver.findElement(btnCheckout).click();
    }
}
