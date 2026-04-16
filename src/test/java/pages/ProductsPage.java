package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

import java.util.Random;

public class ProductsPage {
    //variables
    private By txtTitle = By.xpath("//span[text()='Products']");
    private By addBackPack = By.id("add-to-cart-sauce-labs-backpack");
    private By iconCart = By.className("shopping_cart_link");
    private By dropOrder = By.className("product_sort_container");
    private By price = By.className("inventory_item_price");
    private String randomProducts = "(//button[@class='btn btn_primary btn_small btn_inventory '])";

    private WebDriver driver;

    public ProductsPage(WebDriver driver){
        this.driver = driver;
    }

    public String getTituloProductos(){
        //retorna texto titulo Products
        return driver.findElement(txtTitle).getText();
    }

    public void agregarPrimerProducto(){
        //agregar primer producto Sauce Labs Backpack
        driver.findElement(addBackPack).click();
    }

    public void irAlCarrito(){
        //Click en el icono del carrito
        driver.findElement(iconCart).click();
    }

    public void seleccionarOrdenProductos(String opcion){
        //desplegar lista de orden
        Select dropdown = new Select(driver.findElement(dropOrder));

        //seleccionar opcion de orden
        dropdown.selectByVisibleText(opcion);
    }

    public double getPrecioPrimerProducto(){
        //limpiar precio
        String precio = driver.findElements(price).get(0).getText().replace("$","");
        return Double.parseDouble(precio);
    }

    public double getPrecioUltimoProducto(){
        //cantidad de elementos
        int size = driver.findElements(price).size();
        //limpiar precio
        String precio = driver.findElements(price).get(size-1).getText().replace("$","");
        return Double.parseDouble(precio);
    }

    public void agregarProductoRandomCarrito(){
        //generar numero random dentro del rango de la cantidad de productos
        Random random = new Random();
        int valRandom = random.nextInt(driver.findElements(By.xpath(randomProducts)).size()) + 1;

        //seleccionar producto random
        driver.findElement(By.xpath(randomProducts+"["+valRandom+"]")).click();
    }
}
