package com.paiweb.tasks;

import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.questions.Text;

import static com.paiweb.userInterfaces.DashboardUI.BANNER_ACTUALIZACION;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.containsString;

public class ValidarMensajeDatosNoSincronizados implements Task {
    @Override
    public <T extends net.serenitybdd.screenplay.Actor> void performAs(T actor) {
        actor.should(
                seeThat(Text.of(BANNER_ACTUALIZACION),
                        containsString("Última actualización de"))
        );
    }

     public static ValidarMensajeDatosNoSincronizados enLaPantalla() {
        return new ValidarMensajeDatosNoSincronizados();
    }
}
