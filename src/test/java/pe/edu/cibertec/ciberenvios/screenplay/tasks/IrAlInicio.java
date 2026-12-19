package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.ui.ConstanciaPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.InicioPage;

import java.time.Duration;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class IrAlInicio {

    public static Performable desdeLaConstancia() {
        return Task.where("{0} sale de la constancia hacia el inicio",
                Click.on(ConstanciaPage.IR_INICIO),
                WaitUntil.the(InicioPage.CODIGO, isVisible()).forNoMoreThan(Duration.ofSeconds(20))
        );
    }

    private IrAlInicio() {
    }
}