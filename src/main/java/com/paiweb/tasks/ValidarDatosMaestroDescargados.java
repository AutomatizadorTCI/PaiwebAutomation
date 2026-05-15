package com.paiweb.tasks;

import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.questions.Text;


import static com.paiweb.userInterfaces.DashboardUI.MENSAJE_MODAL_SINCRONIZACION;
import static com.paiweb.userInterfaces.CommonUI.BUTTON;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.equalTo;

public class ValidarDatosMaestroDescargados implements Task {

    @Override
    public <T extends net.serenitybdd.screenplay.Actor> void performAs(T actor) {

        actor.should(
                seeThat(
                        actor1 -> Text.of(MENSAJE_MODAL_SINCRONIZACION)
                                .answeredBy(actor1)
                                .trim(),
                        equalTo("Datos maestros sincronizados correctamente.")
                )
        );
        actor.attemptsTo(
                Click.on(BUTTON.of("Aceptar"))
        );

    }

     public static ValidarDatosMaestroDescargados enELDispositivo() {
        return new ValidarDatosMaestroDescargados();
    }
}
