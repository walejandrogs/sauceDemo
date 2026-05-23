package com.saucedemo.pages;

import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;

public class CarritoPage extends PageObject {
    private By LBL_TITULO = By.xpath("//span[@data-test=\"title\"]");
    private By BTN_CARRITO = By.xpath("//a[@data-test=\"shopping-cart-link\"]");
    private By BTN_CHECKOUT = By.xpath("//button[@data-test=\"checkout\"]");

    public By getLBL_TITULO() {
        return LBL_TITULO;
    }

    public By getBTN_CARRITO() {
        return BTN_CARRITO;
    }

    public By getBTN_CHECKOUT() {
        return BTN_CHECKOUT;
    }
}
