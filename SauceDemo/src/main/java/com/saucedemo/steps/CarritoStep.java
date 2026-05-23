package com.saucedemo.steps;

import com.saucedemo.pages.CarritoPage;
import net.serenitybdd.screenplay.waits.WaitUntil;
import net.thucydides.core.annotations.Step;
import org.fluentlenium.core.annotation.Page;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CarritoStep {

    @Page
    CarritoPage carritoPage;

    @Step("Iniciar Checkout")
    public void iniciarCheckout(){
        carritoPage.getDriver().findElement(carritoPage.getBTN_CARRITO()).click();
        WebDriverWait wait = new WebDriverWait(carritoPage.getDriver(), Duration.ofSeconds(10));
        wait.until(ExpectedConditions.presenceOfElementLocated(carritoPage.getLBL_TITULO()));
        carritoPage.getDriver().findElement(carritoPage.getBTN_CHECKOUT()).click();
    }
}
