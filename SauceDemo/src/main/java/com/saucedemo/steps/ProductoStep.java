package com.saucedemo.steps;

import com.saucedemo.pages.ProductoPage;
import net.thucydides.core.annotations.Step;
import org.fluentlenium.core.annotation.Page;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class ProductoStep {

    @Page
    ProductoPage productoPage;

    @Step("Filtrar productos")
    public void filtrarProductos(String filtro){
        WebDriverWait wait = new WebDriverWait(productoPage.getDriver(), Duration.ofSeconds(10));
        wait.until(ExpectedConditions.presenceOfElementLocated(productoPage.getTITULO()));
        productoPage.getDriver().findElement(productoPage.getFILTRO_PRODUCTOS()).click();
        productoPage.getDriver().findElement(productoPage.getOPCION_FILTRO(filtro)).click();
    }

    @Step("Seleccionar Productos")
    public List<String> seleccionarProductos(String cantidad){
        List<String> nombresProductos = new ArrayList<>();
        int numeroProductos = Integer.parseInt(cantidad);
        List<WebElement> cantidadProductos = productoPage.getDriver().findElements(productoPage.getTARJETA_PRODUCTO());

        if(numeroProductos > cantidadProductos.size()){
            throw new IllegalArgumentException(
                    "¡Error! Se solicitaron " + numeroProductos + " productos, pero la página solo tiene " + cantidadProductos.size()
            );
        }

        for(int i=1; i<=numeroProductos; i++){
            WebDriverWait wait = new WebDriverWait(productoPage.getDriver(), Duration.ofSeconds(10));
            wait.until(ExpectedConditions.presenceOfElementLocated(productoPage.getPRODUCTO(i)));
            String nombreProducto = productoPage.getDriver().findElement(productoPage.getLBL_PRODUCTO(i)).getText();
            productoPage.getDriver().findElement(productoPage.getBOTON_AGREGAR_CARRITO(i)).click();
            nombresProductos.add(nombreProducto);

        }
        return nombresProductos;

    }


}
