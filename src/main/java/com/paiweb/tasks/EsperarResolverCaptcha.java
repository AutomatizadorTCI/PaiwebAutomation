package com.paiweb.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;

public class EsperarResolverCaptcha implements Task {

    private final int segundos;

    public EsperarResolverCaptcha(int segundos) {
        this.segundos = segundos;
    }

    public static EsperarResolverCaptcha por(int segundos) {
        return Tasks.instrumented(EsperarResolverCaptcha.class, segundos);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        try {
            Thread.sleep(segundos * 1000L);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}