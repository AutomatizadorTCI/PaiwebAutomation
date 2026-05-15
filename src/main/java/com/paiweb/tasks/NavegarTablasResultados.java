package com.paiweb.tasks;

import com.paiweb.interactions.ScrollResponsiveTables;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.waits.WaitUntil;

import java.time.Duration;

import static com.paiweb.userInterfaces.TablaConsultaUI.*;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class NavegarTablasResultados implements Task {


    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(TABLA_CONSULTA, isVisible()).forNoMoreThan(Duration.ofSeconds(60)),
                ScrollResponsiveTables.toLeft(TABLA_CONSULTA),
                ScrollResponsiveTables.toRight(TABLA_CONSULTA)
                );
    }


        public static NavegarTablasResultados delPacienteConsultado() {
            return new NavegarTablasResultados();
        }
}
