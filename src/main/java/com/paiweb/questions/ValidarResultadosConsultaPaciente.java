package com.paiweb.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

import static com.paiweb.userInterfaces.TablaConsultaUI.*;

public class ValidarResultadosConsultaPaciente implements Question<Boolean> {

    public static ValidarResultadosConsultaPaciente correctamente() {
        return new ValidarResultadosConsultaPaciente();
    }

    @Override
    public Boolean answeredBy(Actor actor) {

        return TITULO_TABLA.resolveFor(actor).isVisible()
                && COLUMNA_NOMBRE.resolveFor(actor).isVisible()
                && COLUMNA_VER.resolveFor(actor).isVisible();
    }
}