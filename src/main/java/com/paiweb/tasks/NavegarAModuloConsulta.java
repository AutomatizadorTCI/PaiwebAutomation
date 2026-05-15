package com.paiweb.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import java.time.Duration;


import static com.paiweb.userInterfaces.ConsultaUI.BTN_CONSULTAR_REGISTRAR;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class NavegarAModuloConsulta implements Task {


    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(BTN_CONSULTAR_REGISTRAR, isVisible()).forNoMoreThan(Duration.ofSeconds(30)),
                Click.on(BTN_CONSULTAR_REGISTRAR)
        );
    }


    public static NavegarAModuloConsulta dePaciente() {
        return new NavegarAModuloConsulta();
    }


}
