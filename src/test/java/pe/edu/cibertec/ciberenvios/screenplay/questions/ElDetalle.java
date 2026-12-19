package pe.edu.cibertec.ciberenvios.screenplay.questions;

import net.serenitybdd.screenplay.Question;

import static pe.edu.cibertec.ciberenvios.screenplay.ui.DetallePage.*;

public class ElDetalle {

    public static Question<String> estado() {
        return Question.about("el estado del envío")
                .answeredBy(actor -> ESTADO.resolveFor(actor).waitUntilVisible().getText());
    }

    public static Question<String> codigo() {
        return Question.about("el código del detalle")
                .answeredBy(actor -> CODIGO.resolveFor(actor).waitUntilVisible().getText());
    }

    public static Question<String> mensajeDeAnulacion() {
        return Question.about("el mensaje de anulación")
                .answeredBy(actor -> ERROR_ANULAR.resolveFor(actor).waitUntilVisible().getText());
    }

    private ElDetalle() {
    }
}