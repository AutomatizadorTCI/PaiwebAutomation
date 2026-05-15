package com.paiweb.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static com.paiweb.userInterfaces.CommonUI.BUTTON;
import static com.paiweb.userInterfaces.DetalleResultadosConsultaUI.*;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class DesplegarDetalleDatos implements Task {


    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
               /* WaitUntil.the(TITLE_DETALLE, isVisible()).forNoMoreThan(java.time.Duration.ofSeconds(30)),
                WaitUntil.the(RADIO_BTN_NO, isVisible()).forNoMoreThan(java.time.Duration.ofSeconds(30)),
                Click.on(RADIO_BTN_NO),
                Click.on(BT_EDIT),
                WaitUntil.the(BUTTON.of("Si"), isVisible()).forNoMoreThan(java.time.Duration.ofSeconds(30)),
                Click.on(BUTTON.of("Si")),
                WaitUntil.the(BUTTON.of("Aceptar"), isVisible()).forNoMoreThan(java.time.Duration.ofSeconds(30)),
                Click.on(BUTTON.of("Aceptar")),
                WaitUntil.the(RADIO_BTN_SI, isVisible()).forNoMoreThan(java.time.Duration.ofSeconds(30)),
                Click.on(RADIO_BTN_SI),
                Click.on(RADIO_BTN_NO_DOS),
                Click.on(BTN_EDITAR),
                WaitUntil.the(BUTTON.of("Si"), isVisible()).forNoMoreThan(java.time.Duration.ofSeconds(30)),
                Click.on(BUTTON.of("Si")),
                WaitUntil.the(BUTTON.of("Aceptar"), isVisible()).forNoMoreThan(java.time.Duration.ofSeconds(30)),
                Click.on(BUTTON.of("Aceptar")),*/
                Click.on(ACORDEON.of("Datos de la madre")),
                Click.on(ACORDEON.of("Datos Complementarios")),
                Click.on(ACORDEON.of("Datos de Ubicación del Paciente")),
                Click.on(ACORDEON.of("Datos Básicos del Paciente")),
                Click.on(ACORDEON.of("Datos Básicos del Paciente"))
        );
    }

    public static DesplegarDetalleDatos paraCadaSeccion(){
        return new DesplegarDetalleDatos();
    }

}
