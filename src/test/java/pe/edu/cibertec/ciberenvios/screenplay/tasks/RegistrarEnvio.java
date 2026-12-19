package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.conditions.Check;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.interactions.OcultarTeclado;
import pe.edu.cibertec.ciberenvios.screenplay.ui.ConstanciaPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.InicioPage;

import java.time.Duration;
import java.util.Map;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static pe.edu.cibertec.ciberenvios.screenplay.ui.RegistroPage.*;

public class RegistrarEnvio {

    public static Performable con(Map<String, String> datos) {
        String destino = datos.get("destino");
        String direccion = datos.getOrDefault("direccion", "");
        String cupon = datos.getOrDefault("cupon", "");
        Duration espera = Duration.ofSeconds(20);

        return Task.where("{0} registra un envío a " + destino,
                Click.on(InicioPage.ENVIAR),
                WaitUntil.the(DESTINO, isVisible()).forNoMoreThan(espera),
                Click.on(DESTINO),
                WaitUntil.the(CIUDAD.of(destino), isVisible()).forNoMoreThan(espera),
                Click.on(CIUDAD.of(destino)),
                Enter.theValue(datos.get("peso")).into(PESO),
                OcultarTeclado.siEstaVisible(),
                Click.on(OPCION.of(datos.get("servicio"))),
                Click.on(CONTINUAR),

                WaitUntil.the(DESTINATARIO, isVisible()).forNoMoreThan(espera),
                Enter.theValue(datos.get("destinatario")).into(DESTINATARIO),
                Enter.theValue(datos.get("dni")).into(DNI),
                Enter.theValue(datos.get("celular")).into(CELULAR),
                OcultarTeclado.siEstaVisible(),
                Click.on(OPCION.of(datos.get("entrega"))),
                Check.whether(!direccion.isBlank()).andIfSo(
                        WaitUntil.the(DIRECCION, isVisible()).forNoMoreThan(espera),
                        Enter.theValue(direccion).into(DIRECCION),
                        OcultarTeclado.siEstaVisible()
                ),
                Click.on(CONTINUAR),

                WaitUntil.the(TOTAL, isVisible()).forNoMoreThan(espera),
                Check.whether(!cupon.isBlank()).andIfSo(
                        Enter.theValue(cupon).into(CUPON),
                        OcultarTeclado.siEstaVisible(),
                        Click.on(APLICAR),
                        WaitUntil.the(CUPON_APLICADO, isVisible()).forNoMoreThan(espera)
                ),
                Click.on(OPCION.of(datos.get("pago"))),
                Click.on(CONTINUAR),
                WaitUntil.the(ACEPTAR, isVisible()).forNoMoreThan(espera),
                Click.on(ACEPTAR),
                WaitUntil.the(ConstanciaPage.CONFIRMACION, isVisible()).forNoMoreThan(espera)
        );
    }

    private RegistrarEnvio() {
    }
}