package com.ct.mobile.view;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileBy;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class HomePage {

    private final AppiumDriver driver;

    public HomePage(AppiumDriver driver) {
        this.driver = driver;
    }

    public boolean estaGaleriaCargada() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        List<WebElement> productos = wait.until(
                drv -> drv.findElements(By.xpath("//android.widget.FrameLayout[@content-desc='Container for fragments']/android.view.ViewGroup"))
        );
        return !productos.isEmpty();
    }

    public void seleccionarProducto() {

        WebElement recyclerView = driver.findElement(By.id("com.saucelabs.mydemoapp.android:id/productRV"));


        WebElement productoContenedor = recyclerView.findElement(By.xpath("./android.view.ViewGroup[1]"));


        WebElement productoClickeable = productoContenedor.findElement(By.id("com.saucelabs.mydemoapp.android:id/productIV"));


        productoClickeable.click();

    }


    public void agregarProductoAlCarrito() {
        WebElement btnCarrito = driver.findElement(MobileBy.AndroidUIAutomator(
                "new UiScrollable(new UiSelector().className(\"android.widget.ScrollView\")).scrollIntoView("
                        + "new UiSelector().resourceId(\"com.saucelabs.mydemoapp.android:id/cartBt\"))"
        ));
        btnCarrito.click();
    }





}
