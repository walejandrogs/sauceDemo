package com.saucedemo.steps;

import com.saucedemo.pages.LoginPage;
import org.fluentlenium.core.annotation.Page;
import net.thucydides.core.annotations.Step;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginStep {
    @Page
    LoginPage loginPage;

    @Step("Cargar url")
    public void cargarURL(){
        loginPage.openUrl("https://www.saucedemo.com/");
    }

    @Step("Inicio Sesion")
    public void inicioSesion(String userName, String password){
        WebDriverWait wait = new WebDriverWait(loginPage.getDriver(), Duration.ofSeconds(10));
        wait.until(ExpectedConditions.presenceOfElementLocated(loginPage.getLOGO()));
        loginPage.getDriver().findElement(loginPage.getINPUT_USERNAME()).sendKeys(userName);
        loginPage.getDriver().findElement(loginPage.getINPUT_PASSWORD()).sendKeys(password);
        loginPage.getDriver().findElement(loginPage.getBTN_LOGIN()).click();
    }
}
