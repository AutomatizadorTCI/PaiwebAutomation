package com.paiweb.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static com.paiweb.userInterfaces.TablaConsultaUI.*;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class VerDetalleResultadoConsulta implements Task {
    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                WaitUntil.the(BTN_VER, isVisible()).forNoMoreThan(java.time.Duration.ofSeconds(30)),
                Click.on(BTN_VER)

        );

    }

    public static VerDetalleResultadoConsulta enSeccionesDesplegables(){
        return new VerDetalleResultadoConsulta();
    }
}
