package com.paiweb.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;

import static com.paiweb.userInterfaces.ConsultaUI.*;

public class RealizarConsultaBasica implements Task {


    private final String numeroDocumento;
    private final String tipoDocumento;

    public RealizarConsultaBasica(String numeroDocumento, String tipoDocumento) {
        this.numeroDocumento = numeroDocumento;
        this.tipoDocumento = tipoDocumento;
    }

    public RealizarConsultaBasica(String numeroDocumento) {
        this.numeroDocumento = numeroDocumento;
        this.tipoDocumento = null;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Enter.theValue(numeroDocumento).into(INPUT_DOCUMENTO)
        );
        if (tipoDocumento != null) {
            actor.attemptsTo(
                    Enter.theValue(tipoDocumento).into(INPUT_TIPO_DOCUMENTO)
            );
        }
        actor.attemptsTo(
                Click.on(BTN_CONSULTAR)
        );
    }

    public static RealizarConsultaBasica porNumeroDocumento(String numeroDocumento) {
        return new RealizarConsultaBasica(numeroDocumento);
    }

    public static RealizarConsultaBasica porNumeroYTipo(String numeroDocumento, String tipoDocumento) {
        return new RealizarConsultaBasica(numeroDocumento, tipoDocumento);
    }
}