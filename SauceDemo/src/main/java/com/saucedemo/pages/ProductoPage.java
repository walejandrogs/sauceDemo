package com.saucedemo.pages;

import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;

public class ProductoPage extends PageObject {

    private By TITULO = By.xpath("//SPAN[@data-test=\"title\"]");
    private By FILTRO_PRODUCTOS = By.xpath("//select[@data-test='product-sort-container']");
    private By TARJETA_PRODUCTO = By.xpath("//div[@data-test=\"inventory-item\"]");
    public By getOPCION_FILTRO(String filtro){
      return By.xpath(String.format("//option[@value='%s']", filtro));
    }
    public By getPRODUCTO(int orden){
        return By.xpath(String.format("(//div[@data-test=\"inventory-item\"])[%s]",orden));
    }
    public By getLBL_PRODUCTO(int orden){
        return By.xpath(String.format("(//div[@class = \"inventory_item_description\"]//a)[%s]", orden));
    }
    public By getBOTON_AGREGAR_CARRITO(int orden){
        return By.xpath(String.format("(//div[@class = \"inventory_item_description\"]//button)[%s]",orden));
    }

    public By getTITULO() {
        return TITULO;
    }

    public By getFILTRO_PRODUCTOS() {
        return FILTRO_PRODUCTOS;
    }

    public By getTARJETA_PRODUCTO() {
        return TARJETA_PRODUCTO;
    }
}
