package com.saucedemo.steps;

import com.saucedemo.pages.OrdenPage;
import net.thucydides.core.annotations.Step;
import org.fluentlenium.core.annotation.Page;
import org.junit.Assert;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class OrdenStep {

    @Page
    OrdenPage ordenPage;

    @Step("Verificar mensaje")
    public void verificarMensaje(String mensajeEsperado){
        WebDriverWait wait = new WebDriverWait(ordenPage.getDriver(), Duration.ofSeconds(10));
        wait.until(ExpectedConditions.presenceOfElementLocated(ordenPage.getLBL_TITULO()));
        String textoVisible = ordenPage.getDriver().findElement(ordenPage.getLBL_ESTADO_ORDEN()).getText();
        Assert.assertEquals(mensajeEsperado, textoVisible);
    }
}
