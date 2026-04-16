package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage {
    //variables
    private By txtTitle = By.xpath("//span[text()='Checkout: Your Information']");
    private By firstName = By.id("first-name");
    private By lastName = By.id("last-name");
    private By postalCode = By.id("postal-code");
    private By btnContinue = By.id("continue");

    private WebDriver driver;

    public CheckoutPage(WebDriver driver){
        this.driver = driver;
    }

    public String getTituloCheckout(){
        //retorna texto titulo Checkout: Your Information
        return driver.findElement(txtTitle).getText();
    }

    public void completarFormulario(String nombre, String apellido, String codigoPostal){
        //limpiar input y completar formulario
        driver.findElement(firstName).clear();
        driver.findElement(firstName).sendKeys(nombre);
        driver.findElement(lastName).clear();
        driver.findElement(lastName).sendKeys(apellido);
        driver.findElement(postalCode).clear();
        driver.findElement(postalCode).sendKeys(codigoPostal);

        //Continuar
        driver.findElement(btnContinue).click();
    }
}