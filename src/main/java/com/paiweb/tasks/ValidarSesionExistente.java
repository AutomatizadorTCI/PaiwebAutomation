package com.paiweb.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static com.paiweb.userInterfaces.CommonUI.BUTTON;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class ValidarSesionExistente implements Task {

    public static ValidarSesionExistente enOtroNavegador() {
        return Tasks.instrumented(ValidarSesionExistente.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        try {
            // 🔥 Espera corta para ver si aparece el modal
            WaitUntil.the(BUTTON.of("Continuar"), isVisible())
                    .forNoMoreThan(10).seconds()
                    .performAs(actor);

            // ✅ Si aparece → click
            actor.attemptsTo(
                    Click.on(BUTTON.of("Continuar"))
            );

        } catch (Exception e) {
            // ✅ Si NO aparece → no hace nada (flujo normal)
            System.out.println("ℹ️ No apareció sesión existente");
        }
    }
}