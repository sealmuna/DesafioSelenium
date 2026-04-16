package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutOverviewPage {
    //variables
    private By txtTitle = By.xpath("//span[text()='Checkout: Overview']");
    private By btnFinish = By.id("finish");
    private By confirmationMsg = By.className("complete-header");
    private By txtTitleComplete = By.xpath("//span[text()='Checkout: Complete!']");


    private WebDriver driver;

    public CheckoutOverviewPage(WebDriver driver){
        this.driver = driver;
    }

    public String getTituloCheckoutOverview(){
        //retorna texto titulo Checkout: Overview
        return driver.findElement(txtTitle).getText();
    }

    public void finalizar(){
        driver.findElement(btnFinish).click();
    }

    public String getMensajeConfirmacion(){
        return driver.findElement(confirmationMsg).getText();
    }

    public String getTituloCheckoutComplete(){
        //retorna texto titulo Checkout: Complete!
        return driver.findElement(txtTitleComplete).getText();
    }
}