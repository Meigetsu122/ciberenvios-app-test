package pe.edu.cibertec.ciberenvios.screenplay.questions;

import net.serenitybdd.screenplay.Question;

import static pe.edu.cibertec.ciberenvios.screenplay.ui.InicioPage.SALUDO;

public class ElInicio {

    public static Question<String> saludo() {
        return Question.about("el saludo de la pantalla de inicio")
                .answeredBy(actor -> SALUDO.resolveFor(actor).waitUntilVisible().getText());
    }

    private ElInicio() {
    }
}