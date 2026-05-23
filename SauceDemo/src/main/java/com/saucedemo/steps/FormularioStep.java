package com.saucedemo.steps;

import com.saucedemo.pages.FormularioPage;
import net.thucydides.core.annotations.Step;
import org.fluentlenium.core.annotation.Page;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class FormularioStep {
    @Page
    FormularioPage formularioPage;

    @Step("Completar Formulario")
    public void completarFormulario(String nombre, String apellido, String codigoPostal){
        WebDriverWait wait = new WebDriverWait(formularioPage.getDriver(), Duration.ofSeconds(10));
        wait.until(ExpectedConditions.presenceOfElementLocated(formularioPage.getLBL_TITULO()));
        formularioPage.getDriver().findElement(formularioPage.getINPUT_FIRST_NAME()).sendKeys(nombre);
        formularioPage.getDriver().findElement(formularioPage.getINPUT_LAST_NAME()).sendKeys(apellido);
        formularioPage.getDriver().findElement(formularioPage.getINPUT_CODIGO_POSTAL()).sendKeys(codigoPostal);
        formularioPage.getDriver().findElement(formularioPage.getBTN_CONTINUAR()).click();
    }
}
