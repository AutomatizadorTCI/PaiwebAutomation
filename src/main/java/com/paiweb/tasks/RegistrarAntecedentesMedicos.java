package com.paiweb.tasks;

import com.github.javafaker.Faker;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Clear;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;

import java.time.Duration;
import java.util.Locale;

import static com.paiweb.userInterfaces.AntecedentesMedicosUI.*;
import static com.paiweb.userInterfaces.CommonUI.BUTTON;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class RegistrarAntecedentesMedicos implements Task {

    private final Faker faker = new Faker(new Locale("es"));

    public static RegistrarAntecedentesMedicos conDatos() {
        return Tasks.instrumented(RegistrarAntecedentesMedicos.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        String obsEnfermedad = faker.lorem().sentence(6);
        String obsReaccion = faker.lorem().sentence(6);

        for (int i = 1; i <= 2; i++) {
            actor.attemptsTo(
                    Click.on(RADIO_ENFERMEDAD_SI),
                    Click.on(LIST_ENFERMEDADES),
                    WaitUntil.the(FIRST_OPTION_DN, isVisible()).forNoMoreThan(Duration.ofSeconds(30)),
                    Clear.field(LIST_ENFERMEDADES),
                    Click.on(FIRST_OPTION_DN),
                    Enter.theValue(obsEnfermedad).into(TEXT_ENFERMEDAD),
                    Click.on(RADIO_REACCION_SI),
                    Click.on(LIST_REACCIONES),
                    WaitUntil.the(FIRST_OPTION_DN, isVisible()).forNoMoreThan(Duration.ofSeconds(30)),
                    Clear.field(LIST_REACCIONES),
                    Click.on(FIRST_OPTION_DN),
                    Enter.theValue(obsReaccion).into(TEXT_REACCION),
                    Click.on(BTN_AGREGAR),
                    Click.on(BUTTON.of("Sí")),
                    Click.on(BUTTON.of("Aceptar")
            )
            );
        }
        actor.attemptsTo(
                EliminarAntecedente.ejecutar(),
                Click.on(BTN_CONTINUAR)
        );

    }
}