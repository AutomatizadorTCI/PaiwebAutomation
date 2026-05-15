package com.paiweb.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static com.paiweb.userInterfaces.CommonUI.*;
import static com.paiweb.userInterfaces.CrearPacienteUI.*;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class RegistrarNumeroDocumento implements Task {
    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                WaitUntil.the(BUTTON.of("Sí"), isVisible()).forNoMoreThan(java.time.Duration.ofSeconds(60)),
                Click.on(BUTTON.of("Sí")),
                WaitUntil.the(INPUT_LISTA.of("create-patient-tipo-documento"), isVisible()).forNoMoreThan(java.time.Duration.ofSeconds(30)),
                Click.on(INPUT_LISTA.of("create-patient-tipo-documento")),
                Enter.theValue("cédula").into(INPUT_LISTA.of("create-patient-tipo-documento")),
                Click.on(OPTION_LIST.of("Cédula de ciudadanía")),
                WaitUntil.the(BTN_CONTINUAR_REGISTRO_PACIENTE, isVisible()).forNoMoreThan(java.time.Duration.ofSeconds(60)),
                Click.on(BTN_CONTINUAR_REGISTRO_PACIENTE),
                WaitUntil.the(BTN_CONTINUAR_REGISTRO_PACIENTE, isVisible()).forNoMoreThan(java.time.Duration.ofSeconds(60)),
                Click.on(BTN_CONTINUAR_REGISTRO_PACIENTE)
        );
    }

    public static RegistrarNumeroDocumento pacienteNuevo() {
        return new RegistrarNumeroDocumento();
    }
}
