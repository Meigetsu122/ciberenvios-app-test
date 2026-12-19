package pe.edu.cibertec.ciberenvios.screenplay.questions;

import net.serenitybdd.screenplay.Question;

import static pe.edu.cibertec.ciberenvios.screenplay.ui.LoginPage.ERROR;

public class ElLogin {

    public static Question<String> mensajeDeError() {
        return Question.about("el mensaje de error del login")
                .answeredBy(actor -> ERROR.resolveFor(actor).waitUntilVisible().getText());
    }

    private ElLogin() {
    }
}