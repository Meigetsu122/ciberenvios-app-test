package pe.edu.cibertec.ciberenvios.screenplay.stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.ensure.Ensure;
import pe.edu.cibertec.ciberenvios.screenplay.questions.ElInicio;
import pe.edu.cibertec.ciberenvios.screenplay.questions.ElLogin;
import pe.edu.cibertec.ciberenvios.screenplay.questions.Login;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.AbrirCiberEnvios;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.IniciarSesion;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class LoginSteps {

    @When("ingresa con el usuario {string} y la contraseña {string}")
    public void ingresaConElUsuario(String usuario, String clave) {
        theActorInTheSpotlight().attemptsTo(IniciarSesion.con(usuario, clave));
    }

    @Then("debería ver el saludo {string}")
    public void deberiaVerElSaludo(String saludo) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(ElInicio.saludo()).isEqualTo(saludo)
        );
    }

    @Then("debería ver el mensaje de error {string}")
    public void deberiaVerElMensajeDeError(String mensaje) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(ElLogin.mensajeDeError()).isEqualTo(mensaje)
        );
    }

    @Then("la app debería seguir en el login")
    public void laAppDeberiaSeguirEnElLogin() {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(Login.titulo()).isEqualTo("Ingresa a tu cuenta")
        );
    }

    @Given("que {actor} ingresó a CiberEnvíos")
    public void ingresoACiberEnvios(Actor actor) {
        actor.attemptsTo(
                AbrirCiberEnvios.enElLogin(),
                IniciarSesion.con("ana", "Cibertec123"),
                Ensure.that(ElInicio.saludo()).isEqualTo("Hola, Ana Flores")
        );
    }
}