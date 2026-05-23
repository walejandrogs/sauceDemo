package com.saucedemo.steps;
import com.saucedemo.pages.RevisionGeneralPage;
import net.thucydides.core.annotations.Step;
import org.assertj.core.api.Assertions;
import org.fluentlenium.core.annotation.Page;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class RevisionGeneralStep {

    @Page
    RevisionGeneralPage revisionGeneralPage;

    @Step("Revision general")
    public void revisionGeneral(List<String> nombresProductos){
        WebDriverWait wait = new WebDriverWait(revisionGeneralPage.getDriver(), Duration.ofSeconds(10));
        wait.until(ExpectedConditions.presenceOfElementLocated(revisionGeneralPage.getLBL_TITULO()));
        for(String nombreProducto:nombresProductos){
            boolean isVisible = revisionGeneralPage.getDriver().findElement(revisionGeneralPage.getLBL_PRODUCTO(nombreProducto)).isDisplayed();
            Assertions.assertThat(isVisible).as("El producto debe ser visible", nombreProducto).isTrue();
        }
        revisionGeneralPage.getDriver().findElement(revisionGeneralPage.getBTN_FINALIZAR()).click();
    }

}
