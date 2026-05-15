package com.paiweb.tasks;

import com.paiweb.utils.DataGenerator;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.checkerframework.checker.units.qual.C;

import static com.paiweb.userInterfaces.CommonUI.BUTTON;
import static com.paiweb.userInterfaces.CrearPacienteUI.*;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class RegistrarDatosUbicacion implements Task{




    @Override
    public <T extends net.serenitybdd.screenplay.Actor> void performAs(T actor) {

        String numeroCelular = DataGenerator.generarNumeroCelular();
        String direccion = DataGenerator.generarDireccion();

        actor.remember("numeroCelular", numeroCelular);
        actor.remember("direccion", direccion);

        actor.attemptsTo(
        WaitUntil.the(INPUT_LISTA.of("ubication-pais-residencia"), isVisible()).forNoMoreThan(30).seconds(),
                Enter.theValue("COLOMBIA")
                        .into(INPUT_LISTA.of("ubication-pais-residencia")),
                Click.on(OPTION_LIST.of("COLOMBIA")),
                Click.on(INPUT_LISTA.of("ubication-departamento-residencia")),
                Enter.theValue("BOGOTÁ, D.C.")
                        .into(INPUT_LISTA.of("ubication-departamento-residencia")),
                Click.on(OPTION_LIST.of("BOGOTÁ, D.C.")),
                Click.on(INPUT_LISTA.of("ubication-municipio-residencia")),
                Enter.theValue("BOGOTÁ, D.C.")
                        .into(INPUT_LISTA.of("ubication-municipio-residencia")),
                Click.on(OPTION_LIST.of("BOGOTÁ, D.C.")),
                Click.on(INPUT_LISTA.of("ubication-area-residencia")),
                Click.on(OPTION_LIST.of("Urbano")),
                Click.on(INPUT_LISTA.of("ubication-comuna-localidad")),
                Click.on(OPTION_LIST.of("Bosa")),
                Click.on(INPUT_LISTA.of("ubication-telefono")),
                Enter.theValue(numeroCelular)
                        .into(INPUT_LISTA.of("ubication-telefono")),
                Enter.theValue(direccion)
                        .into(INPUT_LISTA.of("ubication-direccion")),
                Click.on(BTN_CONTINUAR.of("submit"))
                );
    }

    public static RegistrarDatosUbicacion delPaciente() {
        return new RegistrarDatosUbicacion();
    }

 }

