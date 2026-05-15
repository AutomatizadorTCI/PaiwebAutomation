package com.paiweb.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;

public class AbrirNavegador implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {
        //actor.attemptsTo(Open.url("https://test-apppaiweb.sispropreprod.gov.co/login"));
    }

    /*public static AbrirNavegador abrirNavegador() {
        //return new AbrirNavegador();
    }*/
    public static AbrirNavegador abrirNavegador() {
        return Tasks.instrumented(AbrirNavegador.class);
    }
}
