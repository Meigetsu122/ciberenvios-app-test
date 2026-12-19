package pe.edu.cibertec.ciberenvios.screenplay.stepdefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.ensure.Ensure;
import pe.edu.cibertec.ciberenvios.screenplay.questions.ElDetalle;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.AnularEnvio;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.RastrearEnvio;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class AnulacionSteps {

    @When("rastrea el envío {string}")
    public void rastreaElEnvio(String codigo) {
        theActorInTheSpotlight().attemptsTo(RastrearEnvio.conElCodigo(codigo));
    }

    @When("anula el envío aceptando el diálogo")
    public void anulaElEnvio() {
        theActorInTheSpotlight().attemptsTo(AnularEnvio.aceptandoElDialogo());
    }

    @When("intenta anular el envío")
    public void intentaAnularElEnvio() {
        theActorInTheSpotlight().attemptsTo(AnularEnvio.sinPoderAnular());
    }

    @Then("debería ver el mensaje de anulación {string}")
    public void deberiaVerElMensajeDeAnulacion(String mensaje) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(ElDetalle.mensajeDeAnulacion()).isEqualTo(mensaje)
        );
    }
}