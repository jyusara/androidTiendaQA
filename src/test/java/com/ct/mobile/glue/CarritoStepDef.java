package com.ct.mobile.glue;

import com.ct.mobile.config.MobileDriverManager;
import com.ct.mobile.view.HomePage;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;

import io.appium.java_client.AppiumDriver;
import io.cucumber.java.en.When;

import static org.junit.Assert.assertEquals;

public class CarritoStepDef {

    private final AppiumDriver driver = MobileDriverManager.getDriver();
    private final HomePage home = new HomePage(driver);

    @Given("estoy en la aplicación de SauceLabs")
    public void abrirAplicacion() {
        System.out.println("Aplicación abierta");
    }

    @And("valido que carguen correctamente los productos en la galeria")
    public void validarGaleria() {
        HomePage home = new HomePage(MobileDriverManager.getDriver());
        boolean cargada = home.estaGaleriaCargada();
        assertEquals("La galería no cargó", true, cargada);
        System.out.println("Galería cargada correctamente");
    }

    @When("selecciono un producto")
    public void seleccionarProducto() {
        home.seleccionarProducto();
    }


    @And("agrego el producto al carrito")
    public void agregoElProductoAlCarrito() {
        home.agregarProductoAlCarrito();
        System.out.println("Producto agregado al carrito");
    }
}
