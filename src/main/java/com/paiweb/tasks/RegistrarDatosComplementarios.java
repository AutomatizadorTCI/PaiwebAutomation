package com.paiweb.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.ui.Select;
import net.serenitybdd.screenplay.waits.WaitUntil;

import java.time.Duration;

import static com.paiweb.userInterfaces.AntecedentesMedicosUI.FIRST_OPTION_DN;
import static com.paiweb.userInterfaces.ComplementaryUI.*;
import static com.paiweb.userInterfaces.CrearPacienteUI.OPTION_LIST;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class RegistrarDatosComplementarios implements Task {

    public static RegistrarDatosComplementarios conDatosDinamicos() {
        return Tasks.instrumented(RegistrarDatosComplementarios.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(

                // 🔹 Género
                SeleccionarPrimeraOpcion.de(INPUT_GENERO),

                // 🔹 Orientación sexual
                SeleccionarPrimeraOpcion.de(INPUT_ORIENTACION),

                // 🔹 Régimen afiliación
                SeleccionarPrimeraOpcion.de(INPUT_REGIMEN),

                // 🔹 Aseguradora
                SeleccionarPrimeraOpcion.de(INPUT_ASEGURADORA),

                // 🔹 Pertenencia étnica
                Click.on(INPUT_ETNIA),
                Click.on(OPTION_LIST.of("Ninguno de los anteriores")),

                // 🔹 Radios
                Click.on(RADIO_DESPLAZADO_NO),
                Click.on(RADIO_DISCAPACITADO_NO),
                Click.on(RADIO_VICTIMA_NO),
                Click.on(RADIO_ESTUDIA_SI),

                // 🔹 Continuar
                Click.on(BTN_CONTINUAR),
                Click.on(BTN_SI),
                WaitUntil.the(MODAL_CREACION, isVisible()).forNoMoreThan(Duration.ofSeconds(60))
        );
    }

    // 🔥 helper interno para no repetir código
    private <T extends Actor> void seleccionarPrimeraOpcion(T actor, net.serenitybdd.screenplay.targets.Target input) {
        actor.attemptsTo(
                Click.on(input),
                WaitUntil.the(FIRST_OPTION, isVisible()).forNoMoreThan(Duration.ofSeconds(5)),
                Click.on(FIRST_OPTION)
        );
    }

    // 🔥 helper interno para no repetir código
    private <T extends Actor> void seleccionarOpcionDN(T actor, net.serenitybdd.screenplay.targets.Target input) {
        actor.attemptsTo(
                Click.on(input),
                WaitUntil.the(FIRST_OPTION_DN, isVisible()).forNoMoreThan(Duration.ofSeconds(5)),
                Click.on(FIRST_OPTION_DN)
        );
    }
}