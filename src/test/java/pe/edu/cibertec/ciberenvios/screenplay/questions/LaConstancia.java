package pe.edu.cibertec.ciberenvios.screenplay.questions;

import net.serenitybdd.screenplay.Question;

import static pe.edu.cibertec.ciberenvios.screenplay.ui.ConstanciaPage.CODIGO;
import static pe.edu.cibertec.ciberenvios.screenplay.ui.ConstanciaPage.MONTO;

public class LaConstancia {

    public static Question<String> monto() {
        return Question.about("el monto de la constancia")
                .answeredBy(actor -> MONTO.resolveFor(actor).waitUntilVisible().getText());
    }

    public static Question<String> codigo() {
        return Question.about("el código de la constancia")
                .answeredBy(actor -> CODIGO.resolveFor(actor).waitUntilVisible().getText());
    }

    private LaConstancia() {
    }
}