package pe.edu.cibertec.ciberenvios.screenplay.stepdefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.ensure.Ensure;
import pe.edu.cibertec.ciberenvios.screenplay.questions.ElDetalle;
import pe.edu.cibertec.ciberenvios.screenplay.questions.ElMapa;
import pe.edu.cibertec.ciberenvios.screenplay.questions.LaConstancia;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.IrAlInicio;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.RastrearEnvio;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.RegistrarEnvio;

import java.util.Map;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static pe.edu.cibertec.ciberenvios.screenplay.stepdefinitions.ClavesMemoria.CODIGO_ENVIO;

public class EnviosSteps {

    @When("registra un envío con los siguientes datos")
    public void registraUnEnvio(Map<String, String> datos) {
        Actor actor = theActorInTheSpotlight();
        actor.attemptsTo(RegistrarEnvio.con(datos));
        actor.remember(CODIGO_ENVIO, actor.asksFor(LaConstancia.codigo()));
    }

    @Then("debería recibir una constancia por {string}")
    public void deberiaRecibirUnaConstancia(String monto) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(LaConstancia.monto()).isEqualTo(monto)
        );
    }

    @When("rastrea el envío con el código recibido")
    public void rastreaElEnvioConElCodigoRecibido() {
        Actor actor = theActorInTheSpotlight();
        String codigo = actor.recall(CODIGO_ENVIO);
        actor.attemptsTo(
                IrAlInicio.desdeLaConstancia(),
                RastrearEnvio.conElCodigo(codigo)
        );
    }

    @Then("el envío debería estar {string}")
    public void elEnvioDeberiaEstar(String estado) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(ElDetalle.estado()).isEqualTo(estado)
        );
    }

    @Then("el detalle debería mostrar el código de la constancia")
    public void elDetalleDeberiaMostrarElCodigo() {
        Actor actor = theActorInTheSpotlight();
        String codigo = actor.recall(CODIGO_ENVIO);
        actor.attemptsTo(Ensure.that(ElDetalle.codigo()).isEqualTo(codigo));
    }

    @Then("debería ver el mapa de la ruta")
    public void deberiaVerElMapaDeLaRuta() {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(ElMapa.enPantalla()).isEqualTo("visible")
        );
    }
}