package pe.edu.cibertec.ciberenvios.screenplay.questions;

import net.serenitybdd.screenplay.Question;

import static pe.edu.cibertec.ciberenvios.screenplay.ui.DetallePage.MAPA;

public class ElMapa {

    public static Question<String> enPantalla() {
        return Question.about("el mapa de la ruta")
                .answeredBy(actor -> MAPA.resolveFor(actor).isCurrentlyVisible() ? "visible" : "oculto");
    }

    private ElMapa() {
    }
}