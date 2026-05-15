package com.paiweb.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.waits.Wait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import static com.paiweb.userInterfaces.CrearPacienteUI.MODAL_CONFIRM_REGISTRO;


public class ValidarPacienteNoExistente implements Question<Boolean> {

    public static ValidarPacienteNoExistente enElSistem() {
        return new ValidarPacienteNoExistente();
    }

    @Override
    public Boolean answeredBy(Actor actor) {


        return MODAL_CONFIRM_REGISTRO.resolveFor(actor).getText().
                equals("No se encontraron pacientes relacionados con el número de identificación ");
    }


}
