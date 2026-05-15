package com.paiweb.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

import static com.paiweb.userInterfaces.ComplementaryUI.MSJ_MODAL_CREACION;

public class ValidarRegistroPaciente implements Question<Boolean> {



    @Override
    public Boolean answeredBy(Actor actor) {
        return MSJ_MODAL_CREACION.resolveFor(actor).getText().
                equals("se ha creado satisfactoriamente el paciente:" + "\n" + actor.recall("numeroDocumento"));
    }

    public static ValidarRegistroPaciente exitoso() {
        return new ValidarRegistroPaciente();
    }


}
