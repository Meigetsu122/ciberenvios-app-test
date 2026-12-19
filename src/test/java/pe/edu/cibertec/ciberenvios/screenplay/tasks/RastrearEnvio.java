package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.interactions.OcultarTeclado;
import pe.edu.cibertec.ciberenvios.screenplay.ui.DetallePage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.InicioPage;

import java.time.Duration;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class RastrearEnvio {

    public static Performable conElCodigo(String codigo) {
        return Task.where("{0} rastrea el envío " + codigo,
                Enter.theValue(codigo).into(InicioPage.CODIGO),
                OcultarTeclado.siEstaVisible(),
                Click.on(InicioPage.RASTREAR),
                WaitUntil.the(DetallePage.ESTADO, isVisible()).forNoMoreThan(Duration.ofSeconds(20))
        );
    }

    private RastrearEnvio() {
    }
}