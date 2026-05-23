package com.saucedemo.pages;

import net.thucydides.core.pages.PageObject;
import org.openqa.selenium.By;

public class LoginPage  extends PageObject {
    private By LOGO = By.xpath("//div[@class = \"login_logo\"]");
    private By INPUT_USERNAME = By.id("user-name");
    private By INPUT_PASSWORD = By.id("password");
    private By BTN_LOGIN = By.id("login-button");


    public By getLOGO() {
        return LOGO;
    }

    public By getINPUT_USERNAME() {
        return INPUT_USERNAME;
    }

    public By getINPUT_PASSWORD() {
        return INPUT_PASSWORD;
    }

    public By getBTN_LOGIN() {
        return BTN_LOGIN;
    }
}
