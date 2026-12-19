package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import pe.edu.cibertec.ciberenvios.screenplay.interactions.OcultarTeclado;

import static pe.edu.cibertec.ciberenvios.screenplay.interactions.EscribirSiHayValor.en;
import static pe.edu.cibertec.ciberenvios.screenplay.ui.LoginPage.*;

public class IniciarSesion {

    public static Performable con(String usuario, String clave) {
        return Task.where("{0} inicia sesión con el usuario '" + usuario + "'",
                en(USUARIO, usuario),
                en(CLAVE, clave),
                OcultarTeclado.siEstaVisible(),
                Click.on(INGRESAR)
        );
    }

    private IniciarSesion() {
    }
}