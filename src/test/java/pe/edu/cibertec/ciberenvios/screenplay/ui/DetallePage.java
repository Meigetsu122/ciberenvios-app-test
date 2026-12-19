package pe.edu.cibertec.ciberenvios.screenplay.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;

public class DetallePage {

    public static final Target ESTADO = Target.the("estado del envío")
            .located(AppiumBy.id("lbl_estado"));

    public static final Target ESTADO_CON_TEXTO = Target.the("estado {0}")
            .locatedBy("//*[@resource-id='edu.pe.cibertec.ciberenvios:id/lbl_estado' and @text='{0}']");

    public static final Target CODIGO = Target.the("código del detalle")
            .located(AppiumBy.id("lbl_codigo"));

    public static final Target MAPA = Target.the("bloque del mapa")
            .located(AppiumBy.id("bloque_mapa"));

    public static final Target ANULAR = Target.the("botón Anular envío")
            .located(AppiumBy.id("btn_anular"));

    public static final Target ERROR_ANULAR = Target.the("mensaje de anulación")
            .located(AppiumBy.id("err_anular"));

    private DetallePage() {
    }
}