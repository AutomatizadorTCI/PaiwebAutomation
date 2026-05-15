package com.paiweb.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import java.time.Duration;

import static com.paiweb.userInterfaces.AntecedentesMedicosUI.*;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class EliminarAntecedente implements Task {

    public static EliminarAntecedente ejecutar() {
        return Tasks.instrumented(EliminarAntecedente.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                WaitUntil.the(BTN_ELIMINAR_ULTIMO, isVisible())
                        .forNoMoreThan(Duration.ofSeconds(5)),
                Click.on(BTN_ELIMINAR_ULTIMO),
                WaitUntil.the(BTN_CONFIRMAR_ELIMINAR, isVisible())
                        .forNoMoreThan(Duration.ofSeconds(5)),
                Click.on(BTN_CONFIRMAR_ELIMINAR)
        );
    }
}