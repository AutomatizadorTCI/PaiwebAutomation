package com.paiweb.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.Wait;
import net.serenitybdd.screenplay.waits.WaitUntil;

import java.time.Duration;

import static com.paiweb.userInterfaces.DashboardUI.*;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class DescargarDatosMaestro implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(BTN_DESCARGAR_DATOS, isVisible()).forNoMoreThan(Duration.ofSeconds(30)),
                Click.on(BTN_DESCARGAR_DATOS),
                WaitUntil.the(TITLE_MODAL_SINCRONIZACION, isVisible()).forNoMoreThan(Duration.ofSeconds(180)),
                WaitUntil.the(MENSAJE_MODAL_SINCRONIZACION, isVisible()).forNoMoreThan(Duration.ofSeconds(180))
        );
    }

        public static DescargarDatosMaestro enElDispositivo() {
            return new DescargarDatosMaestro();
        }
}
