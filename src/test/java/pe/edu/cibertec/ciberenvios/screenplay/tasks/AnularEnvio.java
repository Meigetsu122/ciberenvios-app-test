package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import java.time.Duration;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static pe.edu.cibertec.ciberenvios.screenplay.ui.DetallePage.*;
import static pe.edu.cibertec.ciberenvios.screenplay.ui.RegistroPage.ACEPTAR;

public class AnularEnvio {

    public static Performable aceptandoElDialogo() {
        Duration espera = Duration.ofSeconds(20);
        return Task.where("{0} anula el envío y acepta el diálogo",
                Click.on(ANULAR),
                WaitUntil.the(ACEPTAR, isVisible()).forNoMoreThan(espera),
                Click.on(ACEPTAR),
                WaitUntil.the(ESTADO_CON_TEXTO.of("Anulado"), isVisible()).forNoMoreThan(espera)
        );
    }

    public static Performable sinPoderAnular() {
        return Task.where("{0} intenta anular el envío",
                Click.on(ANULAR),
                WaitUntil.the(ERROR_ANULAR, isVisible()).forNoMoreThan(Duration.ofSeconds(20))
        );
    }

    private AnularEnvio() {
    }
}