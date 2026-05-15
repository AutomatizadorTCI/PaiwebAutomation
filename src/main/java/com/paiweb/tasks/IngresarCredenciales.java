package com.paiweb.tasks;

import com.paiweb.models.User;
import com.paiweb.utils.ReadData;
import lombok.AllArgsConstructor;
import lombok.SneakyThrows;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;

import java.time.Duration;

import static com.paiweb.userInterfaces.LoginUI.*;
import static com.paiweb.userInterfaces.CommonUI.*;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

@AllArgsConstructor
public class IngresarCredenciales implements Task {

    private String escenario;

    @SneakyThrows
    @Override
    public <T extends Actor> void performAs(T actor) {

        // Buscar las credenciales en el CSV según el escenario
        User usuario = ReadData.buscarUsuarioPorEscenario(escenario);

        if (usuario == null) {
            throw new Exception("No se encontraron credenciales para el escenario: " + escenario);
        }

        actor.attemptsTo(
                WaitUntil.the(BUTTON.of("Ingresar"), isVisible()).forNoMoreThan(Duration.ofSeconds(30)),
                Click.on(BUTTON.of("Ingresar")),
                WaitUntil.the(GENERIC_SELECT_LIST, isVisible()).forNoMoreThan(Duration.ofSeconds(30)),
                Click.on(GENERIC_SELECT_LIST),
                Click.on(GENERIC_OPTION_LIST.of("Cédula de ciudadanía")),
                Enter.theValue(usuario.getNumeroDocumento()).into(INPUT_DOCUMENT_NUMB),
                Enter.theValue(usuario.getContrasena()).into(INPUT_PASS),
                EsperarResolverCaptcha.por(0),
                Click.on(BUTTON.of("Ingresar"))

        );

    }

    /**
     * Método para ingresar credenciales válidas desde el CSV
     */
    public static IngresarCredenciales validas() {
        return Tasks.instrumented(IngresarCredenciales.class, "credenciales validas");
    }

    /**
     * Método para ingresar credenciales inválidas desde el CSV
     */
    public static IngresarCredenciales invalidas() {
        return Tasks.instrumented(IngresarCredenciales.class, "credenciales invalidas");
    }

    /**
     * Método genérico para ingresar credenciales de cualquier escenario
     */
    public static IngresarCredenciales delEscenario(String escenario) {
        return Tasks.instrumented(IngresarCredenciales.class, escenario);
    }
}