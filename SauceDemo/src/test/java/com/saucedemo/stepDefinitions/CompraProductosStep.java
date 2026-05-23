package com.saucedemo.stepDefinitions;
import com.saucedemo.steps.*;
import com.saucedemo.utils.Excel;
import com.saucedemo.utils.FiltrosEnum;
import io.cucumber.java.es.*;
import net.thucydides.core.annotations.Steps;
import java.util.List;
import static com.saucedemo.utils.ExcelConfig.*;

public class CompraProductosStep {
    private List<String> nombresProductos;
    @Steps
    LoginStep loginStep;

    @Steps
    ProductoStep productoStep;
    @Steps
    CarritoStep carritoStep;
    @Steps
    FormularioStep formularioStep;
    @Steps
    RevisionGeneralStep revisionGeneralStep;
    @Steps
    OrdenStep ordenStep;

    @Dado("que el usuario se encuentra logueado en la pagina de SauceDemo")
    public void queElUsuarioSeEncuentraLogueadoEnLaPaginaDeSauceDemo() {
        loginStep.cargarURL();
        loginStep.inicioSesion(
                Excel.readByHeader(EXCEL_PATH,EXCEL_SHEET,1,COLUMN_NOMBRE_USUARIO),
                Excel.readByHeader(EXCEL_PATH,EXCEL_SHEET,1,COLUMN_CONTRASENA));
    }
    @Cuando("filtra los productos, agrega los productos al carrito")
    public void filtraLosProductosAgregaLosProductosAlCarrito() {


        productoStep.filtrarProductos(FiltrosEnum.mapFromExcel(Excel.readByHeader(EXCEL_PATH,EXCEL_SHEET,1,COLUMN_FILTRO)));
        nombresProductos = productoStep.seleccionarProductos(Excel.readByHeader(EXCEL_PATH,EXCEL_SHEET,1,COLUMN_CANTIDAD));
    }
    @Cuando("se dirige al carrito para iniciar el checkout")
    public void seDirigeAlCarritoParaIniciarElCheckout() {
        carritoStep.iniciarCheckout();
    }
    @Cuando("completa el formulario de información")
    public void completaElFormularioDeInformación() {
        formularioStep.completarFormulario(
                Excel.readByHeader(EXCEL_PATH,EXCEL_SHEET,1,COLUMN_NOMBRE),
                Excel.readByHeader(EXCEL_PATH,EXCEL_SHEET,1,COLUMN_APELLIDO),
                Excel.readByHeader(EXCEL_PATH,EXCEL_SHEET,1,COLUMN_CODIGO_POSTAL)
        );
    }
    @Entonces("continua a la pagina de revisión generaldebería ver que los productos agregados están presentes en el resumen y finaliza la compra")
    public void continuaALaPaginaDeRevisiónGeneraldeberíaVerQueLosProductosAgregadosEstánPresentesEnElResumenYFinalizaLaCompra() {
        revisionGeneralStep.revisionGeneral(nombresProductos);
    }
    @Entonces("debería ver el mensaje de confirmación")
    public void deberíaVerElMensajeDeConfirmación() {
        ordenStep.verificarMensaje(Excel.readByHeader(EXCEL_PATH,EXCEL_SHEET,1,COLUMN_MENSAJE));
    }


}
