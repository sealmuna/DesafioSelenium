package pages;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class LoginPage {
    //variables
    private By txtUser = By.id("user-name");
    private By txtPassword = By.id("password");
    private By btnLogin = By.id("login-button");
    private By txtMensajeError = By.xpath("//h3[@data-test='error']");

    private WebDriver driver;

    public LoginPage(WebDriver driver){
        this.driver = driver;
    }

    public void  iniciarSesion(String user, String pass){
        //Ingresar datos para el login
        driver.findElement(txtUser).clear();
        driver.findElement(txtUser).sendKeys(user);
        driver.findElement(txtPassword).clear();
        driver.findElement(txtPassword).sendKeys(pass);

        //Dar click boton de login
        driver.findElement(btnLogin).click();


    }

    public String getMensajeError(){
        return driver.findElement(txtMensajeError).getText();
    }
}
