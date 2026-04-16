package test;

import com.sun.org.glassfish.gmbal.Description;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import pages.*;


public class LoginTest {
    //variables
    WebDriver driver;
    String PATH_DRIVER = "./src/test/resources/driver/msedgedriver.exe";
    String TYPE_DRIVER = "webdriver.edge.driver";
    String URL = "https://www.saucedemo.com/";

    LoginPage login;
    ProductsPage products;
    CartPage cart;
    CheckoutPage checkout;
    CheckoutOverviewPage checkoutOverview;

    @Before
    public void setUp(){
        System.setProperty(TYPE_DRIVER,PATH_DRIVER);
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.get(URL);
        login = new LoginPage(driver);
        products = new ProductsPage(driver);
        cart = new CartPage(driver);
        checkout = new CheckoutPage(driver);
        checkoutOverview = new CheckoutOverviewPage(driver);
    }

    @Test
    @Description("Script #1: Agregar item al carrito")
    public void agregarItemCarrito() {
        //realizar login
        login.iniciarSesion("standard_user","secret_sauce");

        //comprobar login correcto
        Assert.assertEquals("Products",products.getTituloProductos());
        System.out.println("Se redirecciona correctamente a la page de " + products.getTituloProductos());

        //agregar primer producto Sauce Labs Backpack
        products.agregarPrimerProducto();

        //dirigirse al carrito
        products.irAlCarrito();

        //comprobar redireccionamiento correcto al carrito
        Assert.assertEquals("Your Cart",cart.getTituloCarrito());
        System.out.println("Se redirecciona correctamente a la page de " + cart.getTituloCarrito());

        //nombre del producto del carrito
        Assert.assertEquals("Sauce Labs Backpack", cart.getNombreItem());
        System.out.println("El producto del carrito es: " + cart.getNombreItem());

    }

    @Test
    @Description("Script de Prueba #2: Validación de Login Inválido")
    public void validacionLoginInvalido(){
        //realizar login
        login.iniciarSesion("locked_out_user","secret_sauce");

        //verificación mensaje de error
        Assert.assertTrue(login.getMensajeError().contains("Epic sadface: Sorry, this user has been locked out."));
        System.out.println("El mensaje de error es: " + login.getMensajeError());
    }

    @Test
    @Description("Script #3: Ordenamiento de Productos")
    public void ordenamientoProductos(){
        //variables
        double primerPrecio = 0;
        double ultimoPrecio = 0;

        //realizar login
        login.iniciarSesion("standard_user","secret_sauce");

        //comprobar login correcto
        Assert.assertEquals("Products",products.getTituloProductos());
        System.out.println("Se redirecciona correctamente a la page de " + products.getTituloProductos());

        //ordenar productos demayor a menor
        products.seleccionarOrdenProductos("Price (high to low)");

        //primer precio
        primerPrecio = products.getPrecioPrimerProducto();
        System.out.println("El primer precio es: " + primerPrecio);

        //ultimo precio
        ultimoPrecio = products.getPrecioUltimoProducto();
        System.out.println("El ultimo precio es: " + ultimoPrecio);

        //condicion primer precio mayot que el ultimo
        Assert.assertTrue(primerPrecio > ultimoPrecio);
    }

    @Test
    @Description("Script #4: Flujo Completo de Compra")
    public void flujoCompletoCompra(){
        //realizar login
        login.iniciarSesion("standard_user","secret_sauce");
        //comprobar login correcto
        Assert.assertEquals("Products",products.getTituloProductos());
        System.out.println("Se redirecciona correctamente a la page de " + products.getTituloProductos());

        //Agregar producto random al carrito
        products.agregarProductoRandomCarrito();

        //dirigirse al carrito
        products.irAlCarrito();

        //comprobar redireccionamiento correcto al carrito
        Assert.assertEquals("Your Cart",cart.getTituloCarrito());
        System.out.println("Se redirecciona correctamente a la page de " + cart.getTituloCarrito());

        //click boton checkout
        cart.realizarCheckout();

        //comprobar redireccionamiento correcto al checkout
        Assert.assertEquals("Checkout: Your Information",checkout.getTituloCheckout());
        System.out.println("Se redirecciona correctamente a la page de " + checkout.getTituloCheckout());

        //completar formulario y dar click en boton continuar
        checkout.completarFormulario("Sebastian","Almuna","12345");

        //comprobar redireccionamiento correcto al checkout overview
        Assert.assertEquals("Checkout: Overview",checkoutOverview.getTituloCheckoutOverview());
        System.out.println("Se redirecciona correctamente a la page de " + checkoutOverview.getTituloCheckoutOverview());

        //click en boton finish
        checkoutOverview.finalizar();

        //comprobar redireccionamiento correcto al checkout complete
        Assert.assertEquals("Checkout: Complete!",checkoutOverview.getTituloCheckoutComplete());
        System.out.println("Se redirecciona correctamente a la page de " + checkoutOverview.getTituloCheckoutComplete());

        //comprobar mensaje
        Assert.assertEquals("Thank you for your order!", checkoutOverview.getMensajeConfirmacion());
    }

    @After
    public void tearDown(){
        driver.quit();
    }

}
