package com.saucedemo.pages;
import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;

public class RevisionGeneralPage extends PageObject {
    private By LBL_TITULO = By.xpath("//span[@data-test=\"title\"]");

    private By BTN_FINALIZAR = By.xpath("//button[@id=\"finish\"]");

    public By getLBL_PRODUCTO(String nombreProducto){
        return By.xpath(String.format("//div[@data-test=\"inventory-item-name\" and contains(text(),\"%s\")]",nombreProducto));
    }

    public By getLBL_TITULO() {
        return LBL_TITULO;
    }

    public By getBTN_FINALIZAR() {
        return BTN_FINALIZAR;
    }
}
