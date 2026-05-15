package com.paiweb.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;

import java.time.Duration;

import static com.paiweb.userInterfaces.LoginUI.*;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class ValidarLoginFallido implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(ERROR_MESSAGE, isVisible()).forNoMoreThan(Duration.ofSeconds(15))
        );
        System.out.println("✅ Mensaje 'Credenciales Incorrectas' validado correctamente");
    }

    public static ValidarLoginFallido validarLoginFallido() {
        return Tasks.instrumented(ValidarLoginFallido.class);
    }

}