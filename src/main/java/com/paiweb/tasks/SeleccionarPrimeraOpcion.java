package com.paiweb.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import net.serenitybdd.screenplay.targets.Target;

import java.time.Duration;

import static com.paiweb.userInterfaces.ComplementaryUI.FIRST_OPTION;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class SeleccionarPrimeraOpcion implements Task {

    private final Target input;

    public SeleccionarPrimeraOpcion(Target input) {
        this.input = input;
    }

    public static SeleccionarPrimeraOpcion de(Target input) {
        return Tasks.instrumented(SeleccionarPrimeraOpcion.class, input);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(input),
                WaitUntil.the(FIRST_OPTION, isVisible()).forNoMoreThan(Duration.ofSeconds(5)),
                Click.on(FIRST_OPTION)
        );
    }
}