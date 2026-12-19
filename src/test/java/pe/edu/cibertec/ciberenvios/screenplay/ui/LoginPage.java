package pe.edu.cibertec.ciberenvios.screenplay.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;

public class LoginPage {

    public static final Target TITULO = Target.the("título del login")
            .located(AppiumBy.id("lbl_titulo_login"));

    public static final Target USUARIO = Target.the("campo usuario")
            .located(AppiumBy.id("inp_usuario"));

    public static final Target CLAVE = Target.the("campo contraseña")
            .located(AppiumBy.id("inp_clave"));

    public static final Target INGRESAR = Target.the("botón Ingresar")
            .located(AppiumBy.id("btn_ingresar"));

    public static final Target ERROR = Target.the("mensaje de error del login")
            .located(AppiumBy.xpath("//*[@resource-id='edu.pe.cibertec.ciberenvios:id/err_usuario' "
                    + "or @resource-id='edu.pe.cibertec.ciberenvios:id/err_clave' "
                    + "or @resource-id='edu.pe.cibertec.ciberenvios:id/err_login']"));
}