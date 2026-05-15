package com.paiweb.tasks;

import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import java.time.Duration;

import static com.paiweb.userInterfaces.CommonUI.*;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class ValidarLogin implements Task{

    @Override
    public <T extends net.serenitybdd.screenplay.Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(GENERIC_SELECT_LIST, isVisible()).forNoMoreThan(Duration.ofSeconds(30)),
                Click.on(GENERIC_SELECT_LIST)
        );
            actor.attemptsTo(
                    WaitUntil.the(GENERIC_OPTION_LIST.of("MINISTERIO DE SALUD Y PROTECCION SOCIAL"), isVisible()).forNoMoreThan(Duration.ofSeconds(5)),
                    Click.on(GENERIC_OPTION_LIST.of("MINISTERIO DE SALUD Y PROTECCION SOCIAL"))
            );

        actor.attemptsTo(
                Click.on(BUTTON.of("Continuar"))
        );
    }

    public static ValidarLogin exitoso() {
        return new ValidarLogin();
    }
}
