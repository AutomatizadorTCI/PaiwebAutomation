package com.paiweb.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;
import net.serenitybdd.screenplay.targets.Target;

import java.time.Duration;

public class VerificadorDeMensajes implements Question<Boolean> {

    private final Target targetMensaje;
    private final String nombreMensaje;

    public VerificadorDeMensajes(Target target, String nombre) {
        this.targetMensaje = target;
        this.nombreMensaje = nombre;
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        try {
            actor.attemptsTo(
                    WaitUntil.the(targetMensaje, WebElementStateMatchers.isVisible())
                            .forNoMoreThan(Duration.ofSeconds(10))
            );
            System.out.println("✅ Mensaje encontrado: " + nombreMensaje);
            return true;
        } catch (Exception e) {
            System.out.println("❌ Mensaje NO encontrado: " + nombreMensaje);
            return false;
        }
    }

    public static VerificadorDeMensajes elMensaje(Target target, String nombre) {
        return new VerificadorDeMensajes(target, nombre);
    }
}


