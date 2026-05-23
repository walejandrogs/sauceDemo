package com.saucedemo.pages;

import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;

public class FormularioPage extends PageObject {
    private By LBL_TITULO = By.xpath("//span[@data-test=\"title\"]");
    private By INPUT_FIRST_NAME = By.xpath("//input[@id=\"first-name\"]");
    private By INPUT_LAST_NAME = By.xpath("//input[@id=\"last-name\"]");
    private By INPUT_CODIGO_POSTAL = By.xpath("//input[@id=\"postal-code\"]");
    private By BTN_CONTINUAR = By.xpath("//input[@id=\"continue\"]");

    public By getINPUT_FIRST_NAME() {
        return INPUT_FIRST_NAME;
    }

    public By getINPUT_LAST_NAME() {
        return INPUT_LAST_NAME;
    }

    public By getINPUT_CODIGO_POSTAL() {
        return INPUT_CODIGO_POSTAL;
    }

    public By getBTN_CONTINUAR() {
        return BTN_CONTINUAR;
    }

    public By getLBL_TITULO() {
        return LBL_TITULO;
    }
}
