package com.saucedemo.pages;

import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;

public class OrdenPage extends PageObject {
    private By LBL_TITULO = By.xpath("//span[@data-test=\"title\"]");
    private By LBL_ESTADO_ORDEN = By.xpath("//h2[@data-test=\"complete-header\"]");

    public By getLBL_TITULO() {
        return LBL_TITULO;
    }

    public By getLBL_ESTADO_ORDEN() {
        return LBL_ESTADO_ORDEN;
    }
}
